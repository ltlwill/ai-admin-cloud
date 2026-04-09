package cn.iocoder.yudao.module.erp.service.saleopportunity;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.iocoder.yudao.framework.common.pojo.SortingField;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.common.util.object.NamingUtils;
import cn.iocoder.yudao.framework.common.util.object.PageUtils;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.config.DataSyncProperties;
import cn.iocoder.yudao.module.erp.config.QyWeiXinNoticeProperties;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.dto.SaleOpportunityDTO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.dto.SaleOpportunityAttachmentDTO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.SaleOpportunityAttachmentRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.SaleOpportunityAttachmentSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.SaleOpportunityNpiInfoRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.SaleOpportunityRdStageRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo.SaleOpportunityNpiInfoDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import cn.iocoder.yudao.module.erp.dal.mysql.projectevaluation.ProjectEvaluationMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityattachment.SaleOpportunityAttachmentMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitynpiinfo.SaleOpportunityNpiInfoMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityrdstage.SaleOpportunityRdStageMapper;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import cn.iocoder.yudao.module.erp.enums.SaleOpportunityConstants;
import cn.iocoder.yudao.module.erp.service.projectevaluation.ProjectEvaluationService;
import cn.iocoder.yudao.module.erp.utils.QyWeiXinNoticeUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.lock.annotation.Lock4j;
import com.google.common.collect.Lists;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity.SaleOpportunityMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 销售机会 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class SaleOpportunityServiceImpl implements SaleOpportunityService {

    private static final String DEFAULT_DICT_LABEL = "defaultDictLabel";

    @Resource
    private QyWeiXinNoticeProperties qyWeiXinNoticeProperties;

    @Resource
    private DataSyncProperties dataSyncProperties;

    @Resource
    private SaleOpportunityMapper saleOpportunityMapper;

    @Resource
    private ProjectEvaluationMapper projectEvaluationMapper;

    @Resource
    private SaleOpportunityAttachmentMapper saleOpportunityAttachmentMapper;

    @Resource
    private SaleOpportunityRdStageMapper saleOpportunityRdStageMapper;

    @Resource
    private SaleOpportunityNpiInfoMapper saleOpportunityNpiInfoMapper;

    @Resource
    private ProjectEvaluationService projectEvaluationService;

    @Resource
    private SaleOpportunityAsyncService saleOpportunityAsyncService;

    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOpportunity(SaleOpportunitySaveReqVO createReqVO) {
        // 插入
        SaleOpportunityDO saleOpportunity = BeanUtils.toBean(createReqVO, SaleOpportunityDO.class);
        saleOpportunity.setPlmSyncStatus(SaleOpportunityConstants.SyncStatus.UN_SYNC);
        saleOpportunityMapper.insert(saleOpportunity);
        // 返回
        final Long id = saleOpportunity.getId();
        updateSaleOpportunityAttachments(id,createReqVO);
        autoPublishSaleOpportunity(id);
        SaleOpportunityDTO dto = BeanUtils.toBean(createReqVO, SaleOpportunityDTO.class);
        projectEvaluationService.syncProjects(List.of(dto));
        sendNotice(saleOpportunityMapper.selectById(id));
        saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(id, SaleOpportunityConstants.SyncType.CREATE);
        return id;
    }

    private void updateSaleOpportunityAttachments(Long opportunityId,SaleOpportunitySaveReqVO reqVO){
        processSaleOpportunityAttachmentsInfo(opportunityId,reqVO.getAttachments());
        processSaleOpportunityAttachmentsInfo(opportunityId,reqVO.getRdFeedbackAttachments());
    }

    private void processSaleOpportunityAttachmentsInfo(Long opportunityId,List<SaleOpportunityAttachmentSaveReqVO> attachments){
        if(CollectionUtils.isEmpty(attachments)){
            return;
        }
        List<SaleOpportunityAttachmentSaveReqVO> tempAttachments = attachments
                .stream()
                .filter(soa -> soa.getOpportunityId() == null
                        && soa.getId() != null
                        && StringUtils.isNotBlank(soa.getTempOpportunityId()))
                .collect(Collectors.toList());
        if(CollectionUtils.isNotEmpty(tempAttachments)){
            List<SaleOpportunityAttachmentDO> soaDaoList = BeanUtils.toBean(tempAttachments, SaleOpportunityAttachmentDO.class);
            soaDaoList.forEach(soaDo -> {
                soaDo.setOpportunityId(opportunityId);
                saleOpportunityAttachmentMapper.updateById(soaDo);
            });
        }
    }

    @Override
//    @Transactional(rollbackFor = Exception.class)
    public void sync(@Valid List<SaleOpportunityDTO> dtoList){
        List<SaleOpportunityDO> list = createOrUpdateSaleOpportunity(dtoList);
        projectEvaluationService.syncProjects(dtoList);
        sendNotice(list.stream().filter(so -> so.getPlmSyncType() == SaleOpportunityConstants.SyncType.CREATE).collect(Collectors.toList()));
        batchSyncToPlm(list);
    }

    private void batchSyncToPlm(List<SaleOpportunityDO> list){
        if(CollUtil.isEmpty(list)){
            return;
        }
        list.forEach(so -> saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(so.getId(), so.getPlmSyncType()));
    }

    private void sendNotice(List<SaleOpportunityDO> soDos){
        if(CollectionUtil.isEmpty(soDos)){
            return;
        }
        soDos.forEach(this::sendNotice);
    }

    private void sendNotice(SaleOpportunityDO soDo){
        if(soDo == null){
            return;
        }
        try {
            final String content = "新增项目通知\r\n项目名称：%s";
            QyWeiXinNoticeUtils.asyncSendTextMsg(qyWeiXinNoticeProperties.getRdProjectCreateUrl(),
                    String.format(content, soDo.getName()));
        }catch (Exception e){
            log.error("发送通知失败：{}", e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<SaleOpportunityDO> createOrUpdateSaleOpportunity(@Valid List<SaleOpportunityDTO> dtoList){
        if(CollectionUtils.isEmpty(dtoList)){
            throw new RuntimeException("数据为空");
        }
        final List<SaleOpportunityDO> resultList = new ArrayList<>();
        dtoList.forEach(dto -> {
            SaleOpportunityDO convertDo = BeanUtils.toBean(dto, SaleOpportunityDO.class);
            convertDo.setOrgProjectLevel(convertDo.getProjectLevel());
            convertDo.setProjectLevel(null);
            convertDo.setPlmSyncStatus(SaleOpportunityConstants.SyncStatus.UN_SYNC);
            List<SaleOpportunityAttachmentDTO> attachmentDtoList = dto.getAttachments();
            List<SaleOpportunityAttachmentDTO> rdAttachmentDtoList = dto.getRdFeedbackAttachments();
            SaleOpportunityDO soDo = saleOpportunityMapper.selectOne(SaleOpportunityDO::getCode,convertDo.getCode());
            List<SaleOpportunityAttachmentDO> attachmentList = CollectionUtils.isEmpty(attachmentDtoList)
                    ? null : BeanUtils.toBean(attachmentDtoList, SaleOpportunityAttachmentDO.class);
            List<SaleOpportunityAttachmentDO> rdAttachmentList = CollectionUtils.isEmpty(rdAttachmentDtoList)
                    ? null : BeanUtils.toBean(rdAttachmentDtoList, SaleOpportunityAttachmentDO.class);
            int syncType = SaleOpportunityConstants.SyncType.CREATE;
            if(null == soDo){
                saleOpportunityMapper.insert(convertDo);
            }else{
                saleOpportunityMapper.update(convertDo, new LambdaQueryWrapperX<SaleOpportunityDO>()
                        .eq(SaleOpportunityDO::getCode,convertDo.getCode()));
                convertDo.setId(soDo.getId());
                syncType = SaleOpportunityConstants.SyncType.UPDATE;
            }
            if(CollectionUtils.isNotEmpty(attachmentList)){
                attachmentList.forEach(attachment -> {
                    attachment.setOpportunityId(convertDo.getId());
                    attachment.setType(SaleOpportunityConstants.AttachmentType.BASIC);
                });
            }
            if(CollectionUtils.isNotEmpty(rdAttachmentList)){
                rdAttachmentList.forEach(attachment -> {
                    attachment.setOpportunityId(convertDo.getId());
                    attachment.setType(SaleOpportunityConstants.AttachmentType.RD_FEEDBACK);
                });
            }
            saleOpportunityAttachmentMapper.deleteByOpportunityIdAndTypes(convertDo.getId(),
                    Lists.newArrayList(SaleOpportunityConstants.AttachmentType.BASIC, SaleOpportunityConstants.AttachmentType.RD_FEEDBACK));
            if(CollectionUtils.isNotEmpty(attachmentList)){
                saleOpportunityAttachmentMapper.insertBatch(attachmentList);
            }
            if(CollectionUtils.isNotEmpty(rdAttachmentList)){
                saleOpportunityAttachmentMapper.insertBatch(rdAttachmentList);
            }
            convertDo.setPlmSyncType(syncType);
            resultList.add(convertDo);
        });
        return resultList;
    }

    @Override
    public Boolean syncSaleOpportunityToPlm(Long id, int syncType){
        if(id == null){
            return false;
        }
        try{
            JSONObject json = buildSyncSaleOpportunityToPlmData(id, syncType);
            return doRequestSyncToPlm(id, syncType, SaleOpportunityConstants.PlmSyncInterface.CREATE_OR_UPDATE, json.toJSONString());
        } catch (Exception e) {
            log.error(String.format("新增或修改同步项目到PLM失败，项目ID：%s", id), e.getMessage());
            buildAndSaveSyncPlmFailInfo(id, syncType, e);
        }
        return false;
    }

    @Override
    public void deleteSaleOpportunityToPlmByCodes(List<String> codes){
        if(CollUtil.isEmpty(codes)){
            return;
        }
        codes.forEach(code -> {
            SaleOpportunityDO soDo = saleOpportunityMapper.selectFirstOne(SaleOpportunityDO::getCode,code);
            if(null != soDo){
                deleteSaleOpportunityToPlm(soDo.getId());
            }
        });
    }

    @Override
    public Boolean deleteSaleOpportunityToPlm(Long id) {
        if(id == null){
            return false;
        }
        try{
            JSONObject json = buildDelSaleOpportunityToPlmData(id);
            return doRequestSyncToPlm(id, SaleOpportunityConstants.SyncType.DELETE, SaleOpportunityConstants.PlmSyncInterface.DELETE, json.toJSONString());
        } catch (Exception e) {
            log.error(String.format("删除项目同步到PLM失败，项目ID：%s", id), e.getMessage());
            buildAndSaveSyncPlmFailInfo(id, SaleOpportunityConstants.SyncType.DELETE, e);
        }
        return false;
    }

    @Override
    @Lock4j(keys = {"'erp:sale-opportunity:sync-to-plm:' + #id"}, expire = 1000 * 60 * 3, acquireTimeout = 1000 * 60 * 3)
    public Boolean syncToPlm(Long id){
        if(id == null) {
            return false;
        }
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(soDo == null){
            return false;
        }
        int syncType = StringUtils.isBlank(soDo.getPlmCode()) ? SaleOpportunityConstants.SyncType.CREATE : soDo.getPlmSyncType();
        return syncSaleOpportunityToPlm(id, syncType);
    }

    @Override
    public void compensationSyncToPlmFailProjects(){
        List<Long> ids = saleOpportunityMapper.selectWaitingSyncPlmProjectIds();
        if(CollUtil.isEmpty(ids)){
            return;
        }
        ids.forEach(id -> {
            SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
            final int syncType = soDo.getPlmSyncType();
            if(soDo != null && (SaleOpportunityConstants.SyncType.CREATE == syncType
                    || SaleOpportunityConstants.SyncType.UPDATE == syncType)) {
                saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(soDo.getId(), syncType);
            }else if(soDo != null && SaleOpportunityConstants.SyncType.DELETE == syncType){
                deleteSaleOpportunityToPlm(soDo.getId());
                saleOpportunityAsyncService.deleteSaleOpportunityToPlmUseAsync(soDo.getId());
            }
        });
    }

    @Override
    public void syncNotProcessProjects(){
        List<Long> ids = saleOpportunityMapper.selectNotSyncPlmProjectIds();
        Optional.ofNullable(ids)
                .orElse(Collections.emptyList())
                .forEach(id -> saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(id, SaleOpportunityConstants.SyncType.CREATE));
    }

    private void buildAndSaveSyncPlmFailInfo(Long id, int syncType, Exception e){
        String msg = e.getMessage().length() > 100 ? e.getMessage().substring(0, 100) : e.getMessage();
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(id)
                .plmSyncMsg(msg)
                .plmSyncStatus(SaleOpportunityConstants.SyncStatus.FAIL)
                .plmSyncTime(ChinaTimeUtils.getCurrentChinaTime())
                .plmSyncType(syncType)
                .build());
    }

    private Boolean doRequestSyncToPlm(Long id, int syncType, String path, String json){
        final String url = buildPlmRequestUrl(path);
        final String key = dataSyncProperties.getPlmKey();
        Integer syncStatus = SaleOpportunityConstants.SyncStatus.SUCCESS;
        log.error(String.format("同步项目到PLM开始，项目ID：%s，同步类型：%s，JSON数据：%s", id, syncType, json));
        try (HttpResponse response = HttpRequest.post(url)
                .form("json", json)
                .form("key", key)
                .timeout(1000 * 60 * 3) // 3分钟超时
                .execute()) {
            String res = response.body();
            log.error(String.format("同步项目到PLM结束，项目ID：%s，同步类型：%s，返回数据：%s", id, syncType, res));
            if(response.getStatus() != 200){
                throw new RuntimeException(res);
            }
            JSONObject resJson = JSONObject.parseObject(res);
            String status = resJson.getString("status");
//            String plmCode = resJson.getString("FBillNo");
            String plmCode = resJson.getString("code");
            String msg = resJson.getString("msg");
            msg = msg.length() > 450 ? msg.substring(0, 450) : msg;
            if(!"1".equals(status) || StringUtils.isBlank(plmCode)){
                syncStatus = SaleOpportunityConstants.SyncStatus.FAIL;
            }
            SaleOpportunityDO sodo = SaleOpportunityDO.builder()
                    .id(id)
                    .plmCode(plmCode)
                    .plmSyncStatus(syncStatus)
                    .plmSyncMsg(msg)
                    .plmSyncTime(ChinaTimeUtils.getCurrentChinaTime())
                    .plmSyncType(syncType)
                    .build();
            saleOpportunityMapper.updateById(sodo);
            SaleOpportunityDO updateDo = saleOpportunityMapper.selectById(id);
            projectEvaluationService.updatePlmCodeByCode(updateDo.getCode(), plmCode);
        }
        return syncStatus == SaleOpportunityConstants.SyncStatus.SUCCESS;
    }

    private String buildPlmRequestUrl(String path){
        return dataSyncProperties.getPlmEndpoint() + path;
    }

    private SaleOpportunityDO validateAndGet(Long id, boolean validPlmCode){
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(soDo == null){
            throw exception(SALE_OPPORTUNITY_NOT_EXISTS);
        }
        if(validPlmCode && StringUtils.isBlank(soDo.getPlmCode())){
            throw new RuntimeException("PLM编码为空");
        }
        return soDo;
    }

    private JSONObject buildSyncSaleOpportunityToPlmData(Long id, int syncType){
        SaleOpportunityDO soDo = validateAndGet(id, syncType == SaleOpportunityConstants.SyncType.UPDATE);
//        SaleOpportunityDO soDo = validateAndGet(id, false); // TODO 测试用
        List<SaleOpportunityAttachmentDO> attachmentDOList = saleOpportunityAttachmentMapper.selectList(new LambdaQueryWrapperX<SaleOpportunityAttachmentDO>()
                .eq(SaleOpportunityAttachmentDO::getOpportunityId, id)
                .orderByAsc(SaleOpportunityAttachmentDO::getType));
        JSONObject json = new JSONObject();
        json.put("action", syncType + ""); // 业务动作(0新增，1修改)
//        json.put("action", "0"); // TODO 测试用
        json.put("fbillno", StringUtils.isBlank(soDo.getPlmCode()) ? "" : soDo.getPlmCode().trim()); // 返回单号
        json.put("FName", getWithDefault(soDo.getName())); // 名称
//        json.put("FProjectType", "市场器件项目立项-9XX"); // 类型 TODO 类型 默认先【市场器件项目立项-9XX】
        json.put("FProjectType", getProjectTypeFromDict(soDo.getProductType())); // 类型
        json.put("FLXBJ", getWithDefault(soDo.getPurposeOrReason())); // 立项背景
        json.put("FQZKH", getWithDefault("-")); // 潜在客户
        json.put("FYOLY", getWithDefault(soDo.getApplicationField())); // 应用领域
        json.put("FSCYGL", getLongWithDefault(soDo.getEstimatedAnnualDemand())); // 市场预估量
        json.put("FJPQK", getWithDefault(soDo.getCompetitorCurrentStatus())); // 竟品情况
        json.put("FSCJG", getWithDefault(soDo.getMoney())); // 市场价格
        json.put("FKHXQGDXL", getWithDefault(soDo.getCustomerReqPhoEffic())); // 客户需求光电效率
        json.put("FKHXQGGL", getWithDefault(soDo.getCustomerReqPower())); // 客户需求功率
        json.put("FKHXQBC", getWithDefault(soDo.getCustomerReqWaveLength())); // 客户需求波长
        json.put("FKHXQDL", getWithDefault(soDo.getCustomerReqCurrent())); // 客户需求电流
        json.put("FKHXQDY", getWithDefault(soDo.getCustomerReqVoltage())); // 客户需求电压
        json.put("FKHXQNA95", getWithDefault(soDo.getCustomerReqNa())); // 客户需求NA95%
        json.put("FXHXMYS", getWithDefault("")); // 项目优势
        json.put("FKHXQGXCD", getWithDefault(soDo.getCustomerReqFiberLength())); // 客户需求光纤长度
        json.put("FKHXQGXXJ", getWithDefault(soDo.getCustomerReqFiberDiameter())); // 客户需求光纤鈊经
        json.put("FKGXQFFSBD", getWithDefault(soDo.getCustomerEvalAntiRefBand())); // 客户需求防反射波段
        json.put("FKHXQBGK", getWithDefault(soDo.getCustomerReqHalfHeight())); // 客户需求半高宽
        json.put("FKHXQSB", getWithDefault(soDo.getCustomerReqWaveLocked())); // 客户需求锁波
        json.put("FQTXQ", getOtherCustomerReq(soDo)); // 其他需求
//        json.put("FSQR", getWithDefault(soDo.getOwnerName())); // 申请人
        json.put("FSQR", getApplicantName(soDo)); // 申请人
//        json.put("FSQR", "0002"); // TODO 申请人
        json.put("FSQBM", getWithDefault(soDo.getDepartName())); // 申请部门
//        json.put("FSQBM", "BM000002"); // TODO 申请部门
        json.put("FKHXQSCFS", getWithDefault(soDo.getCustomerReqOutputType())); // 客户需求输出方式
        json.put("FKHXQWGCC", getWithDefault(soDo.getCustomerReqDimensions())); // 客户需求外购尺寸
        json.put("FKHXQZL", getWithDefault(soDo.getCustomerReqWeight())); // 客户需求重量
        json.put("FKHXQGB", getWithDefault(soDo.getCustomerReqLightSpot())); // 客户需求光斑
        json.put("FXQSL", getLongWithDefault(soDo.getRequiredQty())); // 需求数量
        json.put("FQWSJ", getWithDefault(soDo.getExpectedTime(),"")); // 期望时间

        json.put("FKHXQGSZLBPP", getWithDefault("")); // 客户需求光束质量BPP
        json.put("FKHXQMCKD", getWithDefault(""));    // 客户需求脉冲宽度(ms)
        json.put("FKHXQGLTZFW", getWithDefault(""));  // 客户需求功率调整范围%
        json.put("FKHXQZDTZPL", getWithDefault(""));  // 客户需求最大调制频率(HZ)
        json.put("FKHXQKZFS", getWithDefault(""));    // 客户需求控制方式
        json.put("FKHXQLQFS", getWithDefault(""));    // 客户需求冷却方式

        json.put("FJSPGGGL", getWithDefault(soDo.getTechEvalPower())); // 技术评估光功率
        json.put("FJSPGBC", getWithDefault(soDo.getTechEvalWaveLength())); // 技术评估波长
        json.put("FSPGGXXJ", getWithDefault(soDo.getTechEvalFiberDiameter())); // 技术评估波长
        json.put("FJSPGGXCD", getWithDefault(soDo.getTechEvalFiberLength())); // 技术评估光纤长度
        json.put("FJSPGDL", getWithDefault(soDo.getTechEvalCurrent())); // 技术评估电流
        json.put("FJSPGDY", getWithDefault(soDo.getTechEvalVoltage())); // 技术评估电压
        json.put("FJSPGNA95", getWithDefault(soDo.getTechEvalReqNa())); // 技术评估NA 95%
        json.put("FJSPGGDXL", getWithDefault(soDo.getTechEvalPhoEffic())); // 技术评估光电效率
        json.put("FJSPGGB", getWithDefault(soDo.getTechEvalLightSpot())); // 技术评估光斑
        json.put("FJSPGFFSBD", getWithDefault(soDo.getTechEvalAntiRefBand())); // 技术评估防反射波段
        json.put("FJSPGBGK", getWithDefault(soDo.getTechEvalHalfHeight())); // 技术评估半高宽
        json.put("FJSPGSB", getWithDefault(soDo.getTechEvalWaveLocked())); // 技术评估锁波
        json.put("FJSPGSCFS", getWithDefault(soDo.getTechEvalOutputType())); // 技术评估输出方式
        json.put("FJSPGWGCC", getWithDefault(soDo.getTechEvalDimensions())); // 技术评估外观尺寸
        json.put("FJSPGZL", getWithDefault(soDo.getTechEvalWeight())); // 技术评估重量
//        json.put("FFLFGYQ", getWithDefault(soDo.getTechEvalWeight())); // 法律法规要求
        if(CollUtil.isNotEmpty(attachmentDOList)){
            JSONArray attachments = new JSONArray();
            JSONObject attachment = null;
            for(SaleOpportunityAttachmentDO attachmentDO : attachmentDOList){
                attachment = new JSONObject();
                attachment.put("FileName", attachmentDO.getFileName()); // 附件名称
                attachment.put("FileAddress", attachmentDO.getFileUrl()); // 附件地址
                attachments.add(attachment);
            }
            json.put("FPlmRelatedObject", attachments); // 附件
        }
        return json;
    }

    private String getOtherCustomerReq(SaleOpportunityDO soDo){
        if(soDo == null){
            return "-";
        }
        String comment = getWithDefault(soDo.getComment(),"");
        String cusComment = getWithDefault(soDo.getCustomerComment(),"");
        if(StringUtils.isBlank(comment) && StringUtils.isBlank(cusComment)){
            return "-";
        }
        return StringUtils.isBlank(comment) ? "" + (StringUtils.isBlank(cusComment) ? "-" : cusComment)
                : comment + (StringUtils.isBlank(cusComment) ? "" : ", " + cusComment);
    }

    private String getProjectTypeFromDict(String key){
        String defaultKey = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_SALE_OPPORTUNITY_PLM_PROJECT_TYPE_RELATION, DEFAULT_DICT_LABEL);
        String defaultVal = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_SALE_OPPORTUNITY_PLM_PROJECT_TYPE_RELATION, defaultKey);
        if(StringUtils.isBlank(key)){
            return defaultVal;
        }
        String dictVal = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_SALE_OPPORTUNITY_PLM_PROJECT_TYPE_RELATION, key);
        return StringUtils.isBlank(dictVal) ? defaultVal : dictVal;
    }

    private String getWithDefault(String val){
        return StringUtils.isBlank(val) ? "-" : val;
    }

    private String getApplicantName(SaleOpportunityDO soDo){
        String ownerName = soDo.getOwnerName();
        if(StringUtils.isNotBlank(ownerName)){
            return ownerName;
        }
        if(soDo.getSourceType() != null && soDo.getSourceType() == 1 && StringUtils.isNotBlank(soDo.getCreator())){
            return saleOpportunityMapper.getSystemUserNameById(soDo.getCreator());
        }
        return getWithDefault(ownerName,"");
    }

    private String getWithDefault(String val,String defaultVal){
        return StringUtils.isBlank(val) ? defaultVal : val;
    }

    private BigDecimal getWithDefault(BigDecimal val){
        return val == null ? BigDecimal.ZERO : val;
    }

    private Long getLongWithDefault(String val){
        return StringUtils.isBlank(val) ? 0L : (isNumber(val) ? Long.valueOf(val) : 0L);
    }

    private boolean isNumber(String val){
        try{
            return NumberUtil.isNumber(val);
        }catch (Exception e){
            return false;
        }
    }

    private JSONObject buildDelSaleOpportunityToPlmData(Long id){
        SaleOpportunityDO soDo = validateAndGet(id, true);
        JSONObject json = new JSONObject();
        json.put("fbillno", soDo.getPlmCode());
        return json;
    }

    @Override
