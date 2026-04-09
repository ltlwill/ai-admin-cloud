package cn.iocoder.yudao.module.erp.dal.mysql.receiptnote;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.receiptnote.ReceiptNoteDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.receiptnote.vo.*;

/**
 * 收料通知单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ReceiptNoteMapper extends BaseMapperX<ReceiptNoteDO> {

    default PageResult<ReceiptNoteDO> selectPage(ReceiptNotePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReceiptNoteDO>()
                .eqIfPresent(ReceiptNoteDO::getNo, reqVO.getNo())
                .betweenIfPresent(ReceiptNoteDO::getReceiptDate, reqVO.getReceiptDate())
                .eqIfPresent(ReceiptNoteDO::getSupplier, reqVO.getSupplier())
                .eqIfPresent(ReceiptNoteDO::getReceivingOrganization, reqVO.getReceivingOrganization())
                .eqIfPresent(ReceiptNoteDO::getDocumentStatus, reqVO.getDocumentStatus())
                .eqIfPresent(ReceiptNoteDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ReceiptNoteDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(ReceiptNoteDO::getReceiptUnit, reqVO.getReceiptUnit())
                .eqIfPresent(ReceiptNoteDO::getDeliveryQuantity, reqVO.getDeliveryQuantity())
                .eqIfPresent(ReceiptNoteDO::getWarehouse, reqVO.getWarehouse())
                .eqIfPresent(ReceiptNoteDO::getStorageLocation, reqVO.getStorageLocation())
                .eqIfPresent(ReceiptNoteDO::getLocCustomerWhCode, reqVO.getLocCustomerWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocCustomerWhName, reqVO.getLocCustomerWhName())
                .eqIfPresent(ReceiptNoteDO::getLocSubcontractWhCode, reqVO.getLocSubcontractWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocSubcontractWhName, reqVO.getLocSubcontractWhName())
                .eqIfPresent(ReceiptNoteDO::getLocFinishedGroupCode, reqVO.getLocFinishedGroupCode())
                .likeIfPresent(ReceiptNoteDO::getLocFinishedGroupName, reqVO.getLocFinishedGroupName())
                .eqIfPresent(ReceiptNoteDO::getLocIncomingDefWhCode, reqVO.getLocIncomingDefWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocIncomingDefWhName, reqVO.getLocIncomingDefWhName())
                .eqIfPresent(ReceiptNoteDO::getLocMoldWhCode, reqVO.getLocMoldWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocMoldWhName, reqVO.getLocMoldWhName())
                .eqIfPresent(ReceiptNoteDO::getLocInternalWhCode, reqVO.getLocInternalWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocInternalWhName, reqVO.getLocInternalWhName())
                .eqIfPresent(ReceiptNoteDO::getLocAmazonWhCode, reqVO.getLocAmazonWhCode())
                .likeIfPresent(ReceiptNoteDO::getLocAmazonWhName, reqVO.getLocAmazonWhName())
                .eqIfPresent(ReceiptNoteDO::getOrderNumber, reqVO.getOrderNumber())
                .eqIfPresent(ReceiptNoteDO::getLineStatus, reqVO.getLineStatus())
                .eqIfPresent(ReceiptNoteDO::getSupplierDeliveryNote, reqVO.getSupplierDeliveryNote())
                .orderByDesc(ReceiptNoteDO::getId));
    }

}