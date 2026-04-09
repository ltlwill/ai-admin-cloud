package cn.iocoder.yudao.module.system.dal.mysql.materials;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.materials.MaterialsDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.system.controller.admin.materials.vo.*;

/**
 * 系统物料 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface MaterialsMapper extends BaseMapperX<MaterialsDO> {

    default PageResult<MaterialsDO> selectPage(MaterialsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialsDO>()
                .eqIfPresent(MaterialsDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(MaterialsDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(MaterialsDO::getSpecification, reqVO.getSpecification())
                .eqIfPresent(MaterialsDO::getChipChannels, reqVO.getChipChannels())
                .eqIfPresent(MaterialsDO::getShellType, reqVO.getShellType())
                .betweenIfPresent(MaterialsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaterialsDO::getId));
    }

}