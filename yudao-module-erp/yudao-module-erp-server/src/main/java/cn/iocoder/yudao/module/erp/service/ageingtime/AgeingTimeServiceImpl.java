package cn.iocoder.yudao.module.erp.service.ageingtime;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.ageingtime.AgeingTimeMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 芯片老化时间 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class AgeingTimeServiceImpl implements AgeingTimeService {

    @Resource
    private AgeingTimeMapper ageingTimeMapper;

    @Override
    public Long createAgeingTime(AgeingTimeSaveReqVO createReqVO) {
        // 插入
        AgeingTimeDO ageingTime = BeanUtils.toBean(createReqVO, AgeingTimeDO.class);
        ageingTimeMapper.insert(ageingTime);
        // 返回
        return ageingTime.getId();
    }

    @Override
    public void updateAgeingTime(AgeingTimeSaveReqVO updateReqVO) {
        // 校验存在
        validateAgeingTimeExists(updateReqVO.getId());
        // 更新
        AgeingTimeDO updateObj = BeanUtils.toBean(updateReqVO, AgeingTimeDO.class);
        ageingTimeMapper.updateById(updateObj);
    }

    @Override
    public void deleteAgeingTime(Long id) {
        // 校验存在
        validateAgeingTimeExists(id);
        // 删除
        ageingTimeMapper.deleteById(id);
    }

    private void validateAgeingTimeExists(Long id) {
        if (ageingTimeMapper.selectById(id) == null) {
            throw exception(AGEING_TIME_NOT_EXISTS);
        }
    }

    @Override
    public AgeingTimeDO getAgeingTime(Long id) {
        return ageingTimeMapper.selectById(id);
    }

    @Override
    public PageResult<AgeingTimeDO> getAgeingTimePage(AgeingTimePageReqVO pageReqVO) {
        return ageingTimeMapper.selectPage(pageReqVO);
    }

    /**
     * 获取ERP 芯片老化时间 列表
     *
     * @return
     */
    @Override
    public List<AgeingTimeDO> qyAgeingTimeDOList() {
        List<AgeingTimeDO> ageingTimeList = ageingTimeMapper.selectList(new LambdaQueryWrapper<AgeingTimeDO>()
                .eq(AgeingTimeDO::getStatus, 0)
                .eq(AgeingTimeDO::getDeleted, 0));
        return ageingTimeList;
    }

}