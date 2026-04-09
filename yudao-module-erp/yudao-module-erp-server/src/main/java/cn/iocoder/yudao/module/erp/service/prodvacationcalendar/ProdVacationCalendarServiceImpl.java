package cn.iocoder.yudao.module.erp.service.prodvacationcalendar;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail.ProdVacationCalendarDetailDO;
import cn.iocoder.yudao.module.erp.service.prodvacationcalendardetail.ProdVacationCalendarDetailService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendar.ProdVacationCalendarDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.prodvacationcalendar.ProdVacationCalendarMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产休假日历 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProdVacationCalendarServiceImpl implements ProdVacationCalendarService {

    @Resource
    private ProdVacationCalendarDetailService prodVacationCalendarDetailService;
    @Resource
    private ProdVacationCalendarMapper prodVacationCalendarMapper;



    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProdVacationCalendar(ProdVacationCalendarSaveReqVO createReqVO) {
        List<ProdVacationCalendarDO> doList = prodVacationCalendarMapper.selectList(new LambdaQueryWrapperX<ProdVacationCalendarDO>()
                .eqIfPresent(ProdVacationCalendarDO::getShopFloorId, createReqVO.getShopFloorId())
                .eqIfPresent(ProdVacationCalendarDO::getProduceLineId, createReqVO.getProduceLineId())
                .eqIfPresent(ProdVacationCalendarDO::getYear, createReqVO.getYear())
                .eqIfPresent(ProdVacationCalendarDO::getStatus, 0));
        if(CollectionUtils.isNotEmpty(doList)){
            throw exception(PROD_VACATION_CALENDAR_IS_EXISTS);
        }
        // 插入
        ProdVacationCalendarDO prodVacationCalendar = BeanUtils.toBean(createReqVO, ProdVacationCalendarDO.class);
        prodVacationCalendarMapper.insert(prodVacationCalendar);
        createVacationCalendarDetails(prodVacationCalendar);
        // 返回
        return prodVacationCalendar.getId();
    }

    private void createVacationCalendarDetails(ProdVacationCalendarDO calendar){
        int year = Integer.parseInt(calendar.getYear());
        final List<Integer> workDaysOfWeek = Arrays.asList(calendar.getWorkDateInfo().split(","))
                .stream()
                .map(s -> Integer.valueOf(s))
                .collect(Collectors.toList());
        final int startMonth = 1, endMonth = 12;
        final List<ProdVacationCalendarDetailDO> detailDOList = new ArrayList<>();
        for (int month = startMonth; month <= endMonth; month++) {
            LocalDate date = LocalDate.of(year,month,1);
            int lastDayOfMonth = date.with(TemporalAdjusters.lastDayOfMonth()).getDayOfMonth();
            for(int day = 1;day <= lastDayOfMonth; day++){
                date = LocalDate.of(year,month,day);
                int dayOfWeek = date.getDayOfWeek().getValue();
                if(!workDaysOfWeek.contains(dayOfWeek)){
                    ProdVacationCalendarDetailDO detailDO = ProdVacationCalendarDetailDO.builder()
                            .calendarId(calendar.getId())
                            .vacationYear(year + "")
                            .vacationMonth(month + "")
                            .vacationDay(day + "")
                            .vacationDate(formateDate(year,month,day))
                            .build();
                    detailDOList.add(detailDO);
                }
            }
        }
        if(CollectionUtils.isNotEmpty(detailDOList)){
            prodVacationCalendarDetailService.batchSaveProdVacationCalendarDetailDO(detailDOList);
        }
    }

    private String formateDate(int year, int month, int day){
        return formateIntegerValueOfDate(year) + "-" + formateIntegerValueOfDate(month) + "-" + formateIntegerValueOfDate(day);
    }

    private String formateIntegerValueOfDate(int val){
        return val < 10 ? "0" + val : val + "";
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProdVacationCalendar(ProdVacationCalendarSaveReqVO updateReqVO) {
        // 校验存在
        validateProdVacationCalendarExists(updateReqVO.getId());
        // 更新
        ProdVacationCalendarDO updateObj = BeanUtils.toBean(updateReqVO, ProdVacationCalendarDO.class);
        prodVacationCalendarMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProdVacationCalendar(Long id) {
        // 校验存在
        validateProdVacationCalendarExists(id);
        // 删除
        prodVacationCalendarMapper.deleteById(id);
        // 删除明细
        prodVacationCalendarDetailService.deleteByCalendarId(id);
    }

    private void validateProdVacationCalendarExists(Long id) {
        if (prodVacationCalendarMapper.selectById(id) == null) {
            throw exception(PROD_VACATION_CALENDAR_NOT_EXISTS);
        }
    }

    @Override
    public ProdVacationCalendarDO getProdVacationCalendar(Long id) {
        return prodVacationCalendarMapper.selectById(id);
    }

    @Override
    public PageResult<ProdVacationCalendarDO> getProdVacationCalendarPage(ProdVacationCalendarPageReqVO pageReqVO) {
        return prodVacationCalendarMapper.selectPage(pageReqVO);
    }

}