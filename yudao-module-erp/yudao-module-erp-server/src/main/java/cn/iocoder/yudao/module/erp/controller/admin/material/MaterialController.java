package cn.iocoder.yudao.module.erp.controller.admin.material;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.material.OrderDO;
import cn.iocoder.yudao.module.erp.service.material.MaterialService;
import cn.iocoder.yudao.module.erp.service.material.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 -  物料")
@RestController
@RequestMapping("/erp/material")
@Validated
public class MaterialController {

    @Resource
    private MaterialService materialService;
    @Resource
    private OrderService orderService;

    @GetMapping("/get-list")
    public CommonResult<List<MaterialDO>> getList() {
        List<MaterialDO> list = materialService.getList();
        return success(list);
    }

    @GetMapping("/get-order-list")
    public CommonResult<List<OrderDO>> getOrderList() {
        List<OrderDO> list = orderService.getList();
        return success(list);
    }


}