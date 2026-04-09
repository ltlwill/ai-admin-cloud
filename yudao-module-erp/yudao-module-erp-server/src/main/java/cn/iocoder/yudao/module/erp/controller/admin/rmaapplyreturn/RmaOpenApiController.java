/**
 * @author TianLong Liu
 * @date 2026-01-08 16:05:08
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnSaveReqDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaLoginUserDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.RmaApplyReturnPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.RmaApplyReturnRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import cn.iocoder.yudao.module.erp.service.rmaapplyreturn.RmaApplyReturnService;
import cn.iocoder.yudao.module.erp.utils.RmaSecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author TianLong Liu
 * @date 2026-01-08 16:05:08
 **/
@Tag(name = "管理后台 - RMA开放API")
@RestController
@RequestMapping(OpenApiConstant.RMA_OPEN_API_PREFIX+ "/erp/rma")
@Validated
public class RmaOpenApiController {

    @Resource
    private RmaApplyReturnService rmaApplyReturnService;

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public CommonResult<RmaLoginUserDTO> login(@Valid @RequestBody RmaLoginUserDTO loginUserDTO) {
        try {
            RmaLoginUserDTO dto = rmaApplyReturnService.customerLogin(loginUserDTO);
            return success(dto);
        } catch (Exception e) {
            return error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登录")
    public CommonResult<Boolean> logOut() {
        rmaApplyReturnService.customerLogOut();
        return success(true);
    }

    @GetMapping("/get-customer-info")
    @Operation(summary = "获取用户信息")
    public CommonResult<RmaLoginUserDTO> getCustomerInfo() {
        RmaLoginUserDTO dto = rmaApplyReturnService.getCustomerInfo();
        return success(dto);
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA客退申请分页")
    public CommonResult<PageResult<RmaApplyReturnRespVO>> getRmaApplyReturnPage(@Valid RmaApplyReturnPageReqVO pageReqVO) {
        pageReqVO.setCustomerCode(RmaSecurityUtils.getRmaCustomerCode());
        PageResult<RmaApplyReturnDO> pageResult = rmaApplyReturnService.getRmaApplyReturnPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaApplyReturnRespVO.class));
    }

    @PostMapping("/create-or-update")
    @Operation(summary = "创建或更新RMA客退申请")
    public CommonResult<RmaApplyReturnSaveReqDTO> createOrUpdateRmaApplyReturn(@Valid @RequestBody RmaApplyReturnSaveReqDTO reqDTO) {
        RmaApplyReturnSaveReqDTO dto = rmaApplyReturnService.createOrUpdateRmaApplyReturn(reqDTO);
        return success(dto);
    }

    @GetMapping("/get-detail")
    public CommonResult<RmaApplyReturnSaveReqDTO> getRmaApplyReturnDetail(Integer id) {
        RmaApplyReturnSaveReqDTO dto = rmaApplyReturnService.getRmaApplyReturnDetail(id);
        return success(dto);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA客退申请")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRmaApplyReturn(@RequestParam("id") Integer id) {
        rmaApplyReturnService.deleteRmaApplyReturn(id);
        return success(true);
    }

    @PostMapping("/apply")
    @Operation(summary = "RMA客退申请")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RmaApplyReturnSaveReqDTO> applyRmaApplyReturn(@RequestParam("id") Integer id) {
        RmaApplyReturnSaveReqDTO dto = rmaApplyReturnService.applyRmaApplyReturn(id);
        return success(dto);
    }

    @PostMapping("/update-customer-password")
    @Operation(summary = "更新客户密码")
    public CommonResult<Boolean> updateCustomerPassword(@Valid String password) {
        rmaApplyReturnService.updateCustomerPassword(password);
        return success(true);
    }

    @GetMapping("/type-statistics")
    @Operation(summary = "统计RMA客退申请(按类型)")
    public CommonResult<Object> statisticsByReturnType() {
        List<Map<String,Object>> list = rmaApplyReturnService.statisticsByReturnType(RmaSecurityUtils.getRmaCustomerCode());
        return success(list);
    }

    @GetMapping("/order-statistics")
    @Operation(summary = "统计RMA客退申请(按状态)")
    public CommonResult<Object> statisticsByReturnStatus() {
        List<Map<String,Object>> list = rmaApplyReturnService.statisticsByReturnStatus(RmaSecurityUtils.getRmaCustomerCode());
        return success(list);
    }

    @GetMapping("/detail-statistics")
    @Operation(summary = "统计RMA客退申请(按状态)")
    public CommonResult<Object> detailStatisticsByReturnStatus() {
        List<Map<String,Object>> list = rmaApplyReturnService.detailStatisticsByReturnStatus(RmaSecurityUtils.getRmaCustomerCode());
        return success(list);
    }
}
