package cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage;

import cn.hutool.core.collection.CollectionUtil;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rewardpunishmanage.RewardPunishManageDO;
import cn.iocoder.yudao.module.erp.service.rewardpunishmanage.RewardPunishManageService;

@Tag(name = "管理后台 - 奖罚管理")
@RestController
@RequestMapping("/erp/reward-punish-manage")
@Validated
public class RewardPunishManageController {

    @Resource
    private RewardPunishManageService rewardPunishManageService;

    @PostMapping("/create")
    @Operation(summary = "创建奖罚管理")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:create')")
    public CommonResult<Long> createRewardPunishManage(@Valid @RequestBody RewardPunishManageSaveReqVO createReqVO) {
        return success(rewardPunishManageService.createRewardPunishManage(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新奖罚管理")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:update')")
    public CommonResult<Boolean> updateRewardPunishManage(@Valid @RequestBody RewardPunishManageSaveReqVO updateReqVO) {
        rewardPunishManageService.updateRewardPunishManage(updateReqVO);
        return success(true);
    }
    @PutMapping("/update-status")
    @Operation(summary = "更新奖罚管理")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:update')")
    public CommonResult<Boolean> updateRewardPunishManageStatus(@Valid Long id,Integer status) {
        rewardPunishManageService.updateRewardPunishManageStatus(id,status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除奖罚管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:delete')")
    public CommonResult<Boolean> deleteRewardPunishManage(@RequestParam("id") Long id) {
        rewardPunishManageService.deleteRewardPunishManage(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得奖罚管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:query')")
    public CommonResult<RewardPunishManageRespVO> getRewardPunishManage(@RequestParam("id") Long id) {
        RewardPunishManageDO rewardPunishManage = rewardPunishManageService.getRewardPunishManage(id);
        return success(BeanUtils.toBean(rewardPunishManage, RewardPunishManageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得奖罚管理分页")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:query')")
    public CommonResult<PageResult<RewardPunishManageRespVO>> getRewardPunishManagePage(@Valid RewardPunishManagePageReqVO pageReqVO) {
        PageResult<RewardPunishManageDO> pageResult = rewardPunishManageService.getRewardPunishManagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RewardPunishManageRespVO.class));
    }

    @GetMapping("/open/simple-list")
    @Operation(summary = "获得奖罚管理分页")
//    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:query')")
    public CommonResult<List<RewardPunishManageRespVO>> getRewardPunishManageSimpleList(@Valid RewardPunishManagePageReqVO pageReqVO) {
        List<RewardPunishManageDO> list = rewardPunishManageService.getRewardPunishManageSimpleList(pageReqVO);
        return success(BeanUtils.toBean(list, RewardPunishManageRespVO.class));
    }

    @GetMapping("/init-data")
    @Operation(summary = "初始数据")
//    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:query')")
    public CommonResult<Map<String, Object>> getInitData() {
        Map<String, Object> map = rewardPunishManageService.getInitData();
        return success(map);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出奖罚管理 Excel")
    @PreAuthorize("@ss.hasPermission('erp:reward-punish-manage:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRewardPunishManageExcel(@Valid RewardPunishManagePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RewardPunishManageDO> list = rewardPunishManageService.getRewardPunishManagePage(pageReqVO).getList();
        List<RewardPunishManageExcelRespVO> voList = BeanUtils.toBean(list, RewardPunishManageExcelRespVO.class);
        if(CollectionUtil.isNotEmpty(voList)){
            voList.forEach(item -> {
                String str1 = extractPlainText(item.getRewardContent());
                String str2 = extractPlainText(item.getPersonalDeed());
                item.setContent(str1 + (StringUtils.isBlank(str2) ? "" : "\n" + str2));
            });
            voList.sort(Comparator.comparing(RewardPunishManageExcelRespVO::getSortOrder).reversed());
        }
        // 导出 Excel
        ExcelUtils.write(response, "奖罚管理.xls", "数据", RewardPunishManageExcelRespVO.class, voList);
    }

    private String html2Text(String html){
        if(StringUtils.isBlank(html)){
            return "";
        }
        // 先把块级标签换成换行
        html = html.replaceAll("(?i)<br\\s*/?>", "\n")
                .replaceAll("(?i)</p>", "\n")
                .replaceAll("(?i)</div>", "\n");
        return Jsoup.clean(html, Safelist.none());
    }

    private String extractPlainText(String html){
        if(StringUtils.isBlank(html)){
            return "";
        }
        Document document = Jsoup.parse(html);
        String text = document.text();
        return text.replaceAll("\\s+", " ").trim();
    }

}