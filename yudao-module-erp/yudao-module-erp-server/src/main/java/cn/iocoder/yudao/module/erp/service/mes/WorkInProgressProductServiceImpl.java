package cn.iocoder.yudao.module.erp.service.mes;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.dto.ErpMaterialDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.WorkInProgressProductMapper;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
public class WorkInProgressProductServiceImpl implements WorkInProgressProductService{

    @Resource
    private WorkInProgressProductViewService workInProgressProductViewService;
    @Resource
    private WorkInProgressProductMapper workInProgressProductMapper;
    @Resource
    private ErpProductMapper productMapper;

    @Override
    public PageResult<WorkInProgressProductDO> getWorkInProgressProductPage(WorkInProgressProductPageReqVO pageReqVO) {
        return workInProgressProductMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WorkInProgressProductDO> getSimpleWorkInProgressProductList(WorkInProgressProductPageReqVO pageReqVO){
        return workInProgressProductMapper.selectList(pageReqVO);
    }

    @Override
    public void summaryWorkInProgressProductData() throws Exception{
        try{
            doSummaryWorkInProgressProductData();
        }catch (Exception e){
            log.error("[summaryWorkInProgressProductData][执行异常]", e);
            throw e;
        }
    }

    /**
     * 获取在制品wip信息汇总
     *
     * @param pageReqVO
     * @return
     */
    @Override
    public List<WipSummaryRespVO> summaryWip(WipSummaryPageReqVO pageReqVO) {
        List<WipSummaryRespVO> list = workInProgressProductMapper.summaryWip(pageReqVO);
        return list;
    }

    @Override
    public void editChipChannels(@Valid WipSummaryPageReqVO pageReqVO){
        ErpProductDO erpProductDO = productMapper.selectOne(ErpProductDO::getMaterialCode,pageReqVO.getMaterialCode());
        if(erpProductDO == null){
            erpProductDO = ErpProductDO.builder()
                    .materialCode(pageReqVO.getMaterialCode())
                    .specModel(pageReqVO.getMaterialModel())
                    .chipChannels(pageReqVO.getChipChannels())
                    .build();
            productMapper.insert(erpProductDO);
        }else{
            productMapper.update(ErpProductDO.builder()
                    .chipChannels(pageReqVO.getChipChannels())
                    .build(),
                    new LambdaQueryWrapperX<ErpProductDO>()
                            .eq(ErpProductDO::getMaterialCode,pageReqVO.getMaterialCode()));
        }

    }

    private void doSummaryWorkInProgressProductData(){
        final String prevBatchNo = workInProgressProductMapper.selectPrevBatchNo();
        final int pageSize = 1000;
        final String batchNo = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int pageNo = 1;
        while (true) {
            int offset = (pageNo - 1) * pageSize;
            List<WorkInProgressProductViewDO> doList = workInProgressProductViewService.selectListWithPageInfo(null, pageNo, pageSize, offset);
            if(CollectionUtils.isEmpty(doList)){
                break;
            }
            batchSaveWorkInProgressProductDO(batchNo,doList);
            if(doList.size() < pageSize){
                break;
            }
            pageNo ++;
        }
        if(StrUtil.isNotBlank(prevBatchNo)){
            workInProgressProductMapper.deleteByBatchNo(prevBatchNo);
        }
        workInProgressProductMapper.updateStatusByBatchNo(batchNo,0);
    }

    private void batchSaveWorkInProgressProductDO(final String batchNo,List<WorkInProgressProductViewDO> doList){
        if(CollectionUtils.isEmpty(doList)){
            return;
        }
        List<WorkInProgressProductDO> list = BeanUtils.toBean(doList,WorkInProgressProductDO.class);
        list.forEach(d -> d.setBatchNo(batchNo));
        ListUtil.split(list,500).forEach(spList -> workInProgressProductMapper.insertBatch(spList));
    }
}
