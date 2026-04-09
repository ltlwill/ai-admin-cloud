package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.module.erp.controller.admin.mes.utils.ExcelUtil;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.PackAgeBatchExcel;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.PackAgeBatchVO;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.nacos.client.naming.utils.CollectionUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.PackageBatch;
import  cn.iocoder.yudao.module.erp.dal.postresql.mes.PackageBatchMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.executor.BatchResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
* @author devserver
* @description 针对表【package_batch】的数据库操作Service实现
* @createDate 2026-01-05 09:39:01
*/
@Service
public class PackageBatchServiceImpl extends ServiceImpl<PackageBatchMapper, PackageBatch>
    implements PackageBatchService{

    @Resource
    private PackageBatchMapper packageBatchMapper;

    @Override
    public List<PackageBatch> selectBatch(PackAgeBatchVO query) {
        List<PackageBatch> packageBatches = this.packageBatchMapper.selectList(new LambdaQueryWrapper<PackageBatch>()
                .eq(StringUtils.isNotBlank(query.getOrderNo()),PackageBatch::getOrderNo, query.getOrderNo())
                .eq(StringUtils.isNotBlank(query.getSerialNo()),PackageBatch::getSerialNo, query.getSerialNo())
                .in(query.getSerialNoList() != null,PackageBatch::getSerialNo, query.getSerialNoList())
                .eq(StringUtils.isNotBlank(query.getMaterialModel()),PackageBatch::getMaterialModel, query.getMaterialModel())
                .eq(StringUtils.isNotBlank(query.getStated()),PackageBatch::getStated, query.getStated())
                .eq(StringUtils.isNotBlank(query.getCustomerCode()),PackageBatch::getCustomerCode, query.getCustomerCode())
                .ge(query.getStartTime() != null,PackageBatch::getCreateTime, query.getStartTime())
                .le(query.getEndTime() != null,PackageBatch::getCreateTime, query.getEndTime())
                .orderByDesc(PackageBatch::getCreateTime));
        return packageBatches;
    }

    @Override
    //@Transactional(rollbackFor = Exception.class)
    public Integer batchImport(MultipartFile file) {
        final List<PackAgeBatchExcel> list =(List<PackAgeBatchExcel>) ExcelUtil.importExcel(file,PackAgeBatchExcel.class);
        if (CollectionUtils.isEmpty(list)) {
            throw exception(BATCH_EVALUATION_NOT_EXISTS);
        }
        Integer Imports =0;
        final int size = list.size();
        final List<PackageBatch> list1 = new ArrayList<>(size);
        LocalDateTime localDateTime =  LocalDateTime.now();
        for (PackAgeBatchExcel imports : list){
            final String serialNo = imports.getSerialNo();
            final String orderNo = imports.getOrderNo();
            final String batchNo = imports.getBatchNo();
            final String materialModel = imports.getMaterialModel();
            final String productCode = imports.getProductCode();
            final String station = imports.getStation();
            final String customerCode = imports.getCustomerCode();

            PackageBatch packageBatch = new PackageBatch();

            packageBatch.setSerialNo(serialNo)
                    .setOrderNo(orderNo)
                    .setBatchNo(batchNo)
                    .setMaterialModel(materialModel)
                    .setProductCode(productCode)
                    .setStation("1")
                    .setCustomerCode(customerCode)
                    .setCreateTime(localDateTime);

            Imports++;

            list1.add(new PackageBatch()
                    .setSerialNo(serialNo)
                    .setOrderNo(orderNo)
                    .setBatchNo(batchNo)
                    .setMaterialModel(materialModel)
                    .setProductCode(productCode)
                    .setStation(station)
                    .setStated("1")
                    .setCustomerCode(customerCode)
                    .setCreateTime(localDateTime));
        }
        this.packageBatchMapper.ignoreInsertList(list1);
        return Imports;
    }

    @Override
    //@Transactional(rollbackFor = Exception.class)
    public Integer updateBatch(MultipartFile file, String CustomerCode) {
        // 1. 导入Excel数据
        final List<PackAgeBatchExcel> excelList = (List<PackAgeBatchExcel>) ExcelUtil.importExcel(file, PackAgeBatchExcel.class);
        if (CollectionUtils.isEmpty(excelList)) {
            throw exception(BATCH_EVALUATION_NOT_EXISTS);
        }

        // 2. 收集所有序列号（去重）
        final List<String> serialNos = excelList.stream()
                .map(PackAgeBatchExcel::getSerialNo)
                .distinct()
                .collect(Collectors.toList());

        // 3. 查询数据库中这些序列号的最新记录
        // 使用子查询获取每个序列号的最新记录
        PackAgeBatchVO packAgeBatchVO = new PackAgeBatchVO();
        packAgeBatchVO.setSerialNoList(serialNos);

        List<PackageBatch> latestRecords = this.packageBatchMapper.selectList(new LambdaQueryWrapper<PackageBatch>()
                .in(packAgeBatchVO.getSerialNoList() != null,PackageBatch::getSerialNo, packAgeBatchVO.getSerialNoList())
                .orderByDesc(PackageBatch::getCreateTime));

        // 4. 转换为Map方便查询
       /* Map<String, PackageBatch> recordMap = latestRecords.stream()
                .collect(Collectors.toMap(
                        PackageBatch::getSerialNo,
                        Function.identity(),
                        (existing, replacement) -> existing
                ));*/

        // 5. 验证并准备更新数据
        if (latestRecords.size() != serialNos.size()) {
            // 数据库中没有找到所有序列号的记录
            throw exception(BATCH_EVALUATION_SIZE_EXISTS);
        }

        final List<PackageBatch> updateList = new ArrayList<>(serialNos.size());
        String expectedModel = null;
        LocalDateTime localDateTime =  LocalDateTime.now();

        // 6. 验证型号一致性并准备更新对象
        for (PackageBatch dbRecord : latestRecords) {
            String currentModel = dbRecord.getMaterialModel();

            // 验证所有记录的型号是否一致
            if (expectedModel == null) {
                expectedModel = currentModel;
            } else if (!Objects.equals(expectedModel, currentModel)) {
                // 型号不一致，抛出异常
                ErrorCode errorCode = new ErrorCode(1-030-800-003,
                        String.format("序列号 %s 的型号【%s】与其他记录的型号【%s】不一致",
                                dbRecord.getSerialNo(), currentModel, expectedModel));
                throw exception(errorCode);
            }

            // 创建更新对象（每次循环创建新对象）
            PackageBatch updateItem = new PackageBatch()
                    .setId(dbRecord.getId())  // 保留ID用于更新
                    .setSerialNo(dbRecord.getSerialNo())
                    .setOrderNo(dbRecord.getOrderNo())
                    .setBatchNo(dbRecord.getBatchNo())
                    .setMaterialModel(currentModel)
                    .setProductCode(dbRecord.getProductCode())
                    .setStation(dbRecord.getStation())
                    .setStated("2")  // 更新状态
                    .setCustomerCode(CustomerCode)
                    .setModifyTime(localDateTime);  // 设置修改时间

            updateList.add(updateItem);
        }

        // 7. 批量更新
        Integer updates =0;
        if (!CollectionUtils.isEmpty(updateList)) {
            // 使用批量更新
            List<BatchResult> batchResults = this.packageBatchMapper.updateById(updateList);
            updates =updateList.size();
            if (updates < 1) {
                throw exception(new ErrorCode(1-030-800-004, "批量更新失败"));
            }
        }
        return updates;
    }

    @Override
    public void downloadExcelTemplate(HttpServletResponse response) {
        ExcelUtil.export("userTemplate.xlsx", null, PackAgeBatchExcel.class, response);
    }


}




