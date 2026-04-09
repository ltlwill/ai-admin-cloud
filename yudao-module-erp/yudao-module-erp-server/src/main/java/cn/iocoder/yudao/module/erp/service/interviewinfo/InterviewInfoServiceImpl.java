package cn.iocoder.yudao.module.erp.service.interviewinfo;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.interviewinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.interviewinfo.InterviewInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.interviewinfo.InterviewInfoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 面试用户信息 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class InterviewInfoServiceImpl implements InterviewInfoService {

    @Resource
    private InterviewInfoMapper interviewInfoMapper;

    @Override
    public Long createInterviewInfo(InterviewInfoSaveReqVO createReqVO) {
        // 插入
        InterviewInfoDO interviewInfo = BeanUtils.toBean(createReqVO, InterviewInfoDO.class);
        interviewInfoMapper.insert(interviewInfo);
        // 返回
        return interviewInfo.getId();
    }

    public Long createInterviewSms(InterviewInfoSaveReqVO createReqVO) {
        Long id = createInterviewInfo(createReqVO);
        return id;
    }


    @Override
    public void updateInterviewInfo(InterviewInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateInterviewInfoExists(updateReqVO.getId());
        // 更新
        InterviewInfoDO updateObj = BeanUtils.toBean(updateReqVO, InterviewInfoDO.class);
        interviewInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteInterviewInfo(Long id) {
        // 校验存在
        validateInterviewInfoExists(id);
        // 删除
        interviewInfoMapper.deleteById(id);
    }

    private void validateInterviewInfoExists(Long id) {
        if (interviewInfoMapper.selectById(id) == null) {
            throw exception(INTERVIEW_INFO_NOT_EXISTS);
        }
    }

    @Override
    public InterviewInfoDO getInterviewInfo(Long id) {
        return interviewInfoMapper.selectById(id);
    }

    @Override
    public PageResult<InterviewInfoDO> getInterviewInfoPage(InterviewInfoPageReqVO pageReqVO) {
        return interviewInfoMapper.selectPage(pageReqVO);
    }

}