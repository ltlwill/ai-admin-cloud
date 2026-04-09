package cn.iocoder.yudao.module.erp.service.projectevaluation;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.common.util.object.NamingUtils;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.ProjectEvaluationAttachmentRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo.ProjectRdTimeConfigRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.dto.SaleOpportunityDTO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.dto.SaleOpportunityAttachmentDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment.ProjectEvaluationAttachmentDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.module.erp.dal.mysql.projectevaluationattachment.ProjectEvaluationAttachmentMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.projecttargettimeconfig.ProjectTargetTimeConfigMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity.SaleOpportunityMapper;
import cn.iocoder.yudao.module.erp.enums.ProjectEvaluationConstants;
import cn.iocoder.yudao.module.erp.enums.SaleOpportunityConstants;
import cn.iocoder.yudao.module.erp.service.projectrdtimeconfig.ProjectRdTimeConfigService;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityService;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.projectevaluation.ProjectEvaluationMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 项目价值评估 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class ProjectEvaluationServiceImpl implements ProjectEvaluationService {

    private static final String DATE_TIME_FMT_PATTERN_STR = "yyyy-MM-dd HH:mm:ss";
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(DATE_TIME_FMT_PATTERN_STR);

    @Resource
    private ProjectEvaluationMapper projectEvaluationMapper;
    @Resource
    private SaleOpportunityMapper saleOpportunityMapper;
    @Resource
    private ProjectEvaluationAttachmentMapper projectEvaluationAttachmentMapper;
    @Resource
    private ProjectTargetTimeConfigMapper projectTargetTimeConfigMapper;
    @Resource
    private ProjectRdTimeConfigService projectRdTimeConfigService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProjectEvaluation(ProjectEvaluationSaveReqVO createReqVO) {
        Long count = projectEvaluationMapper.selectCount(ProjectEvaluationDO::getCode,createReqVO.getCode());
        if(count > 0){
            throw exception(PROJECT_EVALUATION_CODE_EXISTS);
        }
        // 插入
        ProjectEvaluationDO projectEvaluation = BeanUtils.toBean(createReqVO, ProjectEvaluationDO.class);
        projectEvaluationMapper.insert(projectEvaluation);
        // 返回
        return projectEvaluation.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProjectEvaluation(ProjectEvaluationSaveReqVO updateReqVO) {
        // 校验存在
        validateProjectEvaluationExists(updateReqVO.getId());
        List<ProjectEvaluationDO> list = projectEvaluationMapper.selectList(new LambdaQueryWrapperX<ProjectEvaluationDO>()
            .ne(ProjectEvaluationDO::getId, updateReqVO.getId()).eq(ProjectEvaluationDO::getCode, updateReqVO.getCode()));
        if(CollectionUtil.isNotEmpty(list)){
            list.forEach(item -> {
                if(StringUtils.isNotBlank(item.getCode()) && item.getCode().equals(updateReqVO.getCode())){
                    throw exception(PROJECT_EVALUATION_CODE_EXISTS);
                }
            });
        }
        // 更新
        ProjectEvaluationDO updateObj = BeanUtils.toBean(updateReqVO, ProjectEvaluationDO.class);
        projectEvaluationMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectEvaluationRespVO updateProjectEvaluationDetails(ProjectEvaluationUpdateDetailReqVO updateReqVO){
        validateProjectEvaluationExists(updateReqVO.getId());
        ProjectEvaluationDO updateDo = BeanUtils.toBean(updateReqVO, ProjectEvaluationDO.class);
        setDefaultTime(updateReqVO, updateDo);
        projectEvaluationMapper.updateById(updateDo);
        processProjectEvaluationAttachments(updateReqVO);
        recalcAndUpdateProjectStageInfo(updateDo.getId());
        return getProjectEvaluationDetailById(updateReqVO.getId());
    }

    private void setDefaultTime(ProjectEvaluationUpdateDetailReqVO updateReqVO,ProjectEvaluationDO updateDo) {
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        if(updateReqVO.isSetDefaultInitiationTime()){
            updateDo.setInitiationTime(now);
        }
        if(updateReqVO.isSetDefaultSeniorRdCompleteTime()){
            updateDo.setSeniorRdCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultDesignCompleteTime()){
            updateDo.setDesignCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultSampleProduceCompleteTime()){
            updateDo.setSampleProduceCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultSellCompleteTime()){
            updateDo.setSellCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultOptDesignCompleteTime()){
            updateDo.setOptDesignCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultMechDesignCompleteTime()){
            updateDo.setMechDesignCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultSoftwareCompleteTime()){
            updateDo.setSoftwareCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultElectronicCompleteTime()){
            updateDo.setElectronicCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultSpecDocCompleteTime()){
            updateDo.setSpecDocCompleteTime(now);
        }
        if(updateReqVO.isSetDefaultMaterialSetTime()){
            updateDo.setMaterialSetTime(now);
        }
        if(updateReqVO.isSetDefaultOrderCreateTime()){
            updateDo.setOrderCreateTime(now);
        }
        if(updateReqVO.isSetDefaultBigOrderCompleteTime()){
            updateDo.setBigOrderCompleteTime(now);
        }
    }

    private void processProjectEvaluationAttachments(ProjectEvaluationUpdateDetailReqVO updateReqVO){
        final Long projectId = updateReqVO.getId();
        updateProjectEvaluationAttachments(updateReqVO.getInitiationAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.INITIATION);
        updateProjectEvaluationAttachments(updateReqVO.getDesignAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.DESIGN_RD);
        updateProjectEvaluationAttachments(updateReqVO.getSampleAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.SAMPLE);
        updateProjectEvaluationAttachments(updateReqVO.getSaleAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.SALE);
        updateProjectEvaluationAttachments(updateReqVO.getOptDesignAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.RD_OPT);
        updateProjectEvaluationAttachments(updateReqVO.getMechDesignAttachments(), projectId, ProjectEvaluationConstants.AttachmentType.RD_MECH);
    }

    private void updateProjectEvaluationAttachments(List<ProjectEvaluationAttachmentRespVO> attachments,Long projectId, int type) {
        if(CollectionUtil.isEmpty(attachments)){
            return;
        }
        List<ProjectEvaluationAttachmentRespVO> tempAttachments = attachments
                .stream()
                .filter(item -> item.getId() == null)
                .collect(Collectors.toList());
        if(CollectionUtil.isEmpty(tempAttachments)){
            return;
        }
        tempAttachments.forEach(item -> {
            ProjectEvaluationAttachmentDO attachmentDO = BeanUtils.toBean(item, ProjectEvaluationAttachmentDO.class);
            attachmentDO.setProjectId(projectId);
            attachmentDO.setType(type);
            projectEvaluationAttachmentMapper.insert(attachmentDO);
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProjectEvaluation(Long id) {
        // 校验存在
        validateProjectEvaluationExists(id);
        // 删除
        projectEvaluationMapper.deleteById(id);
    }

    private void validateProjectEvaluationExists(Long id) {
        if (projectEvaluationMapper.selectById(id) == null) {
            throw exception(PROJECT_EVALUATION_NOT_EXISTS);
        }
    }

    @Override
    public ProjectEvaluationDO getProjectEvaluation(Long id) {
        return projectEvaluationMapper.selectById(id);
    }

    @Override
    public ProjectEvaluationRespVO getProjectEvaluationDetailById(Long id){
        ProjectEvaluationDO projectEvaluationDO = getProjectEvaluation(id);
        if(null == projectEvaluationDO){
            return null;
        }
        ProjectEvaluationRespVO respVO = BeanUtils.toBean(projectEvaluationDO, ProjectEvaluationRespVO.class);
        setProjectEvaluationAttachments(respVO);
        return respVO;
    }

    private void setProjectEvaluationAttachments(ProjectEvaluationRespVO respVO){
        List<ProjectEvaluationAttachmentDO> attachments = projectEvaluationAttachmentMapper.selectList(ProjectEvaluationAttachmentDO::getProjectId,respVO.getId());
        if(CollectionUtils.isEmpty(attachments)){
            return;
        }
        List<ProjectEvaluationAttachmentRespVO> attachmentRespVOS = BeanUtils.toBean(attachments, ProjectEvaluationAttachmentRespVO.class);
        respVO.setBasicAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.CRM_BASIC))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setInitiationAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.INITIATION))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setDesignAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.DESIGN_RD))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setSampleAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.SAMPLE))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setSaleAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.SALE))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setOptDesignAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.RD_OPT))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
        respVO.setMechDesignAttachments(attachmentRespVOS.stream()
                .filter(item -> item.getType().equals(ProjectEvaluationConstants.AttachmentType.RD_MECH))
                .sorted(Comparator.comparingLong(ProjectEvaluationAttachmentRespVO::getId))
                .collect(Collectors.toList()));
    }

    @Override
    public PageResult<ProjectEvaluationDO> getProjectEvaluationPage(ProjectEvaluationPageReqVO pageReqVO) {
        return projectEvaluationMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<ProjectEvaluationResultRespVO> getProjectEvaluationResultPage(ProjectEvaluationPageReqVO pageReqVO){
        PageResult<ProjectEvaluationDO> pageDoResult = projectEvaluationMapper.selectPage(pageReqVO);
        PageResult<ProjectEvaluationResultRespVO> pageResult = BeanUtils.toBean(pageDoResult, ProjectEvaluationResultRespVO.class);
        calcProjectEvaluationResultInfo(pageResult);
        return pageResult;
    }

    private void calcProjectEvaluationResultInfo(PageResult<ProjectEvaluationResultRespVO> pageResult){
        if(pageResult == null || CollectionUtil.isEmpty(pageResult.getList())){
            return;
        }
        List<ProjectTargetTimeConfigDO> configDOS = projectTargetTimeConfigMapper.selectList();
        Map<String, ProjectTargetTimeConfigDO> configMap = Optional.ofNullable(configDOS)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProjectTargetTimeConfigDO::getStageName, Function.identity(),(o1,o2) -> o2));
        pageResult.getList().forEach(item -> calcProjectEvaluationItemInfo(item, configMap));
    }

    private void calcProjectEvaluationItemInfo(ProjectEvaluationResultRespVO item, Map<String, ProjectTargetTimeConfigDO> configMap){
        final ProjectTargetTimeConfigDO dp1aDp0bCfg = configMap.get(ProjectEvaluationConstants.Stage.DP1A_DP0B);
        final ProjectTargetTimeConfigDO dp1bDp1aCfg = configMap.get(ProjectEvaluationConstants.Stage.DP1B_DP1A);
        final ProjectTargetTimeConfigDO dp2aDp1bCfg = configMap.get(ProjectEvaluationConstants.Stage.DP2A_DP1B);
        final LocalDateTime initiationTime = item.getInitiationTime();
//        final LocalDateTime designCompleteTime = item.getDesignCompleteTime();
        final LocalDateTime mrcTime = item.getMechReportCompleteTime() == null ? null : item.getMechReportCompleteTime().atStartOfDay();
        final LocalDateTime designCompleteTime = getMaxLocalDateTime(item.getOptDesignCompleteTime(),item.getSpecDocCompleteTime(),
                item.getMechDesignCompleteTime(), mrcTime, item.getSoftwareCompleteTime(), item.getElectronicCompleteTime());
        final LocalDateTime sampleCompleteTime = getMaxLocalDateTime(item.getSampleProduceCompleteTime(), item.getMaterialSetTime(), item.getOrderCreateTime());
        final LocalDateTime sellCompleteTime = item.getSellCompleteTime();
        ProjectEvaluationResultRespVO.CalcResult calcResult = null;
        calcResult = doCalcStageCompleteRate(initiationTime, designCompleteTime, dp1aDp0bCfg == null ? null: dp1aDp0bCfg.getDays(), false);
        item.setDp1aDp0bRate(calcResult.getResult());
        item.setDp1aDp0bRateFmt(calcResult.getResultFmt());
        item.setDp1aDp0bWorkDays(calcResult.getWorkDays());
        calcResult = doCalcStageCompleteRate(designCompleteTime, sampleCompleteTime, dp1bDp1aCfg == null ? null : dp1bDp1aCfg.getDays(), false);
        item.setDp1bDp1aRate(calcResult.getResult());
        item.setDp1bDp1aRateFmt(calcResult.getResultFmt());
        item.setDp1bDp1aWorkDays(calcResult.getWorkDays());
        calcResult = doCalcStageCompleteRate(sampleCompleteTime, sellCompleteTime, dp2aDp1bCfg == null ? null : dp2aDp1bCfg.getDays(), false);
        item.setDp2aDp1bRate(calcResult.getResult());
        item.setDp2aDp1bRateFmt(calcResult.getResultFmt());
        item.setDp2aDp1bWorkDays(calcResult.getWorkDays());

//        BigDecimal totalWorkDays = sumBigDecimal(item.getDp1aDp0bWorkDays(), item.getDp1bDp1aWorkDays(), item.getDp2aDp1bWorkDays());
//        BigDecimal totalStdDays = sumBigDecimal(getDaysFromConfig(dp1aDp0bCfg), getDaysFromConfig(dp1bDp1aCfg), getDaysFromConfig(dp2aDp1bCfg));
//        if(totalStdDays == null || totalStdDays.equals(BigDecimal.ZERO)){
//            return;
//        }
//        BigDecimal avg = totalWorkDays.divide(totalStdDays, 4, RoundingMode.HALF_UP);
//        String avgFmt = formateCalcValueToPercent(avg);
//        item.setTargetRate(avg);
//        item.setTargetRateFmt(avgFmt);

        BigDecimal totalRate = sumBigDecimal(item.getDp1aDp0bRate(), item.getDp1bDp1aRate(), item.getDp2aDp1bRate());
        BigDecimal avg = totalRate.divide(new BigDecimal("3"), 4, RoundingMode.HALF_UP);
        String avgFmt = formateCalcValueToPercent(avg);
        item.setTargetRate(avg);
        item.setTargetRateFmt(avgFmt);
    }

    private LocalDateTime getMaxLocalDateTime(LocalDateTime... times){
        if(times == null || times.length == 0) return null;
        return Arrays.stream(times).filter(item -> item != null).max(LocalDateTime::compareTo).orElse(null);
    }

    private BigDecimal sumBigDecimal(BigDecimal... values){
        if(values == null || values.length == 0) return BigDecimal.ZERO;
        return Arrays.stream(values).filter(item -> item != null).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal getDaysFromConfig(ProjectTargetTimeConfigDO cfg){
        return cfg == null ? BigDecimal.ZERO : cfg.getDays();
    }

    private ProjectEvaluationResultRespVO.CalcResult doCalcStageCompleteRate(LocalDateTime startTime, LocalDateTime endTime
            , BigDecimal days, boolean ignoreLate){
        ProjectEvaluationResultRespVO.CalcResult result = ProjectEvaluationResultRespVO.CalcResult.builder().build();
        if(startTime == null || (startTime == null && endTime == null)){
            return result;
        }
        if(days == null){
            result.setResultFmt("无配置");
            return result;
        }
        final BigDecimal standardDays = days;
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        LocalDateTime eTime = endTime == null ? now : endTime;
        if(startTime.isAfter(eTime)){
            result.setResultFmt("日期无效：开始日期大于结束日期");
            return result;
        }
        long calcWorkDays;
        if(startTime.toLocalDate().isEqual(eTime.toLocalDate())){
            calcWorkDays = 1;
        }else{
            calcWorkDays = calculateWorkDaysExcludeWeekends(startTime.plusDays(1), eTime);
        }
        final BigDecimal workDays = BigDecimal.valueOf(calcWorkDays);
        if(endTime == null && !ignoreLate){
            if(workDays.compareTo(standardDays) == 1) {
                BigDecimal subsDays = workDays.subtract(standardDays);
                boolean hasDecimal = subsDays.stripTrailingZeros().scale() > 0;
                result.setResultFmt("已延期" + (subsDays.setScale(hasDecimal ? 2 : 0)) + "天");
            }
            return result;
        }
        BigDecimal val = workDays.divide(standardDays, 4, RoundingMode.HALF_UP);
        String valFmt = formateCalcValueToPercent(val);
        result.setResult(val);
        result.setResultFmt(valFmt);
        result.setWorkDays(workDays);
        return result;
    }

    private String formateCalcValueToPercent(BigDecimal val){
        if(val == null){
            return "";
        }
        BigDecimal multiplyVal = val.multiply(new BigDecimal("100"));
        boolean hasDecimal = multiplyVal.stripTrailingZeros().scale() > 0;
        return multiplyVal.setScale(hasDecimal ? 2 : 0, RoundingMode.HALF_UP) + "%";
    }

    /**
     * 计算工作日天数（排除周六日）
     * @param start
     * @param end
     * @return
     */
    private long calculateWorkDaysExcludeWeekends(LocalDateTime start, LocalDateTime end) {
        LocalDate startDate = start.toLocalDate();
        LocalDate endDate = end.toLocalDate();
        if (startDate.isAfter(endDate)) {
            return 0;
        }
        long workDays = 0;
        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                workDays ++;
            }
            currentDate = currentDate.plusDays(1);
        }
        return Math.max(workDays, 1);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncProjects(List<SaleOpportunityDTO> dtoList){
        if(CollectionUtils.isEmpty(dtoList)){
            throw new RuntimeException("项目数据为空");
        }
        dtoList.forEach(dto -> {
            ProjectEvaluationDO convertDo = BeanUtils.toBean(dto, ProjectEvaluationDO.class);
            convertDo.setProjectLevel(dto.getProjectLevel());
            convertDo.setSpecModel(dto.getCustomSpecModel());
            convertDo.setShellName(dto.getShellName());
            List<SaleOpportunityAttachmentDTO> attachmentDtoList = dto.getAttachments();
            List<SaleOpportunityAttachmentDTO> rdAttachmentDtoList = dto.getRdFeedbackAttachments();
            ProjectEvaluationDO soDo = projectEvaluationMapper.selectFirstOne(ProjectEvaluationDO::getCode,convertDo.getCode());
            List<ProjectEvaluationAttachmentDO> attachmentList = CollectionUtils.isEmpty(attachmentDtoList)
                    ? null : BeanUtils.toBean(attachmentDtoList, ProjectEvaluationAttachmentDO.class);
            List<ProjectEvaluationAttachmentDO> rdAttachmentList = CollectionUtils.isEmpty(rdAttachmentDtoList)
                    ? null : BeanUtils.toBean(rdAttachmentDtoList, ProjectEvaluationAttachmentDO.class);
            if(null == soDo){
                projectEvaluationMapper.insert(convertDo);
            }else{
                projectEvaluationMapper.update(convertDo, new LambdaQueryWrapperX<ProjectEvaluationDO>()
                        .eq(ProjectEvaluationDO::getCode,convertDo.getCode()));
                convertDo.setId(soDo.getId());
            }
            if(CollectionUtils.isNotEmpty(attachmentList)){
                attachmentList.forEach(attachment -> {
                    attachment.setProjectId(convertDo.getId());
                    attachment.setType(ProjectEvaluationConstants.AttachmentType.CRM_BASIC);
                });
            }
            if(CollectionUtils.isNotEmpty(rdAttachmentList)){
                rdAttachmentList.forEach(attachment -> {
                    attachment.setProjectId(convertDo.getId());
                    attachment.setType(ProjectEvaluationConstants.AttachmentType.CRM_RD_FEEDBACK);
                });
            }
            projectEvaluationAttachmentMapper.deleteByProjectIdAndTypes(convertDo.getId(),
                    Lists.newArrayList(ProjectEvaluationConstants.AttachmentType.CRM_BASIC,
                            ProjectEvaluationConstants.AttachmentType.CRM_RD_FEEDBACK));
            if(CollectionUtils.isNotEmpty(attachmentList)){
                projectEvaluationAttachmentMapper.insertBatch(attachmentList);
            }
            if(CollectionUtils.isNotEmpty(rdAttachmentList)){
                projectEvaluationAttachmentMapper.insertBatch(rdAttachmentList);
            }
        });
    }

    @Override
    public void updatePlmCodeByCode(String code, String plmCode){
        if(StringUtils.isBlank(code) || StringUtils.isBlank(plmCode)){
            return;
        }
        projectEvaluationMapper.update(ProjectEvaluationDO.builder().plmCode(plmCode).build(),
                new LambdaQueryWrapperX<ProjectEvaluationDO>().eq(ProjectEvaluationDO::getCode,code));
    }

    @Override
    public void updateSpecModelAndShellNameByCode(String code, String specModel, String shellName, String projectLevel){
        if(StringUtils.isBlank(code)){
            return;
        }
        projectEvaluationMapper.update(ProjectEvaluationDO.builder().specModel(specModel).shellName(shellName).projectLevel(projectLevel).build(),
                new LambdaQueryWrapperX<ProjectEvaluationDO>().eq(ProjectEvaluationDO::getCode, code));
    }

    @Override
    public Map<String,Object> getInitData(){
        Map<String,Object> result = new HashMap<>();
        List<ProjectRdTimeConfigRespVO> rdTimeCfgList = projectRdTimeConfigService.getProjectRdTimeConfigList();
        result.put("rdTimeCfgList",rdTimeCfgList);
        return result;
    }

    @Override
    public List<ProjectEvaluationRdTptRespVO> queryStageData(String stageName){
        if(StringUtils.isBlank(stageName)){
            return null;
        }
//        List<ProjectEvaluationDO> doList = projectEvaluationMapper.selectListForRdTptView(stageName);
        List<ProjectEvaluationDO> doList = projectEvaluationMapper.selectListForRdTptViewV2(stageName);
//        List<ProjectEvaluationDO> doList = projectEvaluationMapper.selectListForRdTptViewV3(stageName);
        List<ProjectEvaluationRdTptVO> voList = buildRdTptData(stageName, doList);
        return BeanUtils.toBean(voList, ProjectEvaluationRdTptRespVO.class);
    }

    private List<ProjectEvaluationRdTptVO> buildRdTptData(String stageName, List<ProjectEvaluationDO> doList){
        if(CollectionUtils.isEmpty(doList)){
            return null;
        }
        List<ProjectEvaluationRdTptVO> voList = BeanUtils.toBean(doList, ProjectEvaluationRdTptVO.class);
        List<ProjectRdTimeConfigRespVO> rdTimeCfgList = projectRdTimeConfigService.getProjectRdTimeConfigList();
        Map<String, ProjectRdTimeConfigRespVO> cfgMap = Optional.ofNullable(rdTimeCfgList).orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProjectRdTimeConfigRespVO::getStageName, Function.identity(), (o1, o2) -> o2));
        voList.forEach(vo -> calcProjectEvaluationTptInfo(stageName, vo, cfgMap));
        return voList.stream().filter(vo -> vo.getSpendDays() != null).collect(Collectors.toList());
    }

    private void calcProjectEvaluationTptInfo(String stageName, ProjectEvaluationRdTptVO vo, Map<String, ProjectRdTimeConfigRespVO> cfgMap) {
        ProjectRdTimeConfigRespVO config = cfgMap.get(stageName);
//        LocalDateTime[] startAndEndTime = getStageStartAndEndTime(stageName, vo);
        LocalDateTime[] startAndEndTime = getStageStartAndEndTimeV2(stageName, vo);
        if(config == null || (startAndEndTime[0] == null && startAndEndTime[1] == null)){
            return;
        }
        ProjectEvaluationResultRespVO.CalcResult calcResult = doCalcStageCompleteRate(startAndEndTime[0], startAndEndTime[1]
                , config.getDays(), true);
        vo.setSpendDays(calcResult.getWorkDays());
        vo.setSpendDaysDesc(calcResult.getResultFmt());
        vo.setSpendDaysLateRate(calcResult.getResult());
        if(calcResult.getResult() != null){
            double lateRate = calcResult.getResult().doubleValue();
            if(lateRate <= 1){
                vo.setTptType(ProjectEvaluationConstants.RdTptType.NORMAL);
            }else if(lateRate > 1 && lateRate <= 2){
                vo.setTptType(ProjectEvaluationConstants.RdTptType.DELAY);
            }else if(lateRate > 2){
                vo.setTptType(ProjectEvaluationConstants.RdTptType.DELAY_LONG);
            }
        }
        String respName = getStageResponsibleUserName(stageName, vo, config);
        vo.setResponsibleUserName(respName);
        vo.setStandardSpendDays(config.getDays());
    }

    private String getStageResponsibleUserName(String stageName, ProjectEvaluationRdTptVO vo, ProjectRdTimeConfigRespVO config){
        String responsibleUserName = null;
        if(ProjectEvaluationConstants.RdTptStage.T1_T2.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getBusinessLeaderName();
        }else if(ProjectEvaluationConstants.RdTptStage.T2_T3.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getDesignerName();
        }else if(ProjectEvaluationConstants.RdTptStage.T3_T4.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getMechDesignerName();
        }else if(ProjectEvaluationConstants.RdTptStage.T4_T5.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getMaterialSetPersonName();
        }else if(ProjectEvaluationConstants.RdTptStage.T5_T6.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getSampleProducerName();
        }else if(ProjectEvaluationConstants.RdTptStage.T6_T7.equalsIgnoreCase(stageName)){
            responsibleUserName = vo.getSellerName();
        }
        return StringUtils.isBlank(responsibleUserName) ? config.getResponsibleUserName() : responsibleUserName;
    }

    private LocalDateTime[] getStageStartAndEndTime(String stageName, ProjectEvaluationRdTptVO vo) {
        LocalDateTime startTime = null, endTime = null;
        if(ProjectEvaluationConstants.RdTptStage.T1_T2.equalsIgnoreCase(stageName)){
            String startTimeStr = StringUtils.isBlank(vo.getInitiationSubmitAt()) ? vo.getCreatedAt() : vo.getInitiationSubmitAt();
            startTime = StringUtils.isBlank(startTimeStr) ? vo.getCreateTime() : LocalDateTime.parse(startTimeStr, DATE_TIME_FORMATTER);
            endTime = StringUtils.isBlank(vo.getInitiationApproveAt()) ? vo.getCreateTime() : LocalDateTime.parse(vo.getInitiationApproveAt(), DATE_TIME_FORMATTER);
        }else if(ProjectEvaluationConstants.RdTptStage.T2_T3.equalsIgnoreCase(stageName)){
//            startTime = StringUtils.isBlank(vo.getInitiationApproveAt()) ? vo.getCreateTime() : LocalDateTime.parse(vo.getInitiationApproveAt(), DATE_TIME_FORMATTER);
            startTime = StringUtils.isBlank(vo.getInitiationApproveAt()) ? vo.getInitiationTime() : LocalDateTime.parse(vo.getInitiationApproveAt(), DATE_TIME_FORMATTER);
            endTime = vo.getOptDesignCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T3_T4.equalsIgnoreCase(stageName)){
            startTime = vo.getOptDesignCompleteTime();
            endTime = vo.getMechDesignCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T4_T5.equalsIgnoreCase(stageName)){
            startTime = vo.getMechDesignCompleteTime();
            endTime = vo.getMaterialSetTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T5_T6.equalsIgnoreCase(stageName)){
            startTime = vo.getMaterialSetTime();
            endTime = vo.getSampleProduceCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T6_T7.equalsIgnoreCase(stageName)){
            startTime = vo.getSampleProduceCompleteTime();
            endTime = vo.getSellCompleteTime();
        }
        return new LocalDateTime[]{startTime, endTime};
    }

    private LocalDateTime[] getStageStartAndEndTimeV2(String stageName, ProjectEvaluationRdTptVO vo) {
        LocalDateTime startTime = null, endTime = null;
        if(ProjectEvaluationConstants.RdTptStage.T1_T2.equalsIgnoreCase(stageName)){
            String startTimeStr = StringUtils.isBlank(vo.getInitiationApproveAt()) ? vo.getCreatedAt() : vo.getInitiationApproveAt();
            startTime = StringUtils.isBlank(startTimeStr) ? vo.getCreateTime() : LocalDateTime.parse(startTimeStr, DATE_TIME_FORMATTER);
            endTime = vo.getOptDesignCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T2_T3.equalsIgnoreCase(stageName)){
            startTime = vo.getOptDesignCompleteTime();
            endTime = vo.getMechDesignCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T3_T4.equalsIgnoreCase(stageName)){
            startTime = vo.getMechDesignCompleteTime();
            endTime = vo.getMaterialSetTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T4_T5.equalsIgnoreCase(stageName)){
            startTime = vo.getMaterialSetTime();
            endTime = vo.getSampleProduceCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T5_T6.equalsIgnoreCase(stageName)){
            startTime = vo.getSampleProduceCompleteTime();
            endTime = vo.getSellCompleteTime();
        }else if(ProjectEvaluationConstants.RdTptStage.T6_T7.equalsIgnoreCase(stageName)){
            startTime = vo.getSellCompleteTime();
            endTime = vo.getBigOrderCompleteTime();
        }
        return new LocalDateTime[]{startTime, endTime};
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void resetStageInfo(Long id, List<String> fieldNames){
        if(id == null || CollectionUtils.isEmpty(fieldNames)){
            return;
        }
        List<String> columns = fieldNames.stream().map(fieldName -> NamingUtils.camelToUnderscore(fieldName)).toList();
        projectEvaluationMapper.resetColumnsInfo(id, columns);
        recalcAndUpdateProjectStageInfo(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void upgradeProjectStageInfo(){
        List<Long> ids = projectEvaluationMapper.selectUpgradeProjectIds();
        if(CollectionUtil.isEmpty(ids)){
            return;
        }
        ids.forEach(id -> {
            doUpgradeStateInfo(id);
        });
    }

    private void doUpgradeStateInfo(Long id){
        try{
            recalcAndUpdateProjectStageInfo(id);
        }catch (Exception e){
            log.error("【升级项目阶段信息】异常，id={}", id, e);
        }
    }

    private void recalcAndUpdateProjectStageInfo(Long id){
        if(id == null){
            return;
        }
        ProjectEvaluationDO ped = projectEvaluationMapper.selectById(id);
        Integer stage = null;
        if(ped.getBigOrderCompleteTime() != null){
            stage = 70; // 结束
        }else if(ped.getSellCompleteTime() != null && ped.getBigOrderCompleteTime() ==  null){
            stage = 60; // 大批量
        }else if(ped.getSampleProduceCompleteTime() != null && ped.getSellCompleteTime() == null){
            stage = 50; // 小批量转产
        }else if(ped.getMaterialSetTime() != null && ped.getOrderCreateTime() != null && ped.getSampleProduceCompleteTime() == null){
            stage = 40; // α样品制作
        }else if(ped.getMechDesignCompleteTime() != null && (ped.getMaterialSetTime() == null || ped.getOrderCreateTime() == null)){
            stage = 30; // α物料供给
        }else if(ped.getInitiationTime() != null && ped.getOptDesignCompleteTime() != null && ped.getSpecDocCompleteTime() != null
                && ped.getMechDesignCompleteTime() == null){
            stage = 20; // 研发设计ME
        }else if(ped.getInitiationTime() == null || ped.getOptDesignCompleteTime() == null || ped.getSpecDocCompleteTime() == null){
            stage = 10; // 解决方案
        }
        if(stage == null){
            return;
        }
        projectEvaluationMapper.updateById(ProjectEvaluationDO.builder().id(id).stage(stage).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectEvaluationDO terminateProject(Long id, String terminationReason){
        validateProjectEvaluationExists(id);
        Objects.requireNonNull(terminationReason,"终止原因不能为空");
        LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        projectEvaluationMapper.updateById(ProjectEvaluationDO.builder()
                .id(id)
                .terminationStatus(SaleOpportunityConstants.TerminationStatus.TERMINATED)
                .terminationReason(terminationReason)
                .terminationTime(now)
                .terminateUserId(user == null ? null : user.getId() + "")
                .terminateUserName(user == null ? null : user.getInfo().get("nickname"))
                .build());
        ProjectEvaluationDO returnDo = projectEvaluationMapper.selectById(id);
        saleOpportunityMapper.update(SaleOpportunityDO.builder()
                        .terminationStatus(SaleOpportunityConstants.TerminationStatus.TERMINATED)
                        .terminationReason(terminationReason)
                        .terminationTime(now)
                        .terminateUserId(user == null ? null : user.getId() + "")
                        .terminateUserName(user == null ? null : user.getInfo().get("nickname"))
                        .build(),
                new LambdaQueryWrapperX<SaleOpportunityDO>().eq(SaleOpportunityDO::getCode, returnDo.getCode()));
        return returnDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectEvaluationDO terminateProjectByCode(String code, String terminationReason){
        if(StringUtils.isBlank(code)){
            return null;
        }
        ProjectEvaluationDO soDo = projectEvaluationMapper.selectFirstOne(new LambdaQueryWrapperX<ProjectEvaluationDO>()
                .eq(ProjectEvaluationDO::getCode, code));
        if(soDo == null){
            return null;
        }
        return terminateProject(soDo.getId(), terminationReason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectEvaluationDO cancelTerminateProject(Long id){
        validateProjectEvaluationExists(id);
        projectEvaluationMapper.updateById(ProjectEvaluationDO.builder()
                .id(id)
                .terminationStatus(SaleOpportunityConstants.TerminationStatus.UN_TERMINATED)
                .build());
        ProjectEvaluationDO returnDo = projectEvaluationMapper.selectById(id);
        saleOpportunityMapper.update(SaleOpportunityDO.builder()
                        .terminationStatus(SaleOpportunityConstants.TerminationStatus.UN_TERMINATED)
                        .build(),
                new LambdaQueryWrapperX<SaleOpportunityDO>().eq(SaleOpportunityDO::getCode, returnDo.getCode()));
        return returnDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectEvaluationDO cancelTerminateProjectByCode(String code){
        if(StringUtils.isBlank(code)){
            return null;
        }
        ProjectEvaluationDO soDo = projectEvaluationMapper.selectFirstOne(new LambdaQueryWrapperX<ProjectEvaluationDO>()
                .eq(ProjectEvaluationDO::getCode, code));
        if(soDo == null){
            return null;
        }
        return cancelTerminateProject(soDo.getId());
    }

}