//    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunity(SaleOpportunitySaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityExists(updateReqVO.getId());
        // 更新
        SaleOpportunityDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityDO.class);
        updateObj.setPlmSyncStatus(SaleOpportunityConstants.SyncStatus.UN_SYNC);
        saleOpportunityMapper.updateById(updateObj);
        updateSaleOpportunityAttachments(updateReqVO.getId(),updateReqVO);
        autoPublishSaleOpportunity(updateReqVO.getId());
        projectEvaluationService.updateSpecModelAndShellNameByCode(updateReqVO.getCode(),
                updateReqVO.getCustomSpecModel(), updateReqVO.getShellName(), updateReqVO.getProjectLevel());
        saleOpportunityAsyncService.syncSaleOpportunityToPlmUseAsync(updateObj.getId(), SaleOpportunityConstants.SyncType.UPDATE);
    }

    @Override
    public void autoPublishSaleOpportunity(Long id){
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(soDo == null){
            return;
        }
        String customSpecModel = soDo.getCustomSpecModel();
        String shellName = soDo.getShellName();
        String projectLevel = soDo.getProjectLevel();
        Integer rdScope = soDo.getRdScope();
        if(StringUtils.isBlank(customSpecModel) || StringUtils.isBlank(shellName)
                || StringUtils.isBlank(projectLevel) || rdScope == null){
            return;
        }
        List<SaleOpportunityRdStageDO> rdStageList = saleOpportunityRdStageMapper.selectList(new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                .eq(SaleOpportunityRdStageDO::getOpportunityId, id));
        List<SaleOpportunityRdStageDO> optList = Optional.ofNullable(rdStageList).orElse(Collections.emptyList())
                .stream()
                .filter(t -> t.getRdType() == SaleOpportunityConstants.RdType.OPTICAL)
                .collect(Collectors.toList());
        List<SaleOpportunityRdStageDO> mechList = Optional.ofNullable(rdStageList).orElse(Collections.emptyList())
                .stream()
                .filter(t -> t.getRdType() == SaleOpportunityConstants.RdType.MECHANICAL)
                .collect(Collectors.toList());
        boolean isOptPublished = CollectionUtils.isNotEmpty(optList);
        boolean isMechPublished = CollectionUtils.isNotEmpty(mechList);
        if(rdScope == SaleOpportunityConstants.RdScope.OPTICAL_ONLY && !isOptPublished){
            publishSaleOpportunity(id, SaleOpportunityConstants.RdType.OPTICAL, customSpecModel, shellName, projectLevel);
            return;
        }
        if(rdScope == SaleOpportunityConstants.RdScope.MECHANICAL_ONLY && !isMechPublished){
            publishSaleOpportunity(id, SaleOpportunityConstants.RdType.MECHANICAL, customSpecModel, shellName, projectLevel);
            return;
        }
        if(rdScope == SaleOpportunityConstants.RdScope.ALL){
            if(!isOptPublished){
                publishSaleOpportunity(id, SaleOpportunityConstants.RdType.OPTICAL, customSpecModel, shellName, projectLevel);
                return;
            }
            Integer optRdStatus = soDo.getOpticalRdStatus();
            if(!isMechPublished && isOptPublished && (optRdStatus != null && optRdStatus == SaleOpportunityConstants.Status.FINISHED)) {
                publishSaleOpportunity(id, SaleOpportunityConstants.RdType.MECHANICAL, customSpecModel, shellName, projectLevel);
                return;
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void publishSaleOpportunity(@Valid Long id, Integer rdType,String customSpecModel,String shellName,String projectLevel){
        validateSaleOpportunityExists(id);
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? "1" : loginUser.getId() + "";
        final String userName = loginUser == null ? "admin" : loginUser.getInfo().get("nickname");
        SaleOpportunityDO soDo = SaleOpportunityDO.builder()
                .id(id)
                .customSpecModel(customSpecModel)
                .shellName(shellName)
                .projectLevel(projectLevel)
                .build();
        if(null != rdType && SaleOpportunityConstants.RdType.OPTICAL == rdType) {
            soDo.setOpticalPublisherId(userId);
            soDo.setOpticalPublisherName(userName);
            soDo.setOpticalPublishTime(ChinaTimeUtils.getCurrentChinaTime());
            soDo.setOpticalRdStatus(SaleOpportunityConstants.Status.PUBLISHED);
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.OPTICAL, SaleOpportunityConstants.RdStage.DP0,
                    SaleOpportunityConstants.RdStatus.COMPLETED, true);
        }else if(null != rdType && SaleOpportunityConstants.RdType.MECHANICAL == rdType){
            validateSaleOpportunity4PublishMechanical(id);
            soDo.setMechanicalPublisherId(userId);
            soDo.setMechanicalPublisherName(userName);
            soDo.setMechanicalPublishTime(ChinaTimeUtils.getCurrentChinaTime());
            soDo.setMechanicalRdStatus(SaleOpportunityConstants.Status.PUBLISHED);
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.MECHANICAL, SaleOpportunityConstants.RdStage.DP0,
                    SaleOpportunityConstants.RdStatus.COMPLETED,true);
        }
        SaleOpportunityDO updateDo = saleOpportunityMapper.selectById(id);
        projectEvaluationService.updateSpecModelAndShellNameByCode(updateDo.getCode(),
                updateDo.getCustomSpecModel(), updateDo.getShellName(), updateDo.getProjectLevel());
    }

    private void validateSaleOpportunity4PublishMechanical(@Valid Long id){
        SaleOpportunityDO sodo = saleOpportunityMapper.selectById(id);
        if(null != sodo && null != sodo.getRdScope() && SaleOpportunityConstants.RdScope.MECHANICAL_ONLY == sodo.getRdScope()){
            return;
        }
        if(null == sodo || null == sodo.getOpticalRdStatus() || SaleOpportunityConstants.Status.FINISHED != sodo.getOpticalRdStatus()){
            throw exception(SALE_OPPORTUNITY_OPTICAL_RD_NOT_END);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityOpticalRdStatus(@Valid Long id,Integer opticalRdStatus){
        validateSaleOpportunityExists(id);
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        SaleOpportunityDO soDo = SaleOpportunityDO.builder().id(id).opticalRdStatus(opticalRdStatus).build();
        if(opticalRdStatus == SaleOpportunityConstants.Status.PUBLISHED){
            soDo.setOpticalPublisherId(userId);
            soDo.setOpticalPublisherName(userName);
            soDo.setOpticalPublishTime(ChinaTimeUtils.getCurrentChinaTime());
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.OPTICAL, SaleOpportunityConstants.RdStage.DP0,
                    SaleOpportunityConstants.RdStatus.COMPLETED,true);
        } else if (opticalRdStatus == SaleOpportunityConstants.Status.ACCEPTED) {
            soDo.setOpticalReceiverId(userId);
            soDo.setOpticalReceiverName(userName);
            soDo.setOpticalReceiveTime(ChinaTimeUtils.getCurrentChinaTime());
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.OPTICAL, SaleOpportunityConstants.RdStage.DP1,
                    SaleOpportunityConstants.RdStatus.UN_START,false);
        }else if (opticalRdStatus == SaleOpportunityConstants.Status.CANCELED) {
            saleOpportunityMapper.updateById(soDo);
            saleOpportunityRdStageMapper.delete(new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                    .eq(SaleOpportunityRdStageDO::getOpportunityId,id)
                    .eq(SaleOpportunityRdStageDO::getRdType, SaleOpportunityConstants.RdType.OPTICAL)
                    .eq(SaleOpportunityRdStageDO::getRdStage, SaleOpportunityConstants.RdStage.DP0));
        }
    }

    /**
     * 更新销售机会机械研发状态
     * @param id  ID
     * @param mechanicalRdStatus 机械研发状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityMechanicalRdStatus(@Valid Long id,Integer mechanicalRdStatus){
        validateSaleOpportunityExists(id);
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        SaleOpportunityDO soDo = SaleOpportunityDO.builder().id(id).mechanicalRdStatus(mechanicalRdStatus).build();
        if(mechanicalRdStatus == SaleOpportunityConstants.Status.PUBLISHED){
            soDo.setMechanicalPublisherId(userId);
            soDo.setMechanicalPublisherName(userName);
            soDo.setMechanicalPublishTime(ChinaTimeUtils.getCurrentChinaTime());
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.MECHANICAL, SaleOpportunityConstants.RdStage.DP0,
                    SaleOpportunityConstants.RdStatus.COMPLETED,true);
        } else if (mechanicalRdStatus == SaleOpportunityConstants.Status.ACCEPTED) {
            soDo.setMechanicalReceiverId(userId);
            soDo.setMechanicalReceiverName(userName);
            soDo.setMechanicalReceiveTime(ChinaTimeUtils.getCurrentChinaTime());
            saleOpportunityMapper.updateById(soDo);
            addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.MECHANICAL, SaleOpportunityConstants.RdStage.DP1,
                    SaleOpportunityConstants.RdStatus.UN_START,false);
        } else if (mechanicalRdStatus == SaleOpportunityConstants.Status.CANCELED) {
            saleOpportunityMapper.updateById(soDo);
            saleOpportunityRdStageMapper.delete(new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                    .eq(SaleOpportunityRdStageDO::getOpportunityId,id)
                    .eq(SaleOpportunityRdStageDO::getRdType, SaleOpportunityConstants.RdType.MECHANICAL)
                    .eq(SaleOpportunityRdStageDO::getRdStage, SaleOpportunityConstants.RdStage.DP0));
        }
    }

    private SaleOpportunityRdStageDO addNewSaleOpportunityRdStage(Long opportunityId,Integer rdType,Integer rdStage
            ,Integer rdStatus,Boolean isApproved){
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        SaleOpportunityRdStageDO soRdStage = saleOpportunityRdStageMapper.selectOne(new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                .eq(SaleOpportunityRdStageDO::getOpportunityId, opportunityId)
                .eq(SaleOpportunityRdStageDO::getRdType, rdType)
                .eq(SaleOpportunityRdStageDO::getRdStage, rdStage)
                .eq(SaleOpportunityRdStageDO::getDeveloperId, userId));
        if(soRdStage != null){
            return soRdStage;
        }
        SaleOpportunityRdStageDO rdStageDO = SaleOpportunityRdStageDO.builder()
                .opportunityId(opportunityId)
                .developerId(userId)
                .developerName(userName)
                .rdType(rdType)
                .rdStage(rdStage)
                .rdStatus(rdStatus)
                .approverId(isApproved ? userId : null)
                .approverName(isApproved ? userName : null)
                .approveStatus(isApproved ? SaleOpportunityConstants.ApproveStatus.APPROVED : null)
                .approveTime(isApproved ? ChinaTimeUtils.getCurrentChinaTime() : null)
                .build();
        saleOpportunityRdStageMapper.insert(rdStageDO);
        return rdStageDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"'erp:sale-opportunity:grab:' + #rdType"}, expire = 30000, acquireTimeout = 30000)
    public SaleOpportunityRdStageDO grabSaleOpportunity(@Valid Long id,Integer rdType){
        Objects.requireNonNull(id,"ID不能为空");
        Objects.requireNonNull(rdType,"研发类型不能为空");
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(null ==  soDo){
            throw exception(SALE_OPPORTUNITY_NOT_EXISTS);
        }
        if((rdType == SaleOpportunityConstants.RdType.OPTICAL && null != soDo.getOpticalRdStatus()
                && soDo.getOpticalRdStatus() == SaleOpportunityConstants.Status.FINISHED)
                || (rdType == SaleOpportunityConstants.RdType.MECHANICAL && null != soDo.getMechanicalRdStatus()
                && soDo.getMechanicalRdStatus() == SaleOpportunityConstants.Status.FINISHED)){
            throw exception(SALE_OPPORTUNITY_IS_COMPLETED);
        }
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        SaleOpportunityDO.SaleOpportunityDOBuilder sodoBuilder = SaleOpportunityDO.builder().id(id);
        SaleOpportunityRdStageDO rdStageDO = null;
        if(rdType == SaleOpportunityConstants.RdType.OPTICAL){
//            sodoBuilder.opticalRdStatus(SaleOpportunityConstants.Status.ACCEPTED)
//                    .opticalReceiverId(userId)
//                    .opticalReceiverName(userName)
//                    .opticalReceiveTime(now);
//            saleOpportunityMapper.updateById(sodoBuilder.build());
            if(soDo.getOpticalRdStatus() == SaleOpportunityConstants.Status.PUBLISHED){
                sodoBuilder.opticalRdStatus(SaleOpportunityConstants.Status.ACCEPTED).opticalReceiveTime(now);
                saleOpportunityMapper.updateById(sodoBuilder.build());
            }
            rdStageDO = addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.OPTICAL, SaleOpportunityConstants.RdStage.DP1,
                    SaleOpportunityConstants.RdStatus.UN_START,false);
        } else if (rdType == SaleOpportunityConstants.RdType.MECHANICAL) {
//            sodoBuilder.mechanicalRdStatus(SaleOpportunityConstants.Status.ACCEPTED)
//                    .mechanicalReceiverId(userId)
//                    .mechanicalReceiverName(userName)
//                    .mechanicalReceiveTime(now);
//            saleOpportunityMapper.updateById(sodoBuilder.build());
            if(soDo.getMechanicalRdStatus() == SaleOpportunityConstants.Status.PUBLISHED){
                sodoBuilder.mechanicalRdStatus(SaleOpportunityConstants.Status.ACCEPTED).mechanicalReceiveTime(now);
                saleOpportunityMapper.updateById(sodoBuilder.build());
            }
            rdStageDO = addNewSaleOpportunityRdStage(id, SaleOpportunityConstants.RdType.MECHANICAL, SaleOpportunityConstants.RdStage.DP1,
                    SaleOpportunityConstants.RdStatus.UN_START,false);
        }else{
            throw new RuntimeException("无效的研发[rdType]");
        }
        return rdStageDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityRdStageDO cancelGrabSaleOpportunity(@Valid Long rdStageId){
        SaleOpportunityRdStageDO rdStageDO = saleOpportunityRdStageMapper.selectById(rdStageId);
        if(null == rdStageDO){
            throw exception(SALE_OPPORTUNITY_RD_STAGE_NOT_EXISTS);
        }
        saleOpportunityRdStageMapper.updateById(SaleOpportunityRdStageDO.builder().id(rdStageId).remark("取消抢单").build());
        saleOpportunityRdStageMapper.deleteById(rdStageId);
        Long count = saleOpportunityRdStageMapper.selectCount(new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                .eq(SaleOpportunityRdStageDO::getOpportunityId, rdStageDO.getOpportunityId())
                .eq(SaleOpportunityRdStageDO::getRdType, rdStageDO.getRdType())
                .eq(SaleOpportunityRdStageDO::getRdStage, rdStageDO.getRdStage())
        );
        if(count == null || count == 0){
            SaleOpportunityDO.SaleOpportunityDOBuilder builder = SaleOpportunityDO.builder().id(rdStageDO.getOpportunityId());
            if(rdStageDO.getRdType() == SaleOpportunityConstants.RdType.OPTICAL){
                builder.opticalRdStatus(SaleOpportunityConstants.Status.PUBLISHED);
            }else if(rdStageDO.getRdType() == SaleOpportunityConstants.RdType.MECHANICAL){
                builder.mechanicalRdStatus(SaleOpportunityConstants.Status.PUBLISHED);
            }else{
                throw new RuntimeException("无效的研发[rdType]");
            }
            saleOpportunityMapper.updateById(builder.build());
        }
        return rdStageDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityDO terminateSaleOpportunity(@Valid Long id, String terminationReason){
        validateSaleOpportunityExists(id);
        Objects.requireNonNull(terminationReason,"终止原因不能为空");
        LoginUser user = SecurityFrameworkUtils.getLoginUser();
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(id)
                .terminationStatus(SaleOpportunityConstants.TerminationStatus.TERMINATED)
                .terminationReason(terminationReason)
                .terminationTime(now)
                .terminateUserId(user == null ? null : user.getId() + "")
                .terminateUserName(user == null ? null : user.getInfo().get("nickname"))
                .build());
        SaleOpportunityDO returnDo = saleOpportunityMapper.selectById(id);
        projectEvaluationMapper.update(ProjectEvaluationDO.builder()
                        .terminationStatus(SaleOpportunityConstants.TerminationStatus.TERMINATED)
                        .terminationReason(terminationReason)
                        .terminationTime(now)
                        .terminateUserId(user == null ? null : user.getId() + "")
                        .terminateUserName(user == null ? null : user.getInfo().get("nickname"))
                        .build(),
                new LambdaQueryWrapperX<ProjectEvaluationDO>().eq(ProjectEvaluationDO::getCode, returnDo.getCode()));
        return returnDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityDO terminateSaleOpportunityByCode(String code, String terminationReason){
        if(StringUtils.isBlank(code)){
            return null;
        }
        SaleOpportunityDO soDo = saleOpportunityMapper.selectFirstOne(new LambdaQueryWrapperX<SaleOpportunityDO>()
                .eq(SaleOpportunityDO::getCode, code));
        if(soDo == null){
            return null;
        }
        return terminateSaleOpportunity(soDo.getId(), terminationReason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityDO cancelTerminateSaleOpportunity(@Valid Long id){
        validateSaleOpportunityExists(id);
        saleOpportunityMapper.updateById(SaleOpportunityDO.builder()
                .id(id)
                .terminationStatus(SaleOpportunityConstants.TerminationStatus.UN_TERMINATED)
                .build());
        SaleOpportunityDO returnDo = saleOpportunityMapper.selectById(id);
        projectEvaluationMapper.update(ProjectEvaluationDO.builder()
                        .terminationStatus(SaleOpportunityConstants.TerminationStatus.UN_TERMINATED).build(),
                new LambdaQueryWrapperX<ProjectEvaluationDO>().eq(ProjectEvaluationDO::getCode, returnDo.getCode()));
        return returnDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityDO cancelTerminateSaleOpportunityByCode(String code){
        if(StringUtils.isBlank(code)){
            return null;
        }
        SaleOpportunityDO soDo = saleOpportunityMapper.selectFirstOne(new LambdaQueryWrapperX<SaleOpportunityDO>()
                .eq(SaleOpportunityDO::getCode, code));
        if(soDo == null){
            return null;
        }
        return cancelTerminateSaleOpportunity(soDo.getId());
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOpportunity(@Valid List<String> codeList){
        if(CollectionUtils.isEmpty(codeList)){
            throw new RuntimeException("数据为空");
        }
        codeList.forEach(code -> {
            saleOpportunityMapper.delete(new LambdaQueryWrapperX<SaleOpportunityDO>()
                    .eq(SaleOpportunityDO::getCode, code));
        });
//        saleOpportunityAsyncService.deleteSaleOpportunityToPlmByCodesUseAsync(codeList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOpportunity(Long id) {
        // 校验存在
        validateSaleOpportunityExists(id);
        // 删除
        saleOpportunityMapper.deleteById(id);
//        saleOpportunityAsyncService.deleteSaleOpportunityToPlmUseAsync(id);
    }

    private void validateSaleOpportunityExists(Long id) {
        if (saleOpportunityMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityDO getSaleOpportunity(Long id) {
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(null != soDo){
            List<SaleOpportunityAttachmentDO> soaDoList =  saleOpportunityAttachmentMapper
                    .selectList(SaleOpportunityAttachmentDO::getOpportunityId, id);
            soDo.setAttachments(soaDoList);
        }
        return soDo;
    }

    @Override
    public SaleOpportunityRespVO getSaleOpportunityByCustom(Long id){
        SaleOpportunityDO soDo = saleOpportunityMapper.selectById(id);
        if(null == soDo){
            return null;
        }
        SaleOpportunityRespVO respVO = BeanUtils.toBean(soDo, SaleOpportunityRespVO.class);
        setSaleOpportunityAttachments(respVO);
        setSaleOpportunityRdStage(respVO);
        return respVO;
    }

    private void setSaleOpportunityAttachments(List<SaleOpportunityRespVO> respVOList){
        if(CollectionUtils.isEmpty(respVOList)){
            return;
        }
        respVOList.forEach(this::setSaleOpportunityAttachments);
    }

    private void setSaleOpportunityAttachments(SaleOpportunityRespVO respVO){
        if(null == respVO || null == respVO.getId()){
            return;
        }
        List<SaleOpportunityAttachmentDO> attachmentDOS = saleOpportunityAttachmentMapper.selectListByOpportunityId(respVO.getId());
        if(CollectionUtils.isEmpty(attachmentDOS)){
            return;
        }
        List<SaleOpportunityAttachmentRespVO> attachmentRespVOs = BeanUtils.toBean(attachmentDOS,SaleOpportunityAttachmentRespVO.class);
        respVO.setAttachments(attachmentRespVOs.stream()
                .filter(att -> att.getType() == SaleOpportunityConstants.AttachmentType.BASIC)
                .collect(Collectors.toList()));
        respVO.setRdFeedbackAttachments(attachmentRespVOs.stream()
                .filter(att -> att.getType() == SaleOpportunityConstants.AttachmentType.RD_FEEDBACK)
                .collect(Collectors.toList()));
        respVO.setOpticalRdAttachments(attachmentRespVOs.stream()
                .filter(att -> att.getType() == SaleOpportunityConstants.AttachmentType.RD_OPTICAL)
                .collect(Collectors.toList()));
        respVO.setMechanicalRdAttachments(attachmentRespVOs.stream()
                .filter(att -> att.getType() == SaleOpportunityConstants.AttachmentType.RD_MECHANICAL)
                .collect(Collectors.toList()));
        respVO.setNpiRdAttachments(attachmentRespVOs.stream()
                .filter(att -> att.getType() == SaleOpportunityConstants.AttachmentType.RD_NPI_MECHANICAL)
                .collect(Collectors.toList()));
    }

    @Override
    public PageResult<SaleOpportunityDO> getSaleOpportunityPage(SaleOpportunityPageReqVO pageReqVO) {
        PageUtils.buildDefaultSortingField(pageReqVO, SaleOpportunityDO::getCreatedAt); // 默认创建时间排序
        return saleOpportunityMapper.selectPage(pageReqVO);
    }

    public PageResult<SaleOpportunityRespVO> getSaleOpportunityPageByCustom(SaleOpportunityPageReqVO pageReqVO){
        buildOtherParams(pageReqVO);
        List<SaleOpportunityDO> list = saleOpportunityMapper.selectPageByCustom(pageReqVO);
        long total = saleOpportunityMapper.selectCountByCustom(pageReqVO);
        List<SaleOpportunityRespVO> respVOS = BeanUtils.toBean(list, SaleOpportunityRespVO.class);
        setSaleOpportunityRdStages(respVOS);
        return new PageResult(respVOS, total);
    }

    private void setSaleOpportunityRdStage(SaleOpportunityRespVO respVO){
        if(null == respVO || null == respVO.getId()){
            return;
        }
        List<SaleOpportunityRdStageDO> rdStageDOS = saleOpportunityRdStageMapper.selectListByOpportunityId(respVO.getId());
        if(!CollectionUtils.isEmpty(rdStageDOS)){
            List<SaleOpportunityRdStageRespVO> stageRespVOS = BeanUtils.toBean(rdStageDOS, SaleOpportunityRdStageRespVO.class);
            respVO.setOpticalRdStages(stageRespVOS.stream()
                    .filter(stage -> stage.getRdType() == SaleOpportunityConstants.RdType.OPTICAL)
                    .sorted(Comparator.comparingInt(SaleOpportunityRdStageRespVO::getRdStage))
                    .collect(Collectors.toList()));
            respVO.setMechanicalRdStages(stageRespVOS.stream()
                    .filter(stage -> stage.getRdType() == SaleOpportunityConstants.RdType.MECHANICAL)
                    .sorted(Comparator.comparingInt(SaleOpportunityRdStageRespVO::getRdStage))
                    .collect(Collectors.toList()));
        }
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoMapper.selectOne(SaleOpportunityNpiInfoDO::getOpportunityId, respVO.getId());
        if(null != npiInfoDO){
            respVO.setNpiInfo(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
        }
    }

    @Override
    public List<SaleOpportunityDO> getSaleOpportunityStatisticsData(){
        return saleOpportunityMapper.selectStatisticsData();
    }

    @Override
    public List<SaleOpportunityStatisticsDataVO> getSaleOpportunityStatisticsDataVOList(){
        return saleOpportunityMapper.statisticsData();
    }

    private void setSaleOpportunityRdStages(List<SaleOpportunityRespVO> respVOList){
        if(CollectionUtils.isEmpty(respVOList)){
            return;
        }
        respVOList.forEach(this::setSaleOpportunityRdStage);
    }

    private void buildOtherParams(SaleOpportunityPageReqVO pageReqVO){
        pageReqVO.setPageOffset((pageReqVO.getPageNo() - 1) * pageReqVO.getPageSize());
        PageUtils.buildDefaultSortingField(pageReqVO, SaleOpportunityDO::getCreatedAt);
        List<SortingField> sortingFields = pageReqVO.getSortingFields();
        if(CollectionUtils.isNotEmpty(sortingFields)){
            sortingFields.forEach(sortingField -> {
                sortingField.setField(NamingUtils.camelToUnderscore(sortingField.getField()));
            });
        }
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
//        if(pageReqVO.getMenuType() != null && pageReqVO.getMenuType() == SaleOpportunityPageReqVO.MenuType.ACCEPTED){
            pageReqVO.setUserId(loginUserId + "");
//        }
    }


}