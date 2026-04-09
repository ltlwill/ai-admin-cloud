package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkBomVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkOrderBomDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkOrderDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 * @author devserver
 */
@Mapper
@DS(DataSourceEnum.MES)
public interface WorkOrderBomMapper extends BaseMapperX<WorkOrderBomDO> {

    List<WorkBomVO>selectWorkBom(@Param("param")MesQueryVO queryVO);
}
