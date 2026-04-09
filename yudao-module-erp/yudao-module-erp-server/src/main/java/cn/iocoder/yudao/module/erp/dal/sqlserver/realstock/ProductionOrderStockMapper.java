package cn.iocoder.yudao.module.erp.dal.sqlserver.realstock;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.BackOrderVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.ProductionOrderStockDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

/**
 *
 *
 * @author 芋道源码
 */
@Mapper
@DS(DataSourceEnum.JINDIE)
public interface ProductionOrderStockMapper extends BaseMapperX<RealTimeStockDO> {

    /**
     * 通过物料编码查询即时库存
     * @param materialCodeList
     * @param workNoList
     * @return
     */
    List<ProductionOrderStockDO> selectListByMaterialCodes(@Param("workNoList") Collection<String> workNoList,
                                                           @Param("materialCodeList") Collection<String> materialCodeList);

    BigDecimal getRemainOutQtyByEntryId(@Param("entryId") String entryId);


    BigDecimal getSumRemainOutQtyByEntryIds(@Param("entryIds") List<String> entryIds);

     /**
      * @description: 根据id查询未交订单
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2026/1/22 15:17
      */
     List<BackOrderVO> qryBackOrderByEntryIds(@Param("entryIds") List<String> entryIds);

}