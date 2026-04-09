package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.RcardProfileDo;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkOrderDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

/**
 *
 * @author devserver
 */
@Mapper
@DS(DataSourceEnum.MES)
public interface RcardProfileMapper extends BaseMapperX<RcardProfileDo> {


}
