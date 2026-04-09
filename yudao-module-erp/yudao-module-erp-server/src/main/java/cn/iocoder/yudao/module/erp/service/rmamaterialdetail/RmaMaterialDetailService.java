package cn.iocoder.yudao.module.erp.service.rmamaterialdetail;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail.RmaMaterialDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * RMA退货申请明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaMaterialDetailService {

    /**
     * 创建RMA退货申请明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRmaMaterialDetail(@Valid RmaMaterialDetailSaveReqVO createReqVO);

    /**
     * 更新RMA退货申请明细
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaMaterialDetail(@Valid RmaMaterialDetailSaveReqVO updateReqVO);

    /**
     * 删除RMA退货申请明细
     *
     * @param id 编号
     */
    void deleteRmaMaterialDetail(Integer id);

    /**
     * 获得RMA退货申请明细
     *
     * @param id 编号
     * @return RMA退货申请明细
     */
    RmaMaterialDetailDO getRmaMaterialDetail(Integer id);

    /**
     * 获得RMA退货申请明细分页
     *
     * @param pageReqVO 分页查询
     * @return RMA退货申请明细分页
     */
    PageResult<RmaMaterialDetailDO> getRmaMaterialDetailPage(RmaMaterialDetailPageReqVO pageReqVO);



    Integer batchInsertRmaMaterialDetail(List<RmaMaterialDetailSaveReqVO> list);


    PageResult<RmaMaterialDetailflowRespVO> getRmaMaterialDetailflowPage(RmaMaterialDetailPageReqVO pageReqVO);


    List<RmaMaterialDetailInfoRespVO> getHundredMaterialDetailInfo();

    Integer rmaMaterialDetailInfoSaveOrUpdate(RmaMaterialDetailSaveReqVO rmaMaterialDetailSaveReqVO);

    RmaMaterialDetailDO acceptProductSn(RmaMaterialDetailSaveReqVO reqVO);


    Integer rmaQualityMaterialDetailInfoUpdate(RmaMaterialDetailSaveReqVO rmaMaterialDetailSaveReqVO);

    /**
     * 根据sn号获取生产信息
     */
    void syncDetailsProduceAndWarehouseInfo();

    /**
     * 查询没入仓库的信息
     * @return
     */
    List<RmaMaterialDetailDO> selectMaterialDetail();


    /**
     * 查询要查仓库状态的sn信息
     * @return
     */
    List<RmaMaterialDetailDO> getWarehouseSnMaterialDetail();

}