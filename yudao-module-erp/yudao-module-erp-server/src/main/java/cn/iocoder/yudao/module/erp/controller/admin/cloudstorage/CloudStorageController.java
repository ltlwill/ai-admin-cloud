package cn.iocoder.yudao.module.erp.controller.admin.cloudstorage;

import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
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

import cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage.CloudStorageDO;
import cn.iocoder.yudao.module.erp.service.cloudstorage.CloudStorageService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 文件空间")
@RestController
@RequestMapping("/erp/cloud-storage")
@Validated
public class CloudStorageController {

    @Resource
    private CloudStorageService cloudStorageService;

    @PostMapping("/create")
    @Operation(summary = "创建文件")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:create')")
    public CommonResult<Long> createCloudStorage(@Valid @RequestBody CloudStorageSaveReqVO createReqVO) {
        return success(cloudStorageService.createCloudStorage(createReqVO));
    }

    @PostMapping("/create-folder")
    @Operation(summary = "创建文件夹")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:create')")
    public CommonResult<Long> createFolder(@Valid @RequestBody CloudStorageSaveReqVO createReqVO) {
        return success(cloudStorageService.createFolder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新文件")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:update')")
    public CommonResult<Boolean> updateCloudStorage(@Valid @RequestBody CloudStorageSaveReqVO updateReqVO) {
        cloudStorageService.updateCloudStorage(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-folder")
    @Operation(summary = "更新文件夹")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:update')")
    public CommonResult<Boolean> updateFolder(@Valid @RequestBody CloudStorageSaveReqVO updateReqVO) {
        cloudStorageService.updateCloudStorage(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:delete')")
    public CommonResult<Boolean> deleteCloudStorage(@RequestParam("id") Long id, @RequestParam("realDelete") boolean realDelete) {
        cloudStorageService.deleteCloudStorage(id, realDelete);
        return success(true);
    }

    @PutMapping("/batch-delete")
    @Operation(summary = "批量删除文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:delete')")
    public CommonResult<Boolean> batchDeleteCloudStorage(@RequestBody List<Long> ids, @RequestParam("realDelete") boolean realDelete) {
        cloudStorageService.batchDeleteCloudStorage(ids, realDelete);
        return success(true);
    }

    @PutMapping("/recover")
    @Operation(summary = "恢复文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:update')")
    public CommonResult<Boolean> recoverCloudStorage(@RequestParam("id") Long id) {
        cloudStorageService.recoverCloudStorage(id);
        return success(true);
    }

    @PutMapping("/batch-recover")
    @Operation(summary = "批量恢复文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:update')")
    public CommonResult<Boolean> batchRecoverCloudStorage(@RequestBody List<Long> ids) {
        cloudStorageService.batchRecoverCloudStorage(ids);
        return success(true);
    }

    @PutMapping("/clear-recycle-bin")
    @Operation(summary = "清空回收站")
    @Parameter(name = "ids", description = "文件编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:delete')")
    public CommonResult<Boolean> clearRecycleBin(@RequestBody List<Long> ids) {
        cloudStorageService.clearRecycleBin(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得网盘")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:query')")
    public CommonResult<CloudStorageRespVO> getCloudStorage(@RequestParam("id") Long id) {
        CloudStorageDO cloudStorage = cloudStorageService.getCloudStorage(id);
        return success(BeanUtils.toBean(cloudStorage, CloudStorageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得文件分页")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:query')")
    public CommonResult<PageResult<CloudStorageRespVO>> getCloudStoragePage(@Valid CloudStoragePageReqVO pageReqVO) {
        PageResult<CloudStorageDO> pageResult = cloudStorageService.getCloudStoragePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CloudStorageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出文件 Excel")
    @PreAuthorize("@ss.hasPermission('erp:cloud-storage:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCloudStorageExcel(@Valid CloudStoragePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CloudStorageDO> list = cloudStorageService.getCloudStoragePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "网盘.xls", "数据", CloudStorageRespVO.class,
                        BeanUtils.toBean(list, CloudStorageRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    public CommonResult<CloudStorageRespVO> uploadFile(MultipartFile file, CloudStorageSaveReqVO reqVO) {
        CloudStorageRespVO vo = cloudStorageService.uploadFile(file, reqVO);
        return CommonResult.success(vo);
    }

}