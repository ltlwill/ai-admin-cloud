package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.WorkInProgressProductViewMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class WorkInProgressProductViewServiceImpl implements WorkInProgressProductViewService{

    @Resource
    private WorkInProgressProductViewMapper workInProgressProductViewMapper;

    @Override
    public PageResult<WorkInProgressProductViewDO> getWorkInProgressProductPageFromView(WorkInProgressProductPageReqVO pageReqVO){
        return workInProgressProductViewMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WorkInProgressProductViewDO> selectListWithPageInfo(WorkInProgressProductViewDO reqVO, int pageNo, int pageSize, int offset) {
        return workInProgressProductViewMapper.selectListWithPageInfo(reqVO, pageNo, pageSize, offset);
    }
}
