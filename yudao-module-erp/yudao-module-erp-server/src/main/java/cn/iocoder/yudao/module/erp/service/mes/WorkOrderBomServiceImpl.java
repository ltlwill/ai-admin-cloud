package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.DefectTopVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipYieldVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkBomVO;
import cn.iocoder.yudao.module.erp.dal.mysql.productionavailableproduct.ProductionAvailableProductMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.StepDefectMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.WorkOrderBomMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class WorkOrderBomServiceImpl implements WorkOrderBomService{

    @Resource
    private WorkOrderBomMapper workOrderBomMapper ;

    @Resource
    private ProductionAvailableProductMapper productionAvailableProductMapper;


    @Override
    public List<WorkBomVO> SelectWorkBom(MesQueryVO query) {
        if (query.getStartTime() == null && query.getLineCode() == null && query.getOrderNo() == null ) {
            query.setStartTime(new Date().getTime());
        }
        List<WorkBomVO> workBomVOS = this.workOrderBomMapper.selectWorkBom(query);
        return workBomVOS;
    }
}
