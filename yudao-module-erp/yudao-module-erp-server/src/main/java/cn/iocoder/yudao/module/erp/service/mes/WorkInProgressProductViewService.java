package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;

import java.util.List;

public interface WorkInProgressProductViewService {

    PageResult<WorkInProgressProductViewDO> getWorkInProgressProductPageFromView(WorkInProgressProductPageReqVO pageReqVO);

    List<WorkInProgressProductViewDO> selectListWithPageInfo(WorkInProgressProductViewDO reqVO,int pageNo,int pageSize,int offset);

}
