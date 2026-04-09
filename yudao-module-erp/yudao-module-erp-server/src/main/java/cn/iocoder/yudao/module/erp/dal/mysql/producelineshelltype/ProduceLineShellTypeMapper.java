package cn.iocoder.yudao.module.erp.dal.mysql.producelineshelltype;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo.*;

/**
 * 产线壳体关系 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProduceLineShellTypeMapper extends BaseMapperX<ProduceLineShellTypeDO> {

    default PageResult<ProduceLineShellTypeDO> selectPage(ProduceLineShellTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProduceLineShellTypeDO>()
//                .eqIfPresent(ProduceLineShellTypeDO::getShellType, reqVO.getShellType())
                .likeIfPresent(ProduceLineShellTypeDO::getShellType, reqVO.getShellType())
                .eqIfPresent(ProduceLineShellTypeDO::getWorkShopId, reqVO.getWorkShopId())
                .eqIfPresent(ProduceLineShellTypeDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ProduceLineShellTypeDO::getProduceLineCode, reqVO.getProduceLineCode())
                .eqIfPresent(ProduceLineShellTypeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceLineShellTypeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProduceLineShellTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProduceLineShellTypeDO::getId));
    }

}