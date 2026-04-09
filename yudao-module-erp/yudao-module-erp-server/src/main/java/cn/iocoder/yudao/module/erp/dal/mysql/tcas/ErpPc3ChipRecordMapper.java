package cn.iocoder.yudao.module.erp.dal.mysql.tcas;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpPc3ChipRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * pc3功率，波长，波长漂移记录 Mapper
 *
 * @author 蒋文艺
 */
@Mapper
public interface ErpPc3ChipRecordMapper extends BaseMapperX<ErpPc3ChipRecordDO> {

    List<ErpPc3ChipRecordDO> selectPc3ScatterPlotEchartData(ChipScatterPlotReqVO chipScatterPlotReqVO);

    void deleteByWorkDay(@Param("workDay") String workDay);
}