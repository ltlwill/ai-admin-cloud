package cn.iocoder.yudao.module.erp.service.material;

import cn.iocoder.yudao.module.erp.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.erp.dal.postresql.material.MaterialMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialServiceImpl  implements MaterialService{

    @Resource
    private MaterialMapper materialMapper;

    @Override
    public List<MaterialDO> getList(){
        return materialMapper.selectList();
    }
}
