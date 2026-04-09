/**
 * @author TianLong Liu
 * @date 2026-04-02 13:44:10
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.MbtiTestRecordRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.MbtiTestRecordSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordDO;
import cn.iocoder.yudao.module.erp.service.mbtitestrecord.MbtiTestRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author TianLong Liu
 * @date 2026-04-02 13:44:10
 */
@Tag(name = "管理后台 - MBTI测试记录 开放接口")
@RestController
@RequestMapping("/open/erp/mbti-test")
@Validated
public class MbtiTestRecordOpenController {

    @Resource
    private MbtiTestRecordService mbtiTestRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建MBTI测试记录")
    public CommonResult<Long> createMbtiTestRecord(@Valid @RequestBody MbtiTestRecordSaveReqVO createReqVO) {
        return success(mbtiTestRecordService.createMbtiTestRecord(createReqVO));
    }

    @GetMapping("/result/{id}")
    @Operation(summary = "获取MBTI测试记录信息")
    public CommonResult<MbtiTestRecordRespVO> getMbtiTestRecordResult(@PathVariable Long id) {
        MbtiTestRecordDO mbtiTestRecord = mbtiTestRecordService.getMbtiTestRecord(id);
        return success(BeanUtils.toBean(mbtiTestRecord, MbtiTestRecordRespVO.class));
    }

    @GetMapping("/query")
    @Operation(summary = "获取MBTI测试记录信息")
    public CommonResult<Long> getMbtiTestRecordResultId(String userName,String userPhone) {
        Long id = mbtiTestRecordService.getMbtiTestRecordResultId(userName, userPhone);
        return success(id);
    }
}
