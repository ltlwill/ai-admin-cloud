package cn.iocoder.yudao.module.erp.service.saleopportunityscore;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScorePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreRespVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 工程师项目分数排名 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityScoreService {


     /**
      * @description: 根据条件查询工程师项目分数排名列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/8/29 16:50
      */
    List<SaleOpportunityScoreRespVO> qyOpticsEngineerScoreRanking(@Valid SaleOpportunityScoreReqVO pageReqVO);
}