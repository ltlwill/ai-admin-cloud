package cn.iocoder.yudao.module.erp.dal.mysql.tcas;
import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipRateReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpWipRcardProfileDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
@DS(DataSourceEnum.MES)
public interface ErpWipRcardProfileMapper extends BaseMapperX<ErpWipRcardProfileDO> {

    List<ErpWipRcardProfileDO> selectWipRcardProfileList(ChipRateReqVO chipRateReqVO);


    List<ErpWipRcardProfileDO> selectWipRcardProfileListByRcardNo(ChipRateReqVO chipRateReqVO);

}
