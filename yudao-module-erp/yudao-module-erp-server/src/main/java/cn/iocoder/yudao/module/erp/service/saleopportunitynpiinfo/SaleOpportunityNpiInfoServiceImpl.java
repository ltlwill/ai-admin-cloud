package cn.iocoder.yudao.module.erp.service.saleopportunitynpiinfo;

import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.config.QyWeiXinNoticeProperties;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.SaleOpportunityStatisticsDataVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity.SaleOpportunityMapper;
import cn.iocoder.yudao.module.erp.enums.SaleOpportunityConstants;
import cn.iocoder.yudao.module.erp.utils.QyWeiXinNoticeUtils;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.lock.annotation.Lock4j;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo.SaleOpportunityNpiInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitynpiinfo.SaleOpportunityNpiInfoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 销售机会项目NPI研发信息 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityNpiInfoServiceImpl implements SaleOpportunityNpiInfoService {

    @Resource
    private QyWeiXinNoticeProperties qyWeiXinNoticeProperties;

    @Resource
    private SaleOpportunityNpiInfoMapper saleOpportunityNpiInfoMapper;

    @Resource
    private SaleOpportunityMapper saleOpportunityMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOpportunityNpiInfo(SaleOpportunityNpiInfoSaveReqVO createReqVO) {
        // 插入
        SaleOpportunityNpiInfoDO saleOpportunityNpiInfo = BeanUtils.toBean(createReqVO, SaleOpportunityNpiInfoDO.class);
        saleOpportunityNpiInfoMapper.insert(saleOpportunityNpiInfo);
        // 返回
        return saleOpportunityNpiInfo.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityNpiInfo(SaleOpportunityNpiInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityNpiInfoExists(updateReqVO.getId());
        // 更新
        SaleOpportunityNpiInfoDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityNpiInfoDO.class);
        saleOpportunityNpiInfoMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOpportunityNpiInfo(Long id) {
        // 校验存在
        validateSaleOpportunityNpiInfoExists(id);
        // 删除
        saleOpportunityNpiInfoMapper.deleteById(id);
    }

    private void validateSaleOpportunityNpiInfoExists(Long id) {
        if (saleOpportunityNpiInfoMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_NPI_INFO_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityNpiInfoDO getSaleOpportunityNpiInfo(Long id) {
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    @Override
    public PageResult<SaleOpportunityNpiInfoDO> getSaleOpportunityNpiInfoPage(SaleOpportunityNpiInfoPageReqVO pageReqVO) {
        return saleOpportunityNpiInfoMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO publishSaleOpportunityNpiInfo(Long opportunityId,String publishDesc,String npiProjectLevel){
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoMapper.selectOne(SaleOpportunityNpiInfoDO::getOpportunityId, opportunityId);
        if(npiInfoDO != null && npiInfoDO.getPubApproveStatus() != SaleOpportunityConstants.ApproveStatus.NOT_APPROVED){
//            throw exception(SALE_OPPORTUNITY_NPI_INFO_PUBLISHED);
        }
        final LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .opportunityId(opportunityId)
                .publisherId(user == null ? null : user.getId() + "")
                .publisherName(user == null ? null : user.getInfo().get("nickname"))
                .publishTime(now)
                .publishDesc(publishDesc)
                .pubApproveStatus(SaleOpportunityConstants.ApproveStatus.UN_APPROVED)
                .build();
        if(npiInfoDO == null) {
            saleOpportunityNpiInfoMapper.insert(npiInfo);
        }else{
            npiInfo.setId(npiInfoDO.getId());
            saleOpportunityNpiInfoMapper.updateById(npiInfo);
        }
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(opportunityId)
                .npiProjectLevel(npiProjectLevel)
                .npiRdStatus(SaleOpportunityConstants.Status.PUBLISHED)
                .build());
        return npiInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO cancelPublishSaleOpportunityNpiInfo(Long id){
        validateSaleOpportunityNpiInfoExists(id);
        final String cancelReason = "取消下单";
        SaleOpportunityNpiInfoDO npiInfo = saleOpportunityNpiInfoMapper.selectById(id);
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(npiInfo.getOpportunityId())
                .npiRdStatus(SaleOpportunityConstants.Status.CANCELED)
                .remark(cancelReason)
                .build());
        saleOpportunityNpiInfoMapper.updateById(SaleOpportunityNpiInfoDO.builder().id(id).remark(cancelReason).build());
        saleOpportunityNpiInfoMapper.deleteById(id);
        return npiInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"erp:sale-opportunity-npi:grab"}, expire = 30000, acquireTimeout = 30000)
    public SaleOpportunityNpiInfoDO grabSaleOpportunityNpiInfo(Long id){
        validateSaleOpportunityNpiInfoExists(id);
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoMapper.selectOne(SaleOpportunityNpiInfoDO::getId,id);
        if(StringUtils.isNotBlank(npiInfoDO.getDeveloperId())){
            throw exception(SALE_OPPORTUNITY_NPI_INFO_GRABBED);
        }
        final LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .id(id)
                .developerId(user == null ? null : user.getId() + "")
                .developerName(user == null ? null : user.getInfo().get("nickname"))
                .rdAcceptTime(now)
                .rdStatus(SaleOpportunityConstants.RdStatus.UN_START)
                .build();
        saleOpportunityNpiInfoMapper.updateById(npiInfo);
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(npiInfoDO.getOpportunityId())
                .npiRdStatus(SaleOpportunityConstants.Status.ACCEPTED)
                .build());
        SaleOpportunityNpiInfoDO npiInfoRes = saleOpportunityNpiInfoMapper.selectById(id);
        sendNpiAcceptedMsgToPMC(npiInfoRes);
        return npiInfoRes;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO cancelGrabSaleOpportunityNpiInfo(Long id){
        validateSaleOpportunityNpiInfoExists(id);
        SaleOpportunityNpiInfoDO npiInfo = saleOpportunityNpiInfoMapper.selectById(id);
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(npiInfo.getOpportunityId())
                .npiRdStatus(SaleOpportunityConstants.Status.PUBLISHED)
                .remark("取消抢单")
                .build());
        saleOpportunityNpiInfoMapper.cancelGrab(id);
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    private void sendNpiAcceptedMsgToPMC(SaleOpportunityNpiInfoDO npiInfoDO){
        if(npiInfoDO == null){
            return;
        }
        final String content = "工程师【%s】已接单NPI项目【%s】，请尽快安排！";
        SaleOpportunityDO sodo = saleOpportunityMapper.selectById(npiInfoDO.getOpportunityId());
        QyWeiXinNoticeUtils.asyncSendTextMsg(qyWeiXinNoticeProperties.getNpiAcceptUrl(),
                String.format(content, npiInfoDO.getDeveloperName(), sodo.getName()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO startSaleOpportunityNpiRd(Long id){
        validateSaleOpportunityNpiInfoExists(id);
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .id(id)
                .startTime(now)
                .rdStatus(SaleOpportunityConstants.RdStatus.IN_DEVELOPMENT)
                .build();
        saleOpportunityNpiInfoMapper.updateById(npiInfo);
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO endSaleOpportunityNpiRd(Long id, String rdDesc){
        validateSaleOpportunityNpiInfoExists(id);
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .id(id)
                .rdDesc(rdDesc)
                .endTime(now)
                .rdStatus(SaleOpportunityConstants.RdStatus.COMPLETED)
                .rdApproveStatus(SaleOpportunityConstants.ApproveStatus.UN_APPROVED)
                .build();
        saleOpportunityNpiInfoMapper.updateById(npiInfo);
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO approveSaleOpportunityNpiPubInfo(Long id,Long opportunityId, Integer pubApproveStatus, String pubApproveComment){
        Objects.requireNonNull(id,"ID不能为空");
        Objects.requireNonNull(opportunityId,"销售机会ID不能为空");
        Objects.requireNonNull(pubApproveStatus,"审批状态不能为空");
        validateSaleOpportunityNpiInfoExists(id);
        final LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .id(id)
                .pubApproverId(user == null ? null : user.getId() + "")
                .pubApproverName(user == null ? null : user.getInfo().get("nickname"))
                .pubApproveTime(now)
                .pubApproveStatus(pubApproveStatus)
                .pubApproveComment(pubApproveComment)
                .build();
        saleOpportunityNpiInfoMapper.updateById(npiInfo);
        if(SaleOpportunityConstants.ApproveStatus.APPROVED == pubApproveStatus){
            saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                    .id(opportunityId)
                    .npiRdStatus(SaleOpportunityConstants.Status.PUBLISHED)
                    .build());
        }
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityNpiInfoDO approveSaleOpportunityNpiRdInfo(Long id,Long opportunityId, Integer rdApproveStatus, String rdApproveComment){
        Objects.requireNonNull(id,"ID不能为空");
        Objects.requireNonNull(opportunityId,"销售机会ID不能为空");
        Objects.requireNonNull(rdApproveStatus,"审批状态不能为空");
        validateSaleOpportunityNpiInfoExists(id);
        final LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        final SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoMapper.selectById(id);
        SaleOpportunityNpiInfoDO npiInfo = SaleOpportunityNpiInfoDO.builder()
                .id(id)
                .rdApproverId(user == null ? null : user.getId() + "")
                .rdApproverName(user == null ? null : user.getInfo().get("nickname"))
                .rdApproveTime(now)
                .rdApproveStatus(rdApproveStatus)
                .rdApproveComment(rdApproveComment)
                .rdStatus(SaleOpportunityConstants.ApproveStatus.APPROVED == rdApproveStatus
                        ? SaleOpportunityConstants.RdStatus.COMPLETED : SaleOpportunityConstants.RdStatus.IN_DEVELOPMENT)
                .build();
        saleOpportunityNpiInfoMapper.updateById(npiInfo);
        if(SaleOpportunityConstants.ApproveStatus.APPROVED == rdApproveStatus){
            saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                    .id(opportunityId)
                    .npiRdStatus(SaleOpportunityConstants.Status.FINISHED)
                    .npiRdEndTime(npiInfoDO.getEndTime())
                    .build());
        }
        return saleOpportunityNpiInfoMapper.selectById(id);
    }

    @Override
    public List<SaleOpportunityStatisticsDataVO> statistics(){
        return saleOpportunityNpiInfoMapper.statistics();
    }

}