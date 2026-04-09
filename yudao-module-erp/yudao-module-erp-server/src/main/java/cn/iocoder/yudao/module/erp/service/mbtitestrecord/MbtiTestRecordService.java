package cn.iocoder.yudao.module.erp.service.mbtitestrecord;

import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordSimpleDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

/**
 * MBTI测试记录 Service 接口
 *
 * @author 星汉管理员
 */
public interface MbtiTestRecordService {

    /**
     * 创建MBTI测试记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMbtiTestRecord(@Valid MbtiTestRecordSaveReqVO createReqVO);

    /**
     * 更新MBTI测试记录
     *
     * @param updateReqVO 更新信息
     */
    void updateMbtiTestRecord(@Valid MbtiTestRecordSaveReqVO updateReqVO);

    /**
     * 删除MBTI测试记录
     *
     * @param id 编号
     */
    void deleteMbtiTestRecord(Long id);

    /**
     * 获得MBTI测试记录
     *
     * @param id 编号
     * @return MBTI测试记录
     */
    MbtiTestRecordDO getMbtiTestRecord(Long id);

    /**
     * 获得MBTI测试记录结果
     *
     * @param id 编号
     * @return MBTI测试记录结果
     */
    String getMbtiTestRecordReportData(Long id);

    /**
     * 获得MBTI测试记录结果
     * @param userName
     * @param userPhone
     * @return
     */
    Long getMbtiTestRecordResultId(String userName, String userPhone);

    /**
     * 获得MBTI测试记录分页
     *
     * @param pageReqVO 分页查询
     * @return MBTI测试记录分页
     */
    PageResult<MbtiTestRecordDO> getMbtiTestRecordPage(MbtiTestRecordPageReqVO pageReqVO);

    /**
     * 获得MBTI测试记录分页
     *
     * @param pageReqVO 分页查询
     * @return MBTI测试记录分页
     */
    PageResult<MbtiTestRecordSimpleDO> getMbtiTestRecordSimplePage(MbtiTestRecordPageReqVO pageReqVO);

    /**
     * 获得MBTI测试记录列表, 用于 Excel 导出
     * @param pageReqVO
     * @return
     */
    List<MbtiTestRecordExcelRespVO>  getMbtiTestRecordExportData(MbtiTestRecordPageReqVO pageReqVO);

}