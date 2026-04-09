package cn.iocoder.yudao.module.erp.service.productionbom;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionbom.ProductionBomDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 生产用料清单 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionBomService {

    /**
     * 创建生产用料清单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionBom(@Valid ProductionBomSaveReqVO createReqVO);

    /**
     * 更新生产用料清单
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionBom(@Valid ProductionBomSaveReqVO updateReqVO);

    /**
     * 删除生产用料清单
     *
     * @param id 编号
     */
    void deleteProductionBom(Integer id);

    /**
     * 获得生产用料清单
     *
     * @param id 编号
     * @return 生产用料清单
     */
    ProductionBomDO getProductionBom(Integer id);

    /**
     * 获得生产用料清单分页
     *
     * @param pageReqVO 分页查询
     * @return 生产用料清单分页
     */
    PageResult<ProductionBomDO> getProductionBomPage(ProductionBomPageReqVO pageReqVO);

}