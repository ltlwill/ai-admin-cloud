package cn.iocoder.yudao.module.erp.dal.mysql.workingprocedure;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.workingprocedure.WorkingProcedureDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 工序管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface WorkingProcedureMapper extends BaseMapperX<WorkingProcedureDO> {

    default PageResult<WorkingProcedureDO> selectPage(WorkingProcedurePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WorkingProcedureDO>()
                .eqIfPresent(WorkingProcedureDO::getId, reqVO.getId())
                .likeIfPresent(WorkingProcedureDO::getName, reqVO.getName())
                .eqIfPresent(WorkingProcedureDO::getStatus, reqVO.getStatus())
                .eqIfPresent(WorkingProcedureDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(WorkingProcedureDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WorkingProcedureDO::getId));
    }

    default List<WorkingProcedureDO> selectList(WorkingProcedureReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WorkingProcedureDO>()
                .eqIfPresent(WorkingProcedureDO::getId, reqVO.getId())
                .likeIfPresent(WorkingProcedureDO::getName, reqVO.getName())
                .eqIfPresent(WorkingProcedureDO::getStatus, reqVO.getStatus())
                .orderByDesc(WorkingProcedureDO::getId));
    }

    List<Map<String,Object>> queryWipQtyByMaterialCodes(@Param("materialCodes") List<String> materialCodes);

}