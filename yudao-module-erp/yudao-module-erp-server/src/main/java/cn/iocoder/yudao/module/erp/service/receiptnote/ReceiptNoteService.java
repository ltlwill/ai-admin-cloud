package cn.iocoder.yudao.module.erp.service.receiptnote;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.receiptnote.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.receiptnote.ReceiptNoteDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 收料通知单 Service 接口
 *
 * @author 星汉管理员
 */
public interface ReceiptNoteService {

    /**
     * 创建收料通知单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createReceiptNote(@Valid ReceiptNoteSaveReqVO createReqVO);

    /**
     * 更新收料通知单
     *
     * @param updateReqVO 更新信息
     */
    void updateReceiptNote(@Valid ReceiptNoteSaveReqVO updateReqVO);

    /**
     * 删除收料通知单
     *
     * @param id 编号
     */
    void deleteReceiptNote(Integer id);

    /**
     * 获得收料通知单
     *
     * @param id 编号
     * @return 收料通知单
     */
    ReceiptNoteDO getReceiptNote(Integer id);

    /**
     * 获得收料通知单分页
     *
     * @param pageReqVO 分页查询
     * @return 收料通知单分页
     */
    PageResult<ReceiptNoteDO> getReceiptNotePage(ReceiptNotePageReqVO pageReqVO);

}