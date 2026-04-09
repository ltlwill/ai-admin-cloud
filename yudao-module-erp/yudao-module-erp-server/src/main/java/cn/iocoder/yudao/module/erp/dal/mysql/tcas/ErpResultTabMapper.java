package cn.iocoder.yudao.module.erp.dal.mysql.tcas;


import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipFailRateReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpChipTestDataDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
@DS(DataSourceEnum.TCAS)
public interface ErpResultTabMapper {

    List<ErpChipTestDataDO> selectResultTabData(ChipFailRateReqVO chipFailRateReqVO);


}
