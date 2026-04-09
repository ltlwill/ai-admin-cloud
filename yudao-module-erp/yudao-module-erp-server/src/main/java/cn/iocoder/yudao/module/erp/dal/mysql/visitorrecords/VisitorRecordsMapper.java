package cn.iocoder.yudao.module.erp.dal.mysql.visitorrecords;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.visitorrecords.VisitorRecordsDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo.*;

/**
 * 访客登记 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface VisitorRecordsMapper extends BaseMapperX<VisitorRecordsDO> {

    default PageResult<VisitorRecordsDO> selectPage(VisitorRecordsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitorRecordsDO>()
                .likeIfPresent(VisitorRecordsDO::getVisitorName, reqVO.getVisitorName())
                .eqIfPresent(VisitorRecordsDO::getVisitorPhone, reqVO.getVisitorPhone())
                .eqIfPresent(VisitorRecordsDO::getVisitorIdCard, reqVO.getVisitorIdCard())
                .eqIfPresent(VisitorRecordsDO::getVisitorUnit, reqVO.getVisitorUnit())
                .eqIfPresent(VisitorRecordsDO::getVisitReason, reqVO.getVisitReason())
                .eqIfPresent(VisitorRecordsDO::getReceiver, reqVO.getReceiver())
                .likeIfPresent(VisitorRecordsDO::getRegistrationNo, reqVO.getRegistrationNo())
                .betweenIfPresent(VisitorRecordsDO::getRegistrationTime, reqVO.getRegistrationTime())
                .eqIfPresent(VisitorRecordsDO::getStatus, reqVO.getStatus())
                .eqIfPresent(VisitorRecordsDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(VisitorRecordsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VisitorRecordsDO::getId));
    }

}