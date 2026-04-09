package cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles;

import lombok.extern.slf4j.Slf4j;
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

import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles.LaserPatentFilesDO;
import cn.iocoder.yudao.module.erp.service.laserpatentfiles.LaserPatentFilesService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 激光专利文件")
@RestController
@RequestMapping("/erp/laser-patent-files")
@Validated
@Slf4j
public class LaserPatentFilesController {

    @Resource
    private LaserPatentFilesService laserPatentFilesService;

    @PostMapping("/create")
    @Operation(summary = "创建激光专利文件")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:create')")
    public CommonResult<Long> createLaserPatentFiles(@Valid @RequestBody LaserPatentFilesSaveReqVO createReqVO) {
        return success(laserPatentFilesService.createLaserPatentFiles(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新激光专利文件")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:update')")
    public CommonResult<Boolean> updateLaserPatentFiles(@Valid @RequestBody LaserPatentFilesSaveReqVO updateReqVO) {
        laserPatentFilesService.updateLaserPatentFiles(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除激光专利文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:delete')")
    public CommonResult<Boolean> deleteLaserPatentFiles(@RequestParam("id") Long id) {
        laserPatentFilesService.deleteLaserPatentFiles(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得激光专利文件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:query')")
    public CommonResult<LaserPatentFilesRespVO> getLaserPatentFiles(@RequestParam("id") Long id) {
        LaserPatentFilesDO laserPatentFiles = laserPatentFilesService.getLaserPatentFiles(id);
        return success(BeanUtils.toBean(laserPatentFiles, LaserPatentFilesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得激光专利文件分页")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:query')")
    public CommonResult<PageResult<LaserPatentFilesRespVO>> getLaserPatentFilesPage(@Valid LaserPatentFilesPageReqVO pageReqVO) {
        PageResult<LaserPatentFilesDO> pageResult = laserPatentFilesService.getLaserPatentFilesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LaserPatentFilesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出激光专利文件 Excel")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLaserPatentFilesExcel(@Valid LaserPatentFilesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LaserPatentFilesDO> list = laserPatentFilesService.getLaserPatentFilesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "激光专利文件.xls", "数据", LaserPatentFilesRespVO.class,
                        BeanUtils.toBean(list, LaserPatentFilesRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-files:create')")
    public CommonResult<Boolean> uploadFile(@RequestParam("file") MultipartFile file){
        try {
            laserPatentFilesService.uploadFile(file);
            return success(true);
        } catch (Exception e) {
            log.error("专利文件上传失败: " + e.getMessage());
        }
        return success(false);
    }

}