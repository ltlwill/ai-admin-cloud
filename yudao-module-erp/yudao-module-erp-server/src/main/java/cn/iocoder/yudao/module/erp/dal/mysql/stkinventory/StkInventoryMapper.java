package cn.iocoder.yudao.module.erp.dal.mysql.stkinventory;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.stkinventory.StkInventoryDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 即时库存 Mapper
 *
 * @author 星汉管理员
 */
@DS(DataSourceEnum.JINDIE)
@Mapper
public interface StkInventoryMapper extends BaseMapperX<StkInventoryDO> {


    default PageResult<StkInventoryDO> selectPage(StkInventoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StkInventoryDO>()
                .eqIfPresent(StkInventoryDO::getFid, reqVO.getFid())
                .eqIfPresent(StkInventoryDO::getFstockorgid, reqVO.getFstockorgid())
                .eqIfPresent(StkInventoryDO::getFkeepertypeid, reqVO.getFkeepertypeid())
                .eqIfPresent(StkInventoryDO::getFkeeperid, reqVO.getFkeeperid())
                .eqIfPresent(StkInventoryDO::getFownertypeid, reqVO.getFownertypeid())
                .eqIfPresent(StkInventoryDO::getFownerid, reqVO.getFownerid())
                .eqIfPresent(StkInventoryDO::getFstockid, reqVO.getFstockid())
                .eqIfPresent(StkInventoryDO::getFstocklocid, reqVO.getFstocklocid())
                .eqIfPresent(StkInventoryDO::getFauxpropid, reqVO.getFauxpropid())
                .eqIfPresent(StkInventoryDO::getFstockstatusid, reqVO.getFstockstatusid())
                .eqIfPresent(StkInventoryDO::getFlot, reqVO.getFlot())
                .eqIfPresent(StkInventoryDO::getFbomid, reqVO.getFbomid())
                .eqIfPresent(StkInventoryDO::getFmtono, reqVO.getFmtono())
                .eqIfPresent(StkInventoryDO::getFprojectno, reqVO.getFprojectno())
                .betweenIfPresent(StkInventoryDO::getFproducedate, reqVO.getFproducedate())
                .betweenIfPresent(StkInventoryDO::getFexpirydate, reqVO.getFexpirydate())
                .eqIfPresent(StkInventoryDO::getFbaseunitid, reqVO.getFbaseunitid())
                .eqIfPresent(StkInventoryDO::getFbaseqty, reqVO.getFbaseqty())
                .eqIfPresent(StkInventoryDO::getFbaselockqty, reqVO.getFbaselockqty())
                .eqIfPresent(StkInventoryDO::getFsecqty, reqVO.getFsecqty())
                .eqIfPresent(StkInventoryDO::getFseclockqty, reqVO.getFseclockqty())
                .eqIfPresent(StkInventoryDO::getFstockunitid, reqVO.getFstockunitid())
                .eqIfPresent(StkInventoryDO::getFmaterialid, reqVO.getFmaterialid())
                .eqIfPresent(StkInventoryDO::getFqty, reqVO.getFqty())
                .eqIfPresent(StkInventoryDO::getFlockqty, reqVO.getFlockqty())
                .eqIfPresent(StkInventoryDO::getFsecunitid, reqVO.getFsecunitid())
                .eqIfPresent(StkInventoryDO::getFobjecttypeid, reqVO.getFobjecttypeid())
                .eqIfPresent(StkInventoryDO::getFbaseavbqty, reqVO.getFbaseavbqty())
                .eqIfPresent(StkInventoryDO::getFavbqty, reqVO.getFavbqty())
                .eqIfPresent(StkInventoryDO::getFsecavbqty, reqVO.getFsecavbqty())
                .betweenIfPresent(StkInventoryDO::getFupdatetime, reqVO.getFupdatetime())
                .eqIfPresent(StkInventoryDO::getFcombineid, reqVO.getFcombineid())
                .eqIfPresent(StkInventoryDO::getFiseffectived, reqVO.getFiseffectived())
                .eqIfPresent(StkInventoryDO::getFlastmodify, reqVO.getFlastmodify())
                .orderByDesc(StkInventoryDO::getFid));
    }


    IPage<StkInventoryRespVO>  qyStkInventoryListPage(IPage<?> page,
                                                    @Param("reqVO") StkInventoryPageReqVO reqVO);

     /**
      * @description: 查询库存
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/17 16:03
      */
    List<StkInventorySchedulePlanRespVO> qyStkInventoryScheduleList(List<String> materialCodes);
}