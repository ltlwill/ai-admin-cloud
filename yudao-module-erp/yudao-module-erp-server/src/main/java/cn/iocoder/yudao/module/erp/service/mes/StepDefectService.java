package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import jakarta.validation.Valid;

import java.util.List;

public interface StepDefectService {

    List<DefectTopVO> SelectDefectTop(MesQueryVO query);

    List<WipYieldVO> SelectWipYield(MesQueryVO query);

}
