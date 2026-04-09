package cn.iocoder.yudao.module.erp.service.visitorrecords;

import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.visitorrecords.VisitorRecordsDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.visitorrecords.VisitorRecordsMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 访客登记 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class VisitorRecordsServiceImpl implements VisitorRecordsService {

    @Resource
    private VisitorRecordsMapper visitorRecordsMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long createVisitorRecords(VisitorRecordsSaveReqVO createReqVO) {
        // 插入
        VisitorRecordsDO visitorRecords = BeanUtils.toBean(createReqVO, VisitorRecordsDO.class);
        visitorRecordsMapper.insert(visitorRecords);
        // 返回
        return visitorRecords.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public VisitorRecordsDO createVisitorRecordsForOpen(@Valid VisitorRecordsSaveReqVO createReqVO){
        VisitorRecordsDO visitorRecords = BeanUtils.toBean(createReqVO, VisitorRecordsDO.class);
        final DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        visitorRecords.setRegistrationTime(now.format(DateTimeFormatter.ofPattern(FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        visitorRecordsMapper.insert(visitorRecords);
        final String registrationNo = now.format(dtFormatter) + "-" + visitorRecords.getId();
        visitorRecordsMapper.update(VisitorRecordsDO.builder().registrationNo(registrationNo).build(),
                new LambdaQueryWrapperX<VisitorRecordsDO>().eq(VisitorRecordsDO::getId, visitorRecords.getId()));
        visitorRecords.setRegistrationNo(registrationNo);
        return visitorRecords;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateVisitorRecords(VisitorRecordsSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitorRecordsExists(updateReqVO.getId());
        // 更新
        VisitorRecordsDO updateObj = BeanUtils.toBean(updateReqVO, VisitorRecordsDO.class);
        visitorRecordsMapper.updateById(updateObj);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteVisitorRecords(Long id) {
        // 校验存在
        validateVisitorRecordsExists(id);
        // 删除
        visitorRecordsMapper.deleteById(id);
    }

    private void validateVisitorRecordsExists(Long id) {
        if (visitorRecordsMapper.selectById(id) == null) {
            throw exception(VISITOR_RECORDS_NOT_EXISTS);
        }
    }

    @Override
    public VisitorRecordsDO getVisitorRecords(Long id) {
        return visitorRecordsMapper.selectById(id);
    }

    @Override
    public VisitorRecordsDO getVisitorRecordsByPhone(String visitorPhone){
        return visitorRecordsMapper.selectFirstOne(new LambdaQueryWrapperX<VisitorRecordsDO>()
                .eq(VisitorRecordsDO::getVisitorPhone, visitorPhone)
                .orderByDesc(VisitorRecordsDO::getId));
    }

    @Override
    public PageResult<VisitorRecordsDO> getVisitorRecordsPage(VisitorRecordsPageReqVO pageReqVO) {
        return visitorRecordsMapper.selectPage(pageReqVO);
    }

}