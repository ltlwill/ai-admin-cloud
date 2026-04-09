package cn.iocoder.yudao.module.erp.dal.mysql.mbtitestrecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.MbtiTestRecordPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordSimpleDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordSimpleDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * MBTI测试记录 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface MbtiTestRecordSimpleMapper extends BaseMapperX<MbtiTestRecordSimpleDO> {

    default PageResult<MbtiTestRecordSimpleDO> selectPage(MbtiTestRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MbtiTestRecordSimpleDO>()
                .eqIfPresent(MbtiTestRecordSimpleDO::getUserId, reqVO.getUserId())
                .likeIfPresent(MbtiTestRecordSimpleDO::getUserName, reqVO.getUserName())
                .likeIfPresent(MbtiTestRecordSimpleDO::getUserPhone, reqVO.getUserPhone())
                .eqIfPresent(MbtiTestRecordSimpleDO::getUserPosition, reqVO.getUserPosition())
                .eqIfPresent(MbtiTestRecordSimpleDO::getSessionId, reqVO.getSessionId())
                .eqIfPresent(MbtiTestRecordSimpleDO::getResultType, reqVO.getResultType())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreE, reqVO.getScoreE())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreI, reqVO.getScoreI())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreS, reqVO.getScoreS())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreN, reqVO.getScoreN())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreT, reqVO.getScoreT())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreF, reqVO.getScoreF())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreJ, reqVO.getScoreJ())
                .eqIfPresent(MbtiTestRecordSimpleDO::getScoreP, reqVO.getScoreP())
                .eqIfPresent(MbtiTestRecordSimpleDO::getDurationSeconds, reqVO.getDurationSeconds())
                .eqIfPresent(MbtiTestRecordSimpleDO::getIpAddress, reqVO.getIpAddress())
                .eqIfPresent(MbtiTestRecordSimpleDO::getUserAgent, reqVO.getUserAgent())
                .eqIfPresent(MbtiTestRecordSimpleDO::getSource, reqVO.getSource())
                .eqIfPresent(MbtiTestRecordSimpleDO::getStatus, reqVO.getStatus())
                .eqIfPresent(MbtiTestRecordSimpleDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(MbtiTestRecordSimpleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MbtiTestRecordSimpleDO::getId));
    }

}