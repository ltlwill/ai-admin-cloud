package cn.iocoder.yudao.module.erp.service.outsourcingmateriallist;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingmateriallist.OutsourcingMaterialListDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 委外用料清单 Service 接口
 *
 * @author 星汉管理员
 */
public interface OutsourcingMaterialListService {

    /**
     * 创建委外用料清单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createOutsourcingMaterialList(@Valid OutsourcingMaterialListSaveReqVO createReqVO);

    /**
     * 更新委外用料清单
     *
     * @param updateReqVO 更新信息
     */
    void updateOutsourcingMaterialList(@Valid OutsourcingMaterialListSaveReqVO updateReqVO);

    /**
     * 删除委外用料清单
     *
     * @param id 编号
     */
    void deleteOutsourcingMaterialList(Integer id);

    /**
     * 获得委外用料清单
     *
     * @param id 编号
     * @return 委外用料清单
     */
    OutsourcingMaterialListDO getOutsourcingMaterialList(Integer id);

    /**
     * 获得委外用料清单分页
     *
     * @param pageReqVO 分页查询
     * @return 委外用料清单分页
     */
    PageResult<OutsourcingMaterialListDO> getOutsourcingMaterialListPage(OutsourcingMaterialListPageReqVO pageReqVO);

}