package cn.iocoder.yudao.module.erp.dal.sqlserver.realstock;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

/**
 *
 *
 * @author 芋道源码
 */
@Mapper
@DS(DataSourceEnum.JINDIE)
public interface RealTimeStockMapper extends BaseMapperX<RealTimeStockDO> {

    /**
     * 通过物料编码查询即时库存
     * @param materialCodes
     * @return
     */
    List<RealTimeStockDO> selectListByMaterialCodes(@Param("materialCodes") Collection<String> materialCodes);
}