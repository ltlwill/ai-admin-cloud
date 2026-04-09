package cn.iocoder.yudao.module.erp.service.material;

import cn.iocoder.yudao.module.erp.dal.dataobject.material.MaterialDO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MaterialService {

    List<MaterialDO> getList();
}
