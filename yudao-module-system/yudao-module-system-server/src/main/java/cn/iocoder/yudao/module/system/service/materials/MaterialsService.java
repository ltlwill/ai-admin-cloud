package cn.iocoder.yudao.module.system.service.materials;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.system.controller.admin.materials.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.materials.MaterialsDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 系统物料 Service 接口
 *
 * @author 星汉管理员
 */
public interface MaterialsService {

    /**
     * 创建系统物料
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterials(@Valid MaterialsSaveReqVO createReqVO);

    /**
     * 更新系统物料
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterials(@Valid MaterialsSaveReqVO updateReqVO);

    /**
     * 删除系统物料
     *
     * @param id 编号
     */
    void deleteMaterials(Integer id);

    /**
     * 获得系统物料
     *
     * @param id 编号
     * @return 系统物料
     */
    MaterialsDO getMaterials(Integer id);

    /**
     * 获得系统物料分页
     *
     * @param pageReqVO 分页查询
     * @return 系统物料分页
     */
    PageResult<MaterialsDO> getMaterialsPage(MaterialsPageReqVO pageReqVO);

}