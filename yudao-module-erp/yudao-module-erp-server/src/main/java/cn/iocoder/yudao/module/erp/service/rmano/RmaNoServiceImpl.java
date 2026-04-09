package cn.iocoder.yudao.module.erp.service.rmano;

import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.lock.annotation.Lock4j;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmano.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmano.RmaNoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmano.RmaNoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA客退申请编号 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaNoServiceImpl implements RmaNoService {

    private static final String DATE_FORMATE_PATTERN = "yyyyMMdd";
    private static final String FORMATE_STR = "%04d%04d";

    @Resource
    private RmaNoMapper rmaNoMapper;

    @Override
    public Integer createRmaNo(RmaNoSaveReqVO createReqVO) {
        // 插入
        RmaNoDO rmaNo = BeanUtils.toBean(createReqVO, RmaNoDO.class);
        rmaNoMapper.insert(rmaNo);
        // 返回
        return rmaNo.getId();
    }

    @Override
    public void updateRmaNo(RmaNoSaveReqVO updateReqVO) {
        // 校验存在
        validateRmaNoExists(updateReqVO.getId());
        // 更新
        RmaNoDO updateObj = BeanUtils.toBean(updateReqVO, RmaNoDO.class);
        rmaNoMapper.updateById(updateObj);
    }

    @Override
    public void deleteRmaNo(Integer id) {
        // 校验存在
        validateRmaNoExists(id);
        // 删除
        rmaNoMapper.deleteById(id);
    }

    private void validateRmaNoExists(Integer id) {
        if (rmaNoMapper.selectById(id) == null) {
            throw exception(RMA_NO_NOT_EXISTS);
        }
    }

    @Override
    public RmaNoDO getRmaNo(Integer id) {
        return rmaNoMapper.selectById(id);
    }

    @Override
    public PageResult<RmaNoDO> getRmaNoPage(RmaNoPageReqVO pageReqVO) {
        return rmaNoMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"'erp:rma:generate-no"}, expire = 30000, acquireTimeout = 30000)
    public String generateRmaNo(){
        LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        int day = Integer.valueOf(DateTimeFormatter.ofPattern(DATE_FORMATE_PATTERN).format(now));
        RmaNoDO rmaNoDO = rmaNoMapper.selectFirstOne(new LambdaQueryWrapperX<RmaNoDO>().eq(RmaNoDO::getDay, day)) ;
        int no = rmaNoDO == null ? 1 : rmaNoDO.getNo() + 1;
        String fullNo = generateFullNo(day, no);
        if(rmaNoDO == null){
            rmaNoMapper.insert(new RmaNoDO().setDay(day).setNo(no).setFullNo(fullNo));
        }else{
            rmaNoMapper.update(new RmaNoDO().setNo(no).setFullNo(fullNo), new LambdaQueryWrapperX<RmaNoDO>().eq(RmaNoDO::getDay, day));
        }
        return fullNo;
    }

    private static String generateFullNo(int day, int no){
        return String.format(FORMATE_STR, day, no);
    }
}