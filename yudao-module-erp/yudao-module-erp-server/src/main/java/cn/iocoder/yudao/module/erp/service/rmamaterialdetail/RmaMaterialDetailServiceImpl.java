package cn.iocoder.yudao.module.erp.service.rmamaterialdetail;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.PackageBatch;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import cn.iocoder.yudao.module.erp.dal.mysql.rmaapplyreturn.RmaApplyReturnMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.PackageBatchMapper;
import cn.iocoder.yudao.module.erp.enums.RmaReturnConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail.RmaMaterialDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmamaterialdetail.RmaMaterialDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * RMA退货申请明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class RmaMaterialDetailServiceImpl implements RmaMaterialDetailService {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Resource
    private RmaMaterialDetailMapper rmaMaterialDetailMapper;
    @Resource
    private RmaApplyReturnMapper rmaApplyReturnMapper;

    private Gson gson = new Gson();

    private CloseableHttpClient httpClient;

    @Resource
    private PackageBatchMapper packageBatchMapper;

    @Override
    public Integer createRmaMaterialDetail(RmaMaterialDetailSaveReqVO createReqVO) {
        // 插入
        RmaMaterialDetailDO rmaMaterialDetail = BeanUtils.toBean(createReqVO, RmaMaterialDetailDO.class);
        rmaMaterialDetailMapper.insert(rmaMaterialDetail);
        // 返回
        return rmaMaterialDetail.getId();
    }

    @Override
    public void updateRmaMaterialDetail(RmaMaterialDetailSaveReqVO updateReqVO) {
        // 更新
        RmaMaterialDetailDO updateObj = BeanUtils.toBean(updateReqVO, RmaMaterialDetailDO.class);
        rmaMaterialDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteRmaMaterialDetail(Integer id) {
        // 删除
        rmaMaterialDetailMapper.deleteById(id);
    }


    @Override
    public RmaMaterialDetailDO getRmaMaterialDetail(Integer id) {
        return rmaMaterialDetailMapper.selectById(id);
    }

    @Override
    public PageResult<RmaMaterialDetailDO> getRmaMaterialDetailPage(RmaMaterialDetailPageReqVO pageReqVO) {
        return rmaMaterialDetailMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<RmaMaterialDetailflowRespVO> getRmaMaterialDetailflowPage(RmaMaterialDetailPageReqVO pageReqVO) {
        pageReqVO.setOffset((pageReqVO.getPageNo()-1)*pageReqVO.getPageSize());
        List<RmaMaterialDetailflowRespVO> rmaMaterialDetailflowPage = rmaMaterialDetailMapper.getRmaMaterialDetailflowPage(pageReqVO);
        Long count = rmaMaterialDetailMapper.getRmaMaterialDetailflowCount(pageReqVO);
        PageResult<RmaMaterialDetailflowRespVO> pageResult = new PageResult<RmaMaterialDetailflowRespVO>(rmaMaterialDetailflowPage,count);
        return pageResult;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Integer batchInsertRmaMaterialDetail(List<RmaMaterialDetailSaveReqVO> list) {
        if(list != null && list.size() > 0){
            LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
            list.forEach(item->{
                RmaMaterialDetailDO rmaMaterialDetailDO = new RmaMaterialDetailDO();
                BeanUtils.copyProperties(item, rmaMaterialDetailDO);
                rmaMaterialDetailDO.setIsAccept("N");
                rmaMaterialDetailDO.setDeleted(false);
                rmaMaterialDetailDO.setCreateTime(currentTime);
                rmaMaterialDetailDO.setUpdateTime(currentTime);
                rmaMaterialDetailMapper.insert(rmaMaterialDetailDO);
            });
            Long count = rmaMaterialDetailMapper.selectCount(new LambdaQueryWrapperX<RmaMaterialDetailDO>()
                    .eq(RmaMaterialDetailDO::getCrmRmaNo, list.get(0).getCrmRmaNo()));
            rmaApplyReturnMapper.update(RmaApplyReturnDO.builder().returnCount(count.intValue()).build(),
                    new LambdaQueryWrapperX<RmaApplyReturnDO>().eq(RmaApplyReturnDO::getCrmRmaNo, list.get(0).getCrmRmaNo()));
            return count == null ? 0: count.intValue();
        }else{
            return 0;
        }
    }

    @Override
    public List<RmaMaterialDetailInfoRespVO> getHundredMaterialDetailInfo() {
        return rmaMaterialDetailMapper.selectLastHundred();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaMaterialDetailDO acceptProductSn(RmaMaterialDetailSaveReqVO reqVO){
        final String productSn = reqVO.getProductSn();
        String rmaNo = reqVO.getCrmRmaNo();
        if(StringUtils.isBlank(productSn)){
            throw new RuntimeException("产品SN号不能为空");
        }
        if(StringUtils.isBlank(rmaNo)){
            RmaMaterialDetailDO detailDO = rmaMaterialDetailMapper.selectFirstOne(new LambdaQueryWrapper<RmaMaterialDetailDO>()
                    .eq(RmaMaterialDetailDO::getProductSn, productSn));
            if(detailDO == null || StringUtils.isBlank(detailDO.getCrmRmaNo())){
                throw new RuntimeException("未找到对应的RMA工单，请选择RMA工单号，再提交");
            }
            rmaNo = detailDO.getCrmRmaNo();
        }
        RmaMaterialDetailDO detailDO = rmaMaterialDetailMapper.selectFirstOne(new LambdaQueryWrapper<RmaMaterialDetailDO>()
                .eq(RmaMaterialDetailDO::getProductSn, productSn)
                .eq(RmaMaterialDetailDO::getCrmRmaNo, rmaNo));
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        RmaMaterialDetailDO updateDo = null;
        if (detailDO != null){
            String acceptStatus = RmaReturnConstants.AcceptStatus.ACCEPTED;
            if(RmaReturnConstants.AcceptStatus.NEW_ACCEPTED.equals(detailDO.getIsAccept())){
                acceptStatus = RmaReturnConstants.AcceptStatus.NEW_ACCEPTED;
            }
            updateDo = RmaMaterialDetailDO.builder()
                    .id(detailDO.getId())
                    .isAccept(acceptStatus)
                    .acceptOpinion(reqVO.getAcceptOpinion())
                    .storageLocation(reqVO.getStorageLocation())
                    .acceptTime(now)
                    .build();
            rmaMaterialDetailMapper.updateById(updateDo);
        }else{
            updateDo = RmaMaterialDetailDO.builder()
                    .crmRmaNo(rmaNo)
                    .productSn(productSn)
                    .rcardNo(productSn)
                    .isAccept(RmaReturnConstants.AcceptStatus.NEW_ACCEPTED)
                    .acceptOpinion(reqVO.getAcceptOpinion())
                    .storageLocation(reqVO.getStorageLocation())
                    .acceptTime(now)
                    .build();
            rmaMaterialDetailMapper.insert(updateDo);
        }
        Long count = rmaMaterialDetailMapper.selectCount(new LambdaQueryWrapperX<RmaMaterialDetailDO>().eq(RmaMaterialDetailDO::getCrmRmaNo, rmaNo));
        rmaApplyReturnMapper.update(RmaApplyReturnDO.builder().returnCount(count.intValue()).build(),
                new LambdaQueryWrapperX<RmaApplyReturnDO>().eq(RmaApplyReturnDO::getCrmRmaNo, rmaNo));
        return rmaMaterialDetailMapper.selectById(updateDo.getId());
    }


    @Override
    public Integer rmaMaterialDetailInfoSaveOrUpdate(RmaMaterialDetailSaveReqVO rmaMaterialDetailSaveReqVO) {

        //查询这个器件跟单是否已经录入
        LambdaQueryWrapper<RmaMaterialDetailDO> query = new LambdaQueryWrapper<>();
        query.eq(RmaMaterialDetailDO::getRcardNo,rmaMaterialDetailSaveReqVO.getRcardNo());
        query.eq(RmaMaterialDetailDO::getCrmRmaNo,rmaMaterialDetailSaveReqVO.getCrmRmaNo());
        query.orderByDesc(RmaMaterialDetailDO::getCreateTime);
        List<RmaMaterialDetailDO> materialDetailDOS = rmaMaterialDetailMapper.selectList(query);
        LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
        Integer result = 0;
        if(materialDetailDOS  != null && materialDetailDOS.size() > 0){
            //更新数据
            RmaMaterialDetailDO updateObj = materialDetailDOS.get(0);
            updateObj.setIsAccept("Y");
            updateObj.setAcceptOpinion(rmaMaterialDetailSaveReqVO.getAcceptOpinion());
            updateObj.setAcceptTime(currentTime);
            result = rmaMaterialDetailMapper.updateById(updateObj);
        }else{
            //新增
            RmaMaterialDetailDO rmaMaterialDetailDO = new RmaMaterialDetailDO();
            BeanUtils.copyProperties(rmaMaterialDetailSaveReqVO, rmaMaterialDetailDO);
            rmaMaterialDetailDO.setIsAccept("W");
            rmaMaterialDetailDO.setDeleted(false);
            rmaMaterialDetailDO.setCreateTime(currentTime);
            rmaMaterialDetailDO.setUpdateTime(currentTime);
            rmaMaterialDetailDO.setAcceptTime(currentTime);
            result = rmaMaterialDetailMapper.insert(rmaMaterialDetailDO);
        }
       return result;
    }

    @Override
    public Integer rmaQualityMaterialDetailInfoUpdate(RmaMaterialDetailSaveReqVO rmaMaterialDetailSaveReqVO) {
        Integer result = 0;
        //查询这个器件跟单是否已经录入
        LambdaQueryWrapper<RmaMaterialDetailDO> query = new LambdaQueryWrapper<>();
        query.eq(RmaMaterialDetailDO::getRcardNo,rmaMaterialDetailSaveReqVO.getRcardNo());
        query.orderByDesc(RmaMaterialDetailDO::getCreateTime);
        List<RmaMaterialDetailDO> materialDetailDOS = rmaMaterialDetailMapper.selectList(query);
        if(materialDetailDOS != null && materialDetailDOS.size() > 0){
            LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
            RmaMaterialDetailDO rmaMaterialDetailDO = materialDetailDOS.get(0);
            rmaMaterialDetailDO.setExceptionReason(rmaMaterialDetailSaveReqVO.getExceptionReason());
            rmaMaterialDetailDO.setDeterminationStandards(rmaMaterialDetailSaveReqVO.getDeterminationStandards());
            rmaMaterialDetailDO.setDeterminateResult(rmaMaterialDetailSaveReqVO.getDeterminateResult());
            rmaMaterialDetailDO.setFlatnessRetest(rmaMaterialDetailSaveReqVO.getFlatnessRetest());
            rmaMaterialDetailDO.setInsulationTest(rmaMaterialDetailSaveReqVO.getInsulationTest());
            rmaMaterialDetailDO.setDetectMiss(rmaMaterialDetailSaveReqVO.getDetectMiss());
            rmaMaterialDetailDO.setHandleType(rmaMaterialDetailSaveReqVO.getHandleType());
            rmaMaterialDetailDO.setMainReason(rmaMaterialDetailSaveReqVO.getMainReason());
            rmaMaterialDetailDO.setHandleMethod(rmaMaterialDetailSaveReqVO.getHandleMethod());
            rmaMaterialDetailDO.setHandleTime(currentTime);
            rmaMaterialDetailDO.setQualityStatus("Y");
            result = rmaMaterialDetailMapper.updateById(rmaMaterialDetailDO);
        }
        return result;
    }


    @Override
    public List<RmaMaterialDetailDO> selectMaterialDetail() {
        return rmaMaterialDetailMapper.selectMaterialDetail();
    }

    @Override
    public List<RmaMaterialDetailDO> getWarehouseSnMaterialDetail() {
        return rmaMaterialDetailMapper.getWarehouseSnMaterialDetail();
    }

    @Override
    public void syncDetailsProduceAndWarehouseInfo() {
        try{
            processSyncProduceStatus();
        }catch (Exception e){
            log.error("处理同步SN号的生产状态信息异常", e);
        }
        try{
            processSyncWarehouseStatus();
        }catch (Exception e) {
            log.error("处理同步SN号的仓库状态信息异常", e);
        }
    }

    private void processSyncProduceStatus() throws Exception{
        //查询没入仓库的sn信息
//        List<RmaMaterialDetailDO> list = rmaMaterialDetailMapper.selectMaterialDetail();
        List<RmaMaterialDetailDO> list = rmaMaterialDetailMapper.selectProduceUnAcceptDetails();
        if(CollUtil.isEmpty(list)){
            return;
        }
        List<String> snList = list.stream().map(RmaMaterialDetailDO::getRcardNo).toList();
        Map<String, RmaMaterialDetailDO> snMap = list.stream()
                .collect(Collectors.toMap(
                        RmaMaterialDetailDO::getRcardNo,
                        detail -> detail,
                        (oldValue, newValue) -> newValue
                ));
        //调用mes接口查询sn当前信息
        HttpPost loginPost = new HttpPost("http://192.168.0.10:8083/mes/wz/rcard-profile/getSnMaterialDetailInfo");
        loginPost.setHeader("Content-Type", "application/json;charset=UTF-8");

        // 构建登录JSON数据
//        Map<String, Object> loginData = new HashMap<>();
//        loginData.put("snList", snList);
//        String json = gson.toJson(loginData);
//        loginPost.setEntity(new StringEntity(json, "UTF-8"));

        loginPost.setEntity(new StringEntity(JSONArray.toJSONString(snList), "UTF-8"));

        // 执行登录请求
        CloseableHttpResponse response = httpClient.execute(loginPost);
        String result = EntityUtils.toString(response.getEntity(), "UTF-8");
        response.close();

        JSONObject jsonResult = JSONObject.parseObject(result);

        //获取到mes那边的sn的详细信息，更新到数据库
        if(jsonResult != null && jsonResult.containsKey("code") && jsonResult.get("code").toString().equals("0")){
            String dataStr = jsonResult.get("data") == null ? "" : jsonResult.get("data").toString();
            if(StringUtils.isBlank(dataStr)){
                return;
            }
            List<Map> data = JSONArray.parseArray(dataStr, Map.class);
            Map<String, RmaMaterialDetailDO> finalSnMap = snMap;
            data.forEach(item->{
                RmaMaterialDetailDO rmaMaterialDetailDO = finalSnMap.get(item.get("rcard_no"));
                if(rmaMaterialDetailDO != null) {
                    rmaMaterialDetailDO.setProduceStatus("Y");
                    String lastStepCode = item.get("last_step_code") == null ? "" : item.get("last_step_code").toString();
                    String defectClassCode = item.get("defect_class_code") == null ? "" : item.get("defect_class_code").toString();
                    String reasonComment = item.get("reason_comment") == null ? "" : item.get("reason_comment").toString();
                    rmaMaterialDetailDO.setProduceStep(lastStepCode);
                    rmaMaterialDetailDO.setProduceRepair(defectClassCode + reasonComment);
                    rmaMaterialDetailMapper.updateById(rmaMaterialDetailDO);
                }
            });
        }
    }

    private void processSyncWarehouseStatus(){
        //获取仓库信息更新到数据库
        List<RmaMaterialDetailDO> details = rmaMaterialDetailMapper.getWarehouseSnMaterialDetail();
        if(CollUtil.isEmpty(details)){
            return;
        }
        List<String> snMaterialList = details.stream().map(RmaMaterialDetailDO::getRcardNo).toList();
        Map<String, RmaMaterialDetailDO> mapList = details.stream()
                .collect(Collectors.toMap(
                        RmaMaterialDetailDO::getRcardNo,
                        detail -> detail,
                        (oldValue, newValue) -> newValue
                ));
        List<PackageBatch> snPackageStatus = packageBatchMapper.getSnPackageStatus(snMaterialList);
        snPackageStatus.forEach(item->{
            RmaMaterialDetailDO rmaMaterialDetailDO = mapList.get(item.getSerialNo());
            if(rmaMaterialDetailDO != null) {
                String status = "1".equals(item.getStated()) ? "Y" : "N";
                rmaMaterialDetailDO.setWarehouseStatus(status);
                rmaMaterialDetailMapper.updateById(rmaMaterialDetailDO);
            }
        });
    }
}