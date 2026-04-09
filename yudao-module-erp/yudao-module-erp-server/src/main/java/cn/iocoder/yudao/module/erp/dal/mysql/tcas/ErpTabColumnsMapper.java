package cn.iocoder.yudao.module.erp.dal.mysql.tcas;


import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
@DS(DataSourceEnum.TCAS)
public interface ErpTabColumnsMapper {

    List<String> getTableColumns(String dbName,String tableName);


}
