package cn.iocoder.yudao.module.erp.service.jindie;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.MaterialLibraryDO;
import cn.iocoder.yudao.module.erp.dal.sqlserver.materiallibrary.MaterialLibraryMapper;
import com.alibaba.nacos.common.utils.StringUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:43:50
 */
@Service
public class MaterialLibraryServiceImpl implements MaterialLibraryService{

    @Resource
    private MaterialLibraryMapper materialLibraryMapper;

    @Override
    public List<MaterialLibraryDO> getListByMaterialCodes(Collection<String> materialCodes){
        if(CollectionUtil.isEmpty(materialCodes)){
            return null;
        }
        return materialLibraryMapper.selectListByMaterialCodes(materialCodes);
    }

    @Override
    public MaterialLibraryDO getOneByMaterialCode(String materialCode){
        if(StringUtils.isBlank(materialCode)){
            return null;
        }
        return materialLibraryMapper.selectOneByMaterialCode(materialCode);
    }
}
