package cn.iocoder.yudao.module.erp.dal.mysql.mbtitestrecord;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.*;

/**
 * MBTI测试记录 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface MbtiTestRecordMapper extends BaseMapperX<MbtiTestRecordDO> {

    default PageResult<MbtiTestRecordDO> selectPage(MbtiTestRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MbtiTestRecordDO>()
                .eqIfPresent(MbtiTestRecordDO::getUserId, reqVO.getUserId())
                .likeIfPresent(MbtiTestRecordDO::getUserName, reqVO.getUserName())
                .eqIfPresent(MbtiTestRecordDO::getUserPhone, reqVO.getUserPhone())
                .eqIfPresent(MbtiTestRecordDO::getUserPosition, reqVO.getUserPosition())
                .eqIfPresent(MbtiTestRecordDO::getSessionId, reqVO.getSessionId())
                .eqIfPresent(MbtiTestRecordDO::getResultType, reqVO.getResultType())
                .eqIfPresent(MbtiTestRecordDO::getScoreE, reqVO.getScoreE())
                .eqIfPresent(MbtiTestRecordDO::getScoreI, reqVO.getScoreI())
                .eqIfPresent(MbtiTestRecordDO::getScoreS, reqVO.getScoreS())
                .eqIfPresent(MbtiTestRecordDO::getScoreN, reqVO.getScoreN())
                .eqIfPresent(MbtiTestRecordDO::getScoreT, reqVO.getScoreT())
                .eqIfPresent(MbtiTestRecordDO::getScoreF, reqVO.getScoreF())
                .eqIfPresent(MbtiTestRecordDO::getScoreJ, reqVO.getScoreJ())
                .eqIfPresent(MbtiTestRecordDO::getScoreP, reqVO.getScoreP())
                .eqIfPresent(MbtiTestRecordDO::getAnswersJson, reqVO.getAnswersJson())
                .eqIfPresent(MbtiTestRecordDO::getDurationSeconds, reqVO.getDurationSeconds())
                .eqIfPresent(MbtiTestRecordDO::getIpAddress, reqVO.getIpAddress())
                .eqIfPresent(MbtiTestRecordDO::getUserAgent, reqVO.getUserAgent())
                .eqIfPresent(MbtiTestRecordDO::getSource, reqVO.getSource())
                .eqIfPresent(MbtiTestRecordDO::getPosterImage, reqVO.getPosterImage())
                .eqIfPresent(MbtiTestRecordDO::getStatus, reqVO.getStatus())
                .eqIfPresent(MbtiTestRecordDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(MbtiTestRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MbtiTestRecordDO::getId));
    }

}