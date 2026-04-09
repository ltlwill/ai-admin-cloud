package cn.iocoder.yudao.module.erp.dal.sqlserver.materiallibrary;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.MaterialLibraryDO;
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
public interface MaterialLibraryMapper extends BaseMapperX<RealTimeStockDO> {

    /**
     * 通过批量物料编码查询
     * @param materialCodes
     * @return
     */
    List<MaterialLibraryDO> selectListByMaterialCodes(@Param("materialCodes") Collection<String> materialCodes);

    /**
     * 通过物料编码查询
     * @param materialCode
     * @return
     */
    MaterialLibraryDO selectOneByMaterialCode(@Param("materialCode") String materialCode);
}