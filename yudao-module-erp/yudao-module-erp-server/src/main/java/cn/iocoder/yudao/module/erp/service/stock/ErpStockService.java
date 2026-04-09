package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockDO;
import jakarta.validation.Valid;

import java.math.BigDecimal;

/**
 * ERP 产品库存 Service 接口
 *
 * @author 星汉管理员
 */
public interface ErpStockService {

    /**
     * 获得产品库存
     *
     * @param id 编号
     * @return 库存
     */
    ErpStockDO getStock(Long id);

    /**
     * 基于产品 + 仓库，获得产品库存
     *
     * @param productId 产品编号
     * @param warehouseId 仓库编号
     * @return 产品库存
     */
    ErpStockDO getStock(Long productId, Long warehouseId);

    /**
     * 获得产品库存数量
     *
     * 如果不存在库存记录，则返回 0
     *
     * @param productId 产品编号
     * @return 产品库存数量
     */
    BigDecimal getStockCount(Long productId);


    /**
     * 增量更新产品库存数量
     *
     * @param productId 产品编号
     * @param warehouseId 仓库编号
     * @param count 增量数量：正数，表示增加；负数，表示减少
     * @return 更新后的库存
     */
    BigDecimal updateStockCountIncrement(Long productId, Long warehouseId, BigDecimal count);

    /**
     * 创建ERP 产品库存
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStock(@Valid ErpStockSaveReqVO createReqVO);

    /**
     * 更新ERP 产品库存
     *
     * @param updateReqVO 更新信息
     */
    void updateStock(@Valid ErpStockSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品库存
     *
     * @param id 编号
     */
    void deleteStock(Long id);


    /**
     * 获得ERP 产品库存分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品库存分页
     */
    PageResult<ErpStockDO> getStockPage(ErpStockPageReqVO pageReqVO);

}