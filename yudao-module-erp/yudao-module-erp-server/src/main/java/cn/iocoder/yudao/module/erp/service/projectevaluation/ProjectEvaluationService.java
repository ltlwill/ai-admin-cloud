package cn.iocoder.yudao.module.erp.service.projectevaluation;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.dto.SaleOpportunityDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 项目价值评估 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProjectEvaluationService {

    /**
     * 创建项目价值评估
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProjectEvaluation(@Valid ProjectEvaluationSaveReqVO createReqVO);

    /**
     * 更新项目价值评估
     *
     * @param updateReqVO 更新信息
     */
    void updateProjectEvaluation(@Valid ProjectEvaluationSaveReqVO updateReqVO);

    /**
     * 更新项目价值评估明细
     * @param updateReqVO
     * @return
     */
    ProjectEvaluationRespVO updateProjectEvaluationDetails(ProjectEvaluationUpdateDetailReqVO updateReqVO);

    /**
     * 删除项目价值评估
     *
     * @param id 编号
     */
    void deleteProjectEvaluation(Long id);

    /**
     * 获得项目价值评估
     *
     * @param id 编号
     * @return 项目价值评估
     */
    ProjectEvaluationDO getProjectEvaluation(Long id);

    /**
     * 获得项目价值评估明细
     *
     * @param id 编号
     * @return 项目价值评估
     */
    ProjectEvaluationRespVO getProjectEvaluationDetailById(Long id);

    /**
     * 获得项目价值评估分页
     *
     * @param pageReqVO 分页查询
     * @return 项目价值评估分页
     */
    PageResult<ProjectEvaluationDO> getProjectEvaluationPage(ProjectEvaluationPageReqVO pageReqVO);

    /**
     * 获得项目价值评估分页
     * @param pageReqVO
     * @return
     */
    PageResult<ProjectEvaluationResultRespVO> getProjectEvaluationResultPage(ProjectEvaluationPageReqVO pageReqVO);

    /**
     * 同步项目价值评估项目
     *
     * @param dtoList 项目价值评估
     */
    void syncProjects(List<SaleOpportunityDTO> dtoList);

    /**
     * 更新PLM项目编号
     * @param code
     * @param plmCode
     */
    void updatePlmCodeByCode(String code, String plmCode);

    /**
     * 更新项目规格型号和壳名
     * @param code
     * @param specModel
     * @param shellName
     */
    void updateSpecModelAndShellNameByCode(String code, String specModel, String shellName, String projectLevel);

    /**
     * 获取初始化数据
     * @return
     */
    Map<String,Object> getInitData();

    /**
     * 查询项目阶段数据
     * @param stageName
     * @return
     */
    List<ProjectEvaluationRdTptRespVO> queryStageData(String stageName);

    /**
     * 重置项目阶段数据
     * @param id
     * @param fieldNames
     */
    void resetStageInfo(Long id, List<String> fieldNames);

    /**
     * 升级项目阶段数据
     */
    void upgradeProjectStageInfo();

    /**
     * 终止项目
     * @param id
     * @param terminationReason
     */
    ProjectEvaluationDO terminateProject(Long id, String terminationReason);

    /**
     * 终止项目
     * @param code
     * @param terminationReason
     * @return
     */
    ProjectEvaluationDO terminateProjectByCode(String code, String terminationReason);

    /**
     * 取消终止项目
     * @param id
     */
    ProjectEvaluationDO cancelTerminateProject(Long id);

    /**
     * 取消终止项目
     * @param code
     * @return
     */
    ProjectEvaluationDO cancelTerminateProjectByCode(String code);

}