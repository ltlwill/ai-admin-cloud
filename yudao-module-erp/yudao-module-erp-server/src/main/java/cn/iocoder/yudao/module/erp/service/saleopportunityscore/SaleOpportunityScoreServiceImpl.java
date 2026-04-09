package cn.iocoder.yudao.module.erp.service.saleopportunityscore;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity.SaleOpportunityMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 工程师项目分数排名 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityScoreServiceImpl implements SaleOpportunityScoreService {

    @Resource
    private SaleOpportunityMapper saleOpportunityMapper;

    @Override
    public List<SaleOpportunityScoreRespVO> qyOpticsEngineerScoreRanking(SaleOpportunityScoreReqVO reqVO) {
        return saleOpportunityMapper.qyOpticsEngineerScoreRanking(reqVO);
    }

}