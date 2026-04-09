package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.DefectTopVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipYieldVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkBomVO;

import java.util.List;

public interface WorkOrderBomService {

    List<WorkBomVO>SelectWorkBom(MesQueryVO queryVO);

}
