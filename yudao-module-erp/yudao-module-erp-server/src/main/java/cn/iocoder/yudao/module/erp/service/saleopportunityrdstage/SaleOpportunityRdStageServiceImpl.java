package cn.iocoder.yudao.module.erp.service.saleopportunityrdstage;

import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity.SaleOpportunityMapper;
import cn.iocoder.yudao.module.erp.enums.SaleOpportunityConstants;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityAsyncService;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityrdstage.SaleOpportunityRdStageMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 销售机会项目研发阶段信息 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityRdStageServiceImpl implements SaleOpportunityRdStageService {

    @Resource
    private SaleOpportunityMapper saleOpportunityMapper;

    @Resource
    private SaleOpportunityRdStageMapper saleOpportunityRdStageMapper;

    @Resource
    private SaleOpportunityAsyncService saleOpportunityAsyncService;

    @Resource
    private SaleOpportunityService saleOpportunityService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOpportunityRdStage(SaleOpportunityRdStageSaveReqVO createReqVO) {
        // 插入
        SaleOpportunityRdStageDO saleOpportunityRdStage = BeanUtils.toBean(createReqVO, SaleOpportunityRdStageDO.class);
        saleOpportunityRdStageMapper.insert(saleOpportunityRdStage);
        // 返回
        return saleOpportunityRdStage.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityRdStage(SaleOpportunityRdStageSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityRdStageExists(updateReqVO.getId());
        // 更新
        SaleOpportunityRdStageDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityRdStageDO.class);
        saleOpportunityRdStageMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityRdStageDO updateSaleOpportunityOpticalRdStageStatus(Long opportunityId, Integer rdStage, Integer rdStatus
            ,String rdDesc,String developerId){
        Integer approveStatus = null;
        LocalDateTime endTime = null, startTime = null;
        if(null != rdStatus && rdStatus == SaleOpportunityConstants.RdStatus.COMPLETED){
            approveStatus = SaleOpportunityConstants.ApproveStatus.UN_APPROVED;
            endTime = ChinaTimeUtils.getCurrentChinaTime();
        }
        if(null != rdStatus && rdStatus == SaleOpportunityConstants.RdStatus.IN_DEVELOPMENT){
            startTime = ChinaTimeUtils.getCurrentChinaTime();
        }
        LambdaQueryWrapperX queryWrapperX = buildUpdateRdApproveStatusQueryWrapperX(opportunityId,
                SaleOpportunityConstants.RdType.OPTICAL, rdStage, developerId);
        saleOpportunityRdStageMapper.update(SaleOpportunityRdStageDO.builder()
                        .rdStatus(rdStatus)
                        .approveStatus(approveStatus)
                        .startTime(startTime)
                        .endTime(endTime)
                        .rdDesc(rdDesc)
                        .build(),queryWrapperX);
        return saleOpportunityRdStageMapper.selectOne(queryWrapperX);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityRdStageDO updateSaleOpportunityMechanicalRdStageStatus(Long opportunityId, Integer rdStage, Integer rdStatus
            ,String rdDesc,String developerId){
        Integer approveStatus = null;
        LocalDateTime endTime = null, startTime = null;
        if(null != rdStatus && rdStatus == SaleOpportunityConstants.RdStatus.COMPLETED){
            approveStatus = SaleOpportunityConstants.ApproveStatus.UN_APPROVED;
            endTime = ChinaTimeUtils.getCurrentChinaTime();
        }
        if(null != rdStatus && rdStatus == SaleOpportunityConstants.RdStatus.IN_DEVELOPMENT){
            startTime = ChinaTimeUtils.getCurrentChinaTime();
        }
        LambdaQueryWrapperX queryWrapperX = buildUpdateRdApproveStatusQueryWrapperX(opportunityId,
                SaleOpportunityConstants.RdType.MECHANICAL, rdStage, developerId);
        saleOpportunityRdStageMapper.update(SaleOpportunityRdStageDO.builder()
                        .rdStatus(rdStatus)
                        .approveStatus(approveStatus)
                        .startTime(startTime)
                        .endTime(endTime)
                        .rdDesc(rdDesc)
                        .build(),queryWrapperX);
        return saleOpportunityRdStageMapper.selectOne(queryWrapperX);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityRdStageDO updateSaleOpportunityOpticalRdApproveStatus(Long opportunityId, Integer rdStage, Integer approveStatus
            ,String approveComment,String developerId){
        LambdaQueryWrapperX queryWrapperX = buildUpdateRdApproveStatusQueryWrapperX(opportunityId,
                SaleOpportunityConstants.RdType.OPTICAL, rdStage, developerId);
        saleOpportunityRdStageMapper.update(buildUpdateRdApproveStatusDOInfo(approveStatus,approveComment),queryWrapperX);
        SaleOpportunityRdStageDO updateDo = saleOpportunityRdStageMapper.selectOne(queryWrapperX);
        doNextRdStageBusinessAfterApproved(approveStatus,updateDo);
        return updateDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityRdStageDO updateSaleOpportunityMechanicalRdApproveStatus(Long opportunityId, Integer rdStage, Integer approveStatus
            ,String approveComment,String developerId){
        LambdaQueryWrapperX queryWrapperX = buildUpdateRdApproveStatusQueryWrapperX(opportunityId,
                SaleOpportunityConstants.RdType.MECHANICAL, rdStage, developerId);
        saleOpportunityRdStageMapper.update(buildUpdateRdApproveStatusDOInfo(approveStatus,approveComment),queryWrapperX);
        SaleOpportunityRdStageDO updateDo =  saleOpportunityRdStageMapper.selectOne(queryWrapperX);
        doNextRdStageBusinessAfterApproved(approveStatus,updateDo);
        return updateDo;
    }

    private void doNextRdStageBusinessAfterApproved(Integer approveStatus, SaleOpportunityRdStageDO prevUpdateDo){
        if(approveStatus == null || approveStatus != SaleOpportunityConstants.ApproveStatus.APPROVED){
            return;
        }
//        if(prevUpdateDo.getRdStage() >= SaleOpportunityConstants.RdStage.DP4){
        if(prevUpdateDo.getRdStage() >= SaleOpportunityConstants.RdStage.DP1){
            final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
            SaleOpportunityDO.SaleOpportunityDOBuilder builder = SaleOpportunityDO.builder().id(prevUpdateDo.getOpportunityId());
            SaleOpportunityDO sodo = saleOpportunityMapper.selectOne(SaleOpportunityDO::getId, prevUpdateDo.getOpportunityId());
            if(prevUpdateDo.getRdType() == SaleOpportunityConstants.RdType.OPTICAL){
                if(sodo.getOpticalRdStatus() != null && sodo.getOpticalRdStatus() == SaleOpportunityConstants.Status.FINISHED){
                    return;
                }
                builder.opticalReceiverId(prevUpdateDo.getDeveloperId())
                        .opticalReceiverName(prevUpdateDo.getDeveloperName())
                        .opticalRdStatus(SaleOpportunityConstants.Status.FINISHED)
                        .opticalRdEndTime(now);
            } else if (prevUpdateDo.getRdType() == SaleOpportunityConstants.RdType.MECHANICAL) {
                if(sodo.getMechanicalRdStatus() != null && sodo.getMechanicalRdStatus() == SaleOpportunityConstants.Status.FINISHED){
                    return;
                }
                builder.mechanicalReceiverId(prevUpdateDo.getDeveloperId())
                        .mechanicalReceiverName(prevUpdateDo.getDeveloperName())
                        .mechanicalRdStatus(SaleOpportunityConstants.Status.FINISHED)
                        .mechanicalRdEndTime(now);
            }else{
                throw new RuntimeException("无效的rdType");
            }
            saleOpportunityMapper.updateById(builder.build());
            saleOpportunityService.autoPublishSaleOpportunity(prevUpdateDo.getOpportunityId());
            saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(prevUpdateDo.getOpportunityId(),SaleOpportunityConstants.SyncType.UPDATE);
            return;
        }
        SaleOpportunityRdStageDO nextStageDo = SaleOpportunityRdStageDO.builder()
                .opportunityId(prevUpdateDo.getOpportunityId())
                .developerId(prevUpdateDo.getDeveloperId())
                .developerName(prevUpdateDo.getDeveloperName())
                .rdType(prevUpdateDo.getRdType())
                .rdStage(prevUpdateDo.getRdStage() + 1)
                .rdStatus(SaleOpportunityConstants.RdStatus.UN_START)
                .build();
        saleOpportunityRdStageMapper.insert(nextStageDo);
    }

    private SaleOpportunityRdStageDO buildUpdateRdApproveStatusDOInfo(Integer approveStatus,String approveComment) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer rdStatus = approveStatus == SaleOpportunityConstants.ApproveStatus.NOT_APPROVED
                ? SaleOpportunityConstants.RdStatus.IN_DEVELOPMENT : null;
        return SaleOpportunityRdStageDO.builder()
                .approveStatus(approveStatus)
                .approveComment(approveComment)
                .approverId(loginUser == null ? null : loginUser.getId() + "")
                .approverName(loginUser == null ? null : loginUser.getInfo().get("nickname"))
                .approveTime(ChinaTimeUtils.getCurrentChinaTime())
                .rdStatus(rdStatus)
                .build();
    }

    private LambdaQueryWrapperX buildUpdateRdApproveStatusQueryWrapperX(Long opportunityId, Integer rdType, Integer rdStage,String developerId) {
        return new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                .eq(SaleOpportunityRdStageDO::getOpportunityId, opportunityId)
                .eq(SaleOpportunityRdStageDO::getRdType, rdType)
                .eq(SaleOpportunityRdStageDO::getRdStage, rdStage)
                .eq(SaleOpportunityRdStageDO::getDeveloperId, developerId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOpportunityRdStage(Long id) {
        // 校验存在
        validateSaleOpportunityRdStageExists(id);
        // 删除
        saleOpportunityRdStageMapper.deleteById(id);
    }

    private void validateSaleOpportunityRdStageExists(Long id) {
        if (saleOpportunityRdStageMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_RD_STAGE_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityRdStageDO getSaleOpportunityRdStage(Long id) {
        return saleOpportunityRdStageMapper.selectById(id);
    }

    @Override
    public PageResult<SaleOpportunityRdStageDO> getSaleOpportunityRdStagePage(SaleOpportunityRdStagePageReqVO pageReqVO) {
        return saleOpportunityRdStageMapper.selectPage(pageReqVO);
    }

}