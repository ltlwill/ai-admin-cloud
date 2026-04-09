package cn.iocoder.yudao.module.erp.service.material;

import cn.iocoder.yudao.module.erp.dal.dataobject.material.OrderDO;
import cn.iocoder.yudao.module.erp.dal.sqlserver.order.OrderMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Resource
    private OrderMapper orderMapper;

    @Override
    public List<OrderDO> getList(){
        return orderMapper.selectList();
    }
}
