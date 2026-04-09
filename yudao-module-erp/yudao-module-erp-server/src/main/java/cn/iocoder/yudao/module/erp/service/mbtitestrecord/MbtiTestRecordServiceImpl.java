package cn.iocoder.yudao.module.erp.service.mbtitestrecord;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordSimpleDO;
import cn.iocoder.yudao.module.erp.dal.mysql.mbtitestrecord.MbtiTestRecordSimpleMapper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.mbtitestrecord.MbtiTestRecordMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * MBTI测试记录 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class MbtiTestRecordServiceImpl implements MbtiTestRecordService {

    @Resource
    private MbtiTestRecordMapper mbtiTestRecordMapper;
    @Resource
    private MbtiTestRecordSimpleMapper mbtiTestRecordSimpleMapper;

    @Override
    public Long createMbtiTestRecord(MbtiTestRecordSaveReqVO createReqVO) {
        // 插入
        MbtiTestRecordDO mbtiTestRecord = BeanUtils.toBean(createReqVO, MbtiTestRecordDO.class);
        mbtiTestRecordMapper.insert(mbtiTestRecord);
        // 返回
        return mbtiTestRecord.getId();
    }

    @Override
    public void updateMbtiTestRecord(MbtiTestRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateMbtiTestRecordExists(updateReqVO.getId());
        // 更新
        MbtiTestRecordDO updateObj = BeanUtils.toBean(updateReqVO, MbtiTestRecordDO.class);
        mbtiTestRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteMbtiTestRecord(Long id) {
        // 校验存在
        validateMbtiTestRecordExists(id);
        // 删除
        mbtiTestRecordMapper.deleteById(id);
    }

    private void validateMbtiTestRecordExists(Long id) {
        if (mbtiTestRecordMapper.selectById(id) == null) {
            throw exception(MBTI_TEST_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public MbtiTestRecordDO getMbtiTestRecord(Long id) {
        return mbtiTestRecordMapper.selectById(id);
    }

    @Override
    public String getMbtiTestRecordReportData(Long id){
        if(id == null){
            return null;
        }
        MbtiTestRecordDO recordDO = mbtiTestRecordMapper.selectById(id);
        return recordDO == null ? null : recordDO.getPosterImage();
    }

    @Override
    public Long getMbtiTestRecordResultId(String userName,String userPhone){
        if(StringUtils.isBlank(userName) || StringUtils.isBlank(userPhone)){
            return null;
        }
        MbtiTestRecordDO mbtiTestRecordDO = mbtiTestRecordMapper.selectFirstOne(new LambdaQueryWrapperX<MbtiTestRecordDO>()
                .eq(MbtiTestRecordDO::getUserName,userName)
                .eq(MbtiTestRecordDO::getUserPhone,userPhone)
                .orderByDesc(MbtiTestRecordDO::getId));
        return mbtiTestRecordDO == null ? null : mbtiTestRecordDO.getId();
    }

    @Override
    public PageResult<MbtiTestRecordDO> getMbtiTestRecordPage(MbtiTestRecordPageReqVO pageReqVO) {
        return mbtiTestRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<MbtiTestRecordSimpleDO> getMbtiTestRecordSimplePage(MbtiTestRecordPageReqVO pageReqVO){
        return mbtiTestRecordSimpleMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MbtiTestRecordExcelRespVO>  getMbtiTestRecordExportData(MbtiTestRecordPageReqVO pageReqVO){
        PageResult<MbtiTestRecordSimpleDO> pageResult = getMbtiTestRecordSimplePage(pageReqVO);
        List<MbtiTestRecordSimpleDO> list = pageResult.getList();
        return list.stream().map(item -> {
            MbtiTestRecordExcelRespVO respVO = BeanUtils.toBean(item, MbtiTestRecordExcelRespVO.class);
            respVO.setDurationSecondsFmt(formatDuration(item.getDurationSeconds()));
            respVO.setPersonalityType(item.getPersonalityType() + "(" + item.getPersonalitySubtitle() + ")");
            final MbtiTestRecordDO recordDO = mbtiTestRecordMapper.selectById(item.getId());
            JSONObject personality = JSONObject.parseObject(recordDO.getPersonalityJson());
            String desc = personality.getString("description");
            String strengthsStr = personality.getString("strengths");
            String weaknessesStr = personality.getString("weaknesses");
            String careersStr = personality.getString("careers");
            String celebritiesStr = personality.getString("celebrities");
            List<String> strengths = JSONArray.parseArray(strengthsStr,String.class);
            List<String> weaknesses = JSONArray.parseArray(weaknessesStr,String.class);
            List<String> careers = JSONArray.parseArray(careersStr,String.class);
            List<String> celebrities = JSONArray.parseArray(celebritiesStr,String.class);
            respVO.setPersonalityDesc(desc);
            respVO.setPersonalityStrengths(CollectionUtil.join(strengths, "、"));
            respVO.setPersonalityWeaknesses(CollectionUtil.join(weaknesses, "、"));
            respVO.setPersonalityCareers(CollectionUtil.join(careers, "、"));
            respVO.setPersonalityCelebrities(CollectionUtil.join(celebrities, "、"));
            return respVO;
        }).toList();
    }

    public static String formatDuration(Integer value) {
        if (value == null || value <= 0) {
            return "";
        }
        long min = Math.floorDiv(value, 60);
        long sec = value % 60;
        return min + "分" + sec + "秒";
    }


}