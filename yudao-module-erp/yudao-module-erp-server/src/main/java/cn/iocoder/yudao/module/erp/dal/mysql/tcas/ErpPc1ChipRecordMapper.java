package cn.iocoder.yudao.module.erp.dal.mysql.tcas;

import java.util.*;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpPc1ChipRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
 * pc1功率记录 Mapper
 *
 * @author 蒋文艺
 */
@Mapper
public interface ErpPc1ChipRecordMapper extends BaseMapperX<ErpPc1ChipRecordDO> {



      List<ErpPc1ChipRecordDO> SelectPowerScatterPlotEchartData(ChipScatterPlotReqVO chipScatterPlotReqVO);

      void deleteByWorkDay(@Param("workDay") String workDay);

}