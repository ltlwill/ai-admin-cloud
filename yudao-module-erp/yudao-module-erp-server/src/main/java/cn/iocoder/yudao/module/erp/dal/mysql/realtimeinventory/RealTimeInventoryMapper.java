package cn.iocoder.yudao.module.erp.dal.mysql.realtimeinventory;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory.RealTimeInventoryDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 即时库存 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RealTimeInventoryMapper extends BaseMapperX<RealTimeInventoryDO> {

    default PageResult<RealTimeInventoryDO> selectPage(RealTimeInventoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RealTimeInventoryDO>()
                .eqIfPresent(RealTimeInventoryDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(RealTimeInventoryDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(RealTimeInventoryDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(RealTimeInventoryDO::getWarehouseName, reqVO.getWarehouseName())
                .eqIfPresent(RealTimeInventoryDO::getBatchNo, reqVO.getBatchNo())
                .eqIfPresent(RealTimeInventoryDO::getInventoryMainUnit, reqVO.getInventoryMainUnit())
                .eqIfPresent(RealTimeInventoryDO::getInventoryQuantity, reqVO.getInventoryQuantity())
                .eqIfPresent(RealTimeInventoryDO::getInventoryOrganization, reqVO.getInventoryOrganization())
                .orderByDesc(RealTimeInventoryDO::getId));
    }

    void deleteByBatchNo(@Param("batchNo") String batchNo);

    List<String> selectWarehouseNameList();

}