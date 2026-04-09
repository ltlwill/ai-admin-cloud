package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.PackAgeBatchVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.PackageBatch;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author devserver
* @description 针对表【package_batch】的数据库操作Mapper
* @createDate 2026-01-05 09:39:01
* @Entity generator.domain.PackageBatch
*/
@Mapper
@DS(DataSourceEnum.xh_line)
public interface PackageBatchMapper extends BaseMapper<PackageBatch> {

    /**
     * 批量仓库数据
     * @param data
     */
    void ignoreInsertList(List<PackageBatch> data);

    /**
     *
     *批量修改数据
     * */
    /*void updateList(@Param("date") List<PackAgeBatchVO> data);*/


    List<PackageBatch>  getSnPackageStatus(@Param("snList") List<String> snList);

}




