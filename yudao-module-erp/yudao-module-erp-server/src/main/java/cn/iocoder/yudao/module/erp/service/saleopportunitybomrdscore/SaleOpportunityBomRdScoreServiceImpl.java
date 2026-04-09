package cn.iocoder.yudao.module.erp.service.saleopportunitybomrdscore;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitybomrdscore.SaleOpportunityBomRdScoreDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitybomrdscore.SaleOpportunityBomRdScoreMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 销售机会项目BOM研发积分 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityBomRdScoreServiceImpl implements SaleOpportunityBomRdScoreService {

    @Resource
    private SaleOpportunityBomRdScoreMapper saleOpportunityBomRdScoreMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOpportunityBomRdScore(SaleOpportunityBomRdScoreSaveReqVO createReqVO) {
        // 插入
        SaleOpportunityBomRdScoreDO saleOpportunityBomRdScore = BeanUtils.toBean(createReqVO, SaleOpportunityBomRdScoreDO.class);
        saleOpportunityBomRdScoreMapper.insert(saleOpportunityBomRdScore);
        // 返回
        return saleOpportunityBomRdScore.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityBomRdScoreDO createOrUpdateSaleOpportunityBomRdScore(@Valid SaleOpportunityBomRdScoreSaveReqVO createReqVO){

        SaleOpportunityBomRdScoreDO bomRdScoreDO = saleOpportunityBomRdScoreMapper.selectOne(new LambdaQueryWrapperX<SaleOpportunityBomRdScoreDO>()
                .eq(SaleOpportunityBomRdScoreDO::getDeveloperId,createReqVO.getDeveloperId())
                .eq(SaleOpportunityBomRdScoreDO::getFullMonth,createReqVO.getFullMonth()));
        if(null == bomRdScoreDO) {
            SaleOpportunityBomRdScoreDO scoreDO = BeanUtils.toBean(createReqVO, SaleOpportunityBomRdScoreDO.class);
            String[] arr = scoreDO.getFullMonth().split("-");
            scoreDO.setYear(arr[0]);
            scoreDO.setMonth(arr[1]);
            saleOpportunityBomRdScoreMapper.insert(scoreDO);
            return scoreDO;
        } else {
            bomRdScoreDO.setScore(createReqVO.getScore());
            saleOpportunityBomRdScoreMapper.updateById(SaleOpportunityBomRdScoreDO.builder()
                    .id(bomRdScoreDO.getId()).score(createReqVO.getScore()).build());
            return bomRdScoreDO;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityBomRdScore(SaleOpportunityBomRdScoreSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityBomRdScoreExists(updateReqVO.getId());
        // 更新
        SaleOpportunityBomRdScoreDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityBomRdScoreDO.class);
        saleOpportunityBomRdScoreMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOpportunityBomRdScore(Long id) {
        // 校验存在
        validateSaleOpportunityBomRdScoreExists(id);
        // 删除
        saleOpportunityBomRdScoreMapper.deleteById(id);
    }

    private void validateSaleOpportunityBomRdScoreExists(Long id) {
        if (saleOpportunityBomRdScoreMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_BOM_RD_SCORE_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityBomRdScoreDO getSaleOpportunityBomRdScore(Long id) {
        return saleOpportunityBomRdScoreMapper.selectById(id);
    }

    @Override
    public SaleOpportunityBomRdScoreDO getSaleOpportunityBomRdScoreByUserIdAndFullMonth(String userId,String fullMonth){
        Objects.requireNonNull(userId,"用户ID不能为空");
        Objects.requireNonNull(fullMonth,"月份不能为空");
        return saleOpportunityBomRdScoreMapper.selectOne(new LambdaQueryWrapperX<SaleOpportunityBomRdScoreDO>()
                .eq(SaleOpportunityBomRdScoreDO::getDeveloperId,userId)
                .eq(SaleOpportunityBomRdScoreDO::getFullMonth,fullMonth));
    }

    @Override
    public PageResult<SaleOpportunityBomRdScoreDO> getSaleOpportunityBomRdScorePage(SaleOpportunityBomRdScorePageReqVO pageReqVO) {
        return saleOpportunityBomRdScoreMapper.selectPage(pageReqVO);
    }

}