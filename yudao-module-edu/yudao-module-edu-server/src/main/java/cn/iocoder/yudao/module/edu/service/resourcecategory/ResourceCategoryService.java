package cn.iocoder.yudao.module.edu.service.resourcecategory;

import java.util.*;

import cn.hutool.core.lang.tree.TreeNode;
import cn.iocoder.yudao.module.edu.util.TreeUtils;
import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory.ResourceCategoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * EDU培训教育资源分类 Service 接口
 *
 * @author 星汉管理员
 */
public interface ResourceCategoryService {

    /**
     * 创建EDU培训教育资源分类
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createResourceCategory(@Valid ResourceCategorySaveReqVO createReqVO);

    /**
     * 更新EDU培训教育资源分类
     *
     * @param updateReqVO 更新信息
     */
    void updateResourceCategory(@Valid ResourceCategorySaveReqVO updateReqVO);

    /**
     * 删除EDU培训教育资源分类
     *
     * @param id 编号
     */
    void deleteResourceCategory(Long id);

    /**
     * 获得EDU培训教育资源分类
     *
     * @param id 编号
     * @return EDU培训教育资源分类
     */
    ResourceCategoryDO getResourceCategory(Long id);

    /**
     * 获得EDU培训教育资源分类分页
     *
     * @param pageReqVO 分页查询
     * @return EDU培训教育资源分类分页
     */
    PageResult<ResourceCategoryDO> getResourceCategoryPage(ResourceCategoryPageReqVO pageReqVO);

    /**
     * 获得EDU培训教育资源分类
     * @return EDU培训教育资源分类
     */
    List<ResourceCategoryDO> getSimpleResourceCategoryList(ResourceCategoryPageReqVO pageReqVO);

    /**
     * 获得EDU培训教育资源分类树
     * @return EDU培训教育资源分类树
     */
    List<TreeUtils.ResourceCategoryTreeNode> getResourceCategoryTreeData(Long parentId, Integer type);
}