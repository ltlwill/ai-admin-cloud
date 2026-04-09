package cn.iocoder.yudao.module.erp.dal.mysql.ageingtime;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo.*;

/**
 * ERP 芯片老化时间 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface AgeingTimeMapper extends BaseMapperX<AgeingTimeDO> {

    default PageResult<AgeingTimeDO> selectPage(AgeingTimePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AgeingTimeDO>()
                .eqIfPresent(AgeingTimeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AgeingTimeDO::getStandard, reqVO.getStandard())
                .betweenIfPresent(AgeingTimeDO::getAgeingTime, reqVO.getAgeingTime())
                .eqIfPresent(AgeingTimeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(AgeingTimeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AgeingTimeDO::getId));
    }

}