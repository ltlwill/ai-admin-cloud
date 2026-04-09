package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.DefectTopVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipYieldVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.DefectDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.StepDefectDO;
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
public interface StepDefectMapper extends BaseMapperX<StepDefectDO> {

    List<DefectTopVO>selectDefectTop(@Param("param")MesQueryVO queryVO);

    List<WipYieldVO>selectWipYield(@Param("param")MesQueryVO queryVO);

}
