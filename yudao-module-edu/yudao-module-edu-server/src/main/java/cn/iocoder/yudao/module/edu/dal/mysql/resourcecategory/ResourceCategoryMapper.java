package cn.iocoder.yudao.module.edu.dal.mysql.resourcecategory;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory.ResourceCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo.*;

/**
 * EDU培训教育资源分类 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ResourceCategoryMapper extends BaseMapperX<ResourceCategoryDO> {

    default PageResult<ResourceCategoryDO> selectPage(ResourceCategoryPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryCondition(reqVO));
    }

    default List<ResourceCategoryDO> selectList(ResourceCategoryPageReqVO reqVO){
        return selectList(buildQueryCondition(reqVO));
    }

    default LambdaQueryWrapperX buildQueryCondition(ResourceCategoryPageReqVO reqVO){
        return new LambdaQueryWrapperX<ResourceCategoryDO>()
                .eqIfPresent(ResourceCategoryDO::getParentId, reqVO.getParentId())
                .likeIfPresent(ResourceCategoryDO::getName, reqVO.getName())
                .eqIfPresent(ResourceCategoryDO::getType, reqVO.getType())
                .eqIfPresent(ResourceCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ResourceCategoryDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ResourceCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ResourceCategoryDO::getId);
    }

    Integer selectMaxWeightByParentId(Long parentId);

}