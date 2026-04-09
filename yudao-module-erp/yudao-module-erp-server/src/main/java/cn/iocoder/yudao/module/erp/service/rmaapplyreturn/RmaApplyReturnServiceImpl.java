package cn.iocoder.yudao.module.erp.service.rmaapplyreturn;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnSaveReqDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaLoginUserDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.dto.RmaMaterialDetailSaveReqDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.RmaMaterialDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.RmaMaterialDetailflowRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig.RmaAnalysisConfigDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail.RmaMaterialDetailDO;
import cn.iocoder.yudao.module.erp.dal.mysql.rmaanalysisconfig.RmaAnalysisConfigMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.rmacustomerinfo.RmaCustomerInfoMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.rmamaterialdetail.RmaMaterialDetailMapper;
import cn.iocoder.yudao.module.erp.enums.RmaReturnConstants;
import cn.iocoder.yudao.module.erp.service.rmano.RmaNoService;
import cn.iocoder.yudao.module.erp.utils.RmaSecurityUtils;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmaapplyreturn.RmaApplyReturnMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA客退申请 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaApplyReturnServiceImpl implements RmaApplyReturnService {
    private static final String TOKEN_REDIS_KEY_PREFIX = "rma:";
    private static final int TOKEN_EXPIRE_HOURS = 15;

    @Resource
    private RmaApplyReturnMapper rmaApplyReturnMapper;
    @Resource
    private RmaCustomerInfoMapper rmaCustomerInfoMapper;
    @Resource
    private RmaMaterialDetailMapper rmaMaterialDetailMapper;
    @Resource
    private RmaAnalysisConfigMapper rmaAnalysisConfigMapper;
    @Resource
    private RmaNoService rmaNoService;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaApplyReturnDO createRmaApplyReturn(RmaApplyReturnSaveReqVO createReqVO) {
        // 插入
        RmaApplyReturnDO rmaApplyReturn = BeanUtils.toBean(createReqVO, RmaApplyReturnDO.class);
        if(rmaApplyReturn.getVerify() == null) {
            rmaApplyReturn.setVerify(RmaReturnConstants.Verify.UN_APPLY);
        }else if(RmaReturnConstants.Verify.UN_REVIEWED == rmaApplyReturn.getVerify() && rmaApplyReturn.getApplyTime() == null ){
            rmaApplyReturn.setApplyTime(ChinaTimeUtils.getCurrentChinaTime());
        }
        rmaApplyReturn.setCrmRmaNo(rmaNoService.generateRmaNo());
        rmaApplyReturnMapper.insert(rmaApplyReturn);
        Long detailCount = rmaMaterialDetailMapper.selectCount(new LambdaQueryWrapperX<RmaMaterialDetailDO>()
                .eq(RmaMaterialDetailDO::getCrmRmaNo, rmaApplyReturn.getCrmRmaNo()));
        rmaApplyReturnMapper.updateById(RmaApplyReturnDO.builder().id(rmaApplyReturn.getId()).returnCount(detailCount.intValue()).build());
        // 返回
        return rmaApplyReturnMapper.selectById(rmaApplyReturn.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaApplyReturnDO updateRmaApplyReturn(RmaApplyReturnSaveReqVO updateReqVO) {
        // 校验存在
        validateRmaApplyReturnExists(updateReqVO.getId());
        // 更新
        RmaApplyReturnDO updateObj = BeanUtils.toBean(updateReqVO, RmaApplyReturnDO.class);
        rmaApplyReturnMapper.updateById(updateObj);
        Long detailCount = rmaMaterialDetailMapper.selectCount(new LambdaQueryWrapperX<RmaMaterialDetailDO>()
                .eq(RmaMaterialDetailDO::getCrmRmaNo, updateObj.getCrmRmaNo()));
        rmaApplyReturnMapper.updateById(RmaApplyReturnDO.builder().id(updateObj.getId()).returnCount(detailCount.intValue()).build());
        return rmaApplyReturnMapper.selectById(updateObj.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaApplyReturnDO approvalRmaApplyReturn(Long id, Integer verify, String materialType, String verifyComment){
        validateRmaApplyReturnExists(id == null ? null : id.intValue());
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? "" : loginUser.getId() + "";
        final String userName = loginUser == null ? "" : loginUser.getInfo().get("nickname");
        RmaApplyReturnDO.RmaApplyReturnDOBuilder returnDOBuilder = RmaApplyReturnDO.builder()
                .id(id.intValue())
                .materialType(materialType)
                .verify(verify)
                .verifyComment(verifyComment)
                .verifyPeopleId(userId == null ? null : Integer.valueOf(userId))
                .verifyPeople(userName)
                .verifyTime(ChinaTimeUtils.getCurrentChinaTime());
        RmaApplyReturnDO rmaApplyReturnDO = rmaApplyReturnMapper.selectById(id);
        RmaAnalysisConfigDO analysisConfigDO = rmaAnalysisConfigMapper.selectFirstOne(new LambdaQueryWrapperX<RmaAnalysisConfigDO>()
                .eq(RmaAnalysisConfigDO::getProductType, materialType)
                .eq(RmaAnalysisConfigDO::getReturnType, rmaApplyReturnDO.getCustomerReturnType()));
        if(analysisConfigDO != null){
            returnDOBuilder.analysisCfgId(analysisConfigDO.getId())
                    .techLeaderId(analysisConfigDO.getTechLeaderId())
                    .techLeaderName(analysisConfigDO.getTechLeaderName());
        }
        rmaApplyReturnMapper.updateById(returnDOBuilder.build());
        return rmaApplyReturnMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRmaApplyReturn(Integer id) {
        // 校验存在
        validateRmaApplyReturnExists(id);
        // 删除
        rmaApplyReturnMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaApplyReturnSaveReqDTO applyRmaApplyReturn(Integer id){
        validateRmaApplyReturnExists(id);
        rmaApplyReturnMapper.updateById(RmaApplyReturnDO.builder()
                .id(id)
                .verify(RmaReturnConstants.Verify.UN_REVIEWED)
                .applyTime(ChinaTimeUtils.getCurrentChinaTime())
                .build());
        RmaApplyReturnDO rmaApplyReturn = rmaApplyReturnMapper.selectById(id);
        return BeanUtils.toBean(rmaApplyReturn, RmaApplyReturnSaveReqDTO.class);
    }

    private void validateRmaApplyReturnExists(Integer id) {
        if (rmaApplyReturnMapper.selectById(id) == null) {
            throw exception(RMA_APPLY_RETURN_NOT_EXISTS);
        }
    }

    @Override
    public RmaApplyReturnDO getRmaApplyReturn(Integer id) {
        return rmaApplyReturnMapper.selectById(id);
    }

    @Override
    public PageResult<RmaApplyReturnDO> getRmaApplyReturnPage(RmaApplyReturnPageReqVO pageReqVO) {
        return rmaApplyReturnMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RmaApplyReturnSaveReqDTO createOrUpdateRmaApplyReturn(RmaApplyReturnSaveReqDTO reqDTO){
        if(reqDTO == null){
            throw new RuntimeException("请求数据为空");
        }
        RmaApplyReturnDO rmaApplyReturn = BeanUtils.toBean(reqDTO, RmaApplyReturnDO.class);
        if(rmaApplyReturn.getVerify() == null) {
            rmaApplyReturn.setVerify(RmaReturnConstants.Verify.UN_APPLY);
        }
        List<RmaMaterialDetailSaveReqDTO> detailDtoList = reqDTO.getDetailList();
        final String customerCode = RmaSecurityUtils.getRmaCustomerCode();
        setCustomerInfo(rmaApplyReturn, customerCode);
        setTechAnalysisInfo(rmaApplyReturn);
        if(rmaApplyReturn.getId() == null) {
            final String rmaNo = rmaNoService.generateRmaNo();
            rmaApplyReturn.setCrmRmaNo(rmaNo);
            rmaApplyReturnMapper.insert(rmaApplyReturn);
            List<RmaMaterialDetailDO> detailDOList = BeanUtils.toBean(detailDtoList, RmaMaterialDetailDO.class);
            if(CollUtil.isNotEmpty(detailDOList)){
                for(RmaMaterialDetailDO detailDO : detailDOList){
                    detailDO.setCrmRmaNo(rmaNo);
                    detailDO.setRcardNo(detailDO.getProductSn());
                    detailDO.setIsAccept("N");
                    rmaMaterialDetailMapper.insert(detailDO);
                }
            }
        }else{
            rmaApplyReturnMapper.updateById(rmaApplyReturn);
            if(CollUtil.isEmpty(detailDtoList)){
                rmaMaterialDetailMapper.delete(new LambdaQueryWrapper<RmaMaterialDetailDO>()
                        .eq(RmaMaterialDetailDO::getCrmRmaNo, rmaApplyReturn.getCrmRmaNo()));
            }else{
                List<RmaMaterialDetailflowRespVO> oldDetails = rmaMaterialDetailMapper.getRmaMaterialDetailByRmaNo(rmaApplyReturn.getCrmRmaNo());
                Map<String, RmaMaterialDetailflowRespVO> oldDetailsMap = Optional.ofNullable(oldDetails)
                        .orElse(Collections.emptyList())
                        .stream()
                        .collect(Collectors.toMap(RmaMaterialDetailflowRespVO::getProductSn, Function.identity(), (o1,o2) -> o2));
                List<String> notExistsProductSnList = new ArrayList<>();
                for(RmaMaterialDetailSaveReqDTO detailDto : detailDtoList){
                    RmaMaterialDetailDO detailDO = BeanUtils.toBean(detailDto, RmaMaterialDetailDO.class);
                    detailDO.setCrmRmaNo(rmaApplyReturn.getCrmRmaNo());
                    detailDO.setRcardNo(detailDO.getProductSn());
                    if(detailDto.getId() == null){
                        rmaMaterialDetailMapper.insert(detailDO);
                    }else{
                        if(oldDetailsMap.containsKey(detailDto.getProductSn())){
                            RmaMaterialDetailflowRespVO oldDetailVO = oldDetailsMap.get(detailDto.getProductSn());
                            RmaMaterialDetailDO oldDetailDo = BeanUtils.toBean(oldDetailVO, RmaMaterialDetailDO.class);
                            BeanUtils.copyProperties(detailDO, oldDetailDo);
                            rmaMaterialDetailMapper.updateById(oldDetailDo);
                            oldDetailsMap.remove(detailDto.getProductSn());
                        }else{
                            rmaMaterialDetailMapper.updateById(detailDO);
                            notExistsProductSnList.add(detailDto.getProductSn());
                        }
                    }
                }
                if(oldDetailsMap != null && !oldDetailsMap.isEmpty()){
                    rmaMaterialDetailMapper.delete(new LambdaQueryWrapper<RmaMaterialDetailDO>()
                            .eq(RmaMaterialDetailDO::getCrmRmaNo, rmaApplyReturn.getCrmRmaNo())
                            .in(RmaMaterialDetailDO::getProductSn, oldDetailsMap.keySet()));
                }
                if(CollUtil.isNotEmpty(notExistsProductSnList)){
                    rmaMaterialDetailMapper.delete(new LambdaQueryWrapper<RmaMaterialDetailDO>()
                            .eq(RmaMaterialDetailDO::getCrmRmaNo, rmaApplyReturn.getCrmRmaNo())
                            .in(RmaMaterialDetailDO::getProductSn, notExistsProductSnList));
                }
            }
        }
        RmaApplyReturnDO returnDO = rmaApplyReturnMapper.selectById(rmaApplyReturn.getId());
        RmaApplyReturnSaveReqDTO resDto = BeanUtils.toBean(returnDO, RmaApplyReturnSaveReqDTO.class);
        List<RmaMaterialDetailflowRespVO> rmaMaterialDetails = rmaMaterialDetailMapper.getRmaMaterialDetailByRmaNo(rmaApplyReturn.getCrmRmaNo());
        resDto.setDetailList(BeanUtils.toBean(rmaMaterialDetails, RmaMaterialDetailSaveReqDTO.class));
        rmaApplyReturnMapper.updateById(RmaApplyReturnDO.builder()
                .id(rmaApplyReturn.getId())
                .returnCount(rmaMaterialDetails == null ? 0 : rmaMaterialDetails.size())
                .build());
        return resDto;
    }

    @Override
    public RmaApplyReturnSaveReqDTO getRmaApplyReturnDetail(Integer id){
        validateRmaApplyReturnExists(id);
        RmaApplyReturnDO returnDO = rmaApplyReturnMapper.selectById(id);
        if(returnDO == null){
            return null;
        }
        RmaApplyReturnSaveReqDTO resDto = BeanUtils.toBean(returnDO, RmaApplyReturnSaveReqDTO.class);
        List<RmaMaterialDetailflowRespVO> rmaMaterialDetails = rmaMaterialDetailMapper.getRmaMaterialDetailByRmaNo(returnDO.getCrmRmaNo());
        resDto.setDetailList(BeanUtils.toBean(rmaMaterialDetails, RmaMaterialDetailSaveReqDTO.class));
        return resDto;
    }

    private void setCustomerInfo(RmaApplyReturnDO rmaApplyReturn, String customerCode){
        RmaCustomerInfoDO customerDo = rmaCustomerInfoMapper.selectFirstOne(new LambdaQueryWrapper<RmaCustomerInfoDO>()
                .eq(RmaCustomerInfoDO::getCode, customerCode));
        if(customerDo == null){
            throw exception(RMA_CUSTOMER_INFO_NOT_EXISTS);
        }
        rmaApplyReturn.setCustomerCode(customerDo.getCode());
        rmaApplyReturn.setCustomerName(customerDo.getName());
        rmaApplyReturn.setCustomerCfgId(customerDo.getId());
        rmaApplyReturn.setSalesLeaderId(customerDo.getSalerId());
        rmaApplyReturn.setSalesLeaderName(customerDo.getSalerName());
    }

    private void setTechAnalysisInfo(RmaApplyReturnDO rmaApplyReturn){
        RmaAnalysisConfigDO analyzeConfigDO = rmaAnalysisConfigMapper.selectFirstOne(new LambdaQueryWrapper<RmaAnalysisConfigDO>()
                .eq(RmaAnalysisConfigDO::getProductType, rmaApplyReturn.getMaterialType())
                .eq(RmaAnalysisConfigDO::getReturnType, rmaApplyReturn.getCustomerReturnType()));
        if(analyzeConfigDO != null){
            rmaApplyReturn.setAnalysisCfgId(analyzeConfigDO.getId());
            rmaApplyReturn.setTechLeaderId(analyzeConfigDO.getTechLeaderId());
            rmaApplyReturn.setTechLeaderName(analyzeConfigDO.getTechLeaderName());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void sync(RmaApplyReturnDTO dto){
        createOrUpdate(dto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByCrmCode(String crmCode){
        if(StringUtils.isBlank(crmCode)){
            throw new RuntimeException("编号参数为空");
        }
        rmaApplyReturnMapper.delete(new LambdaQueryWrapperX<RmaApplyReturnDO>().eq(RmaApplyReturnDO::getCrmRmaNo, crmCode));
    }

    private void createOrUpdate(RmaApplyReturnDTO dto){
        if(dto == null){
            throw new RuntimeException("数据为空");
        }
        RmaApplyReturnDO newDo = BeanUtils.toBean(dto, RmaApplyReturnDO.class);
        Long count = rmaApplyReturnMapper.selectCount(RmaApplyReturnDO::getCrmRmaNo, dto.getCrmRmaNo());
        if(count == null || count == 0){
            rmaApplyReturnMapper.insert(newDo);
        }else{
            rmaApplyReturnMapper.update(newDo, new LambdaQueryWrapperX<RmaApplyReturnDO>().eq(RmaApplyReturnDO::getCrmRmaNo, dto.getCrmRmaNo()));
        }
    }


    @Override
    public List<String> getRmaNoList() {
        return rmaApplyReturnMapper.getRmaNoList();
    }

    @Override
    public RmaLoginUserDTO customerLogin(RmaLoginUserDTO loginUserDTO){
        String userName = loginUserDTO.getUserName();
        String password = loginUserDTO.getPassword();
        if(StringUtils.isBlank(userName) || StringUtils.isBlank(password)){
            throw new RuntimeException("用户名和密码不能为空");
        }
        RmaCustomerInfoDO customerInfoDO = rmaCustomerInfoMapper.selectFirstOne(new LambdaQueryWrapper<RmaCustomerInfoDO>()
                .eq(RmaCustomerInfoDO::getAccount, userName)
                .eq(RmaCustomerInfoDO::getStatus, CommonStatusEnum.ENABLE.getStatus()));
        if(customerInfoDO == null || !password.equals(customerInfoDO.getPassword())){
            throw new RuntimeException("用户名或密码不正确");
        }
        String token = IdUtil.fastSimpleUUID() + "_" + customerInfoDO.getId();
        String key = TOKEN_REDIS_KEY_PREFIX + token;
        RmaLoginUserDTO loginUser = RmaLoginUserDTO.builder()
                .id(customerInfoDO.getId())
                .code(customerInfoDO.getCode())
                .name(customerInfoDO.getName())
                .userName(customerInfoDO.getAccount())
                .token(token)
                .build();
        stringRedisTemplate.opsForValue().set(key, JSON.toJSONString(loginUser), TOKEN_EXPIRE_HOURS, TimeUnit.HOURS);
        return loginUser;
    }

    @Override
    public void customerLogOut(){
        String token = RmaSecurityUtils.getRmaAccessToken();
        if(StrUtil.isBlank(token)){
            return;
        }
        stringRedisTemplate.delete(TOKEN_REDIS_KEY_PREFIX + token);
    }

    @Override
    public RmaLoginUserDTO getCustomerInfo(){
        Long id = RmaSecurityUtils.getRmaLoginUserId();
        if(id == null){
            return null;
        }
        RmaCustomerInfoDO customerInfoDO = rmaCustomerInfoMapper.selectById(id);
        return RmaLoginUserDTO.builder()
                .id(customerInfoDO.getId())
                .code(customerInfoDO.getCode())
                .name(customerInfoDO.getName())
                .userName(customerInfoDO.getAccount())
                .build();
    }

    @Override
    public Long getRmaDetailCount(String rmaNo){
        if(StringUtils.isBlank(rmaNo)){
            return 0L;
        }
        return rmaMaterialDetailMapper.selectCount(new LambdaQueryWrapperX<RmaMaterialDetailDO>().eq(RmaMaterialDetailDO::getCrmRmaNo, rmaNo));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCustomerPassword(String password){
        if(StringUtils.isBlank(password)){
            throw new RuntimeException("密码不能为空");
        }
        Long id = RmaSecurityUtils.getRmaLoginUserId();
        rmaCustomerInfoMapper.updateById(RmaCustomerInfoDO.builder().id(id).password(password).build());
    }

    @Override
    public List<Map<String, Object>> statisticsByReturnType(String customerCode){
        return rmaApplyReturnMapper.statisticsByReturnType(customerCode);
    }

    @Override
    public List<Map<String, Object>> statisticsByReturnStatus(String customerCode){
        return rmaApplyReturnMapper.statisticsByReturnStatus(customerCode);
    }

    @Override
    public List<Map<String, Object>> detailStatisticsByReturnStatus(String customerCode){
        return rmaApplyReturnMapper.statisticsByReturnSnStatus(customerCode);
    }

}