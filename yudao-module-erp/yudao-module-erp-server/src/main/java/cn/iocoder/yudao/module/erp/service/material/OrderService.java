package cn.iocoder.yudao.module.erp.service.material;

import cn.iocoder.yudao.module.erp.dal.dataobject.material.OrderDO;

import java.util.List;

public interface OrderService {

    List<OrderDO> getList();
}
