package cn.iocoder.yudao.module.erp.service.receiptnote;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.receiptnote.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.receiptnote.ReceiptNoteDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.receiptnote.ReceiptNoteMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 收料通知单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ReceiptNoteServiceImpl implements ReceiptNoteService {

    @Resource
    private ReceiptNoteMapper receiptNoteMapper;

    @Override
    public Integer createReceiptNote(ReceiptNoteSaveReqVO createReqVO) {
        // 插入
        ReceiptNoteDO receiptNote = BeanUtils.toBean(createReqVO, ReceiptNoteDO.class);
        receiptNoteMapper.insert(receiptNote);
        // 返回
        return receiptNote.getId();
    }

    @Override
    public void updateReceiptNote(ReceiptNoteSaveReqVO updateReqVO) {
        // 校验存在
        validateReceiptNoteExists(updateReqVO.getId());
        // 更新
        ReceiptNoteDO updateObj = BeanUtils.toBean(updateReqVO, ReceiptNoteDO.class);
        receiptNoteMapper.updateById(updateObj);
    }

    @Override
    public void deleteReceiptNote(Integer id) {
        // 校验存在
        validateReceiptNoteExists(id);
        // 删除
        receiptNoteMapper.deleteById(id);
    }

    private void validateReceiptNoteExists(Integer id) {
        if (receiptNoteMapper.selectById(id) == null) {
            throw exception(RECEIPT_NOTE_NOT_EXISTS);
        }
    }

    @Override
    public ReceiptNoteDO getReceiptNote(Integer id) {
        return receiptNoteMapper.selectById(id);
    }

    @Override
    public PageResult<ReceiptNoteDO> getReceiptNotePage(ReceiptNotePageReqVO pageReqVO) {
        return receiptNoteMapper.selectPage(pageReqVO);
    }

}