package cn.iocoder.yudao.module.erp.service.interviewinfo;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.interviewinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.interviewinfo.InterviewInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 面试用户信息 Service 接口
 *
 * @author 星汉管理员
 */
public interface InterviewInfoService {

    /**
     * 创建面试用户信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInterviewInfo(@Valid InterviewInfoSaveReqVO createReqVO);
     /**
      * @description: 创建并发送面试信息
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/8/12 9:33
      */
    Long createInterviewSms(InterviewInfoSaveReqVO createReqVO);

    /**
     * 更新面试用户信息
     *
     * @param updateReqVO 更新信息
     */
    void updateInterviewInfo(@Valid InterviewInfoSaveReqVO updateReqVO);

    /**
     * 删除面试用户信息
     *
     * @param id 编号
     */
    void deleteInterviewInfo(Long id);

    /**
     * 获得面试用户信息
     *
     * @param id 编号
     * @return 面试用户信息
     */
    InterviewInfoDO getInterviewInfo(Long id);

    /**
     * 获得面试用户信息分页
     *
     * @param pageReqVO 分页查询
     * @return 面试用户信息分页
     */
    PageResult<InterviewInfoDO> getInterviewInfoPage(InterviewInfoPageReqVO pageReqVO);

}