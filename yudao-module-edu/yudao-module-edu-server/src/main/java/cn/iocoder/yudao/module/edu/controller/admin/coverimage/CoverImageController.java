package cn.iocoder.yudao.module.edu.controller.admin.coverimage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coverimage.CoverImageDO;
import cn.iocoder.yudao.module.edu.service.coverimage.CoverImageService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 封面图")
@RestController
@RequestMapping("/edu/cover-image")
@Validated
@Slf4j
public class CoverImageController {

    @Resource
    private CoverImageService coverImageService;

    @PostMapping("/create")
    @Operation(summary = "创建封面图")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:create')")
    public CommonResult<Long> createCoverImage(@Valid @RequestBody CoverImageSaveReqVO createReqVO) {
        return success(coverImageService.createCoverImage(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新封面图")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:update')")
    public CommonResult<Boolean> updateCoverImage(@Valid @RequestBody CoverImageSaveReqVO updateReqVO) {
        coverImageService.updateCoverImage(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除封面图")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('edu:cover-image:delete')")
    public CommonResult<Boolean> deleteCoverImage(@RequestParam("id") Long id) {
        coverImageService.deleteCoverImage(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得封面图")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:query')")
    public CommonResult<CoverImageRespVO> getCoverImage(@RequestParam("id") Long id) {
        CoverImageDO coverImage = coverImageService.getCoverImage(id);
        return success(BeanUtils.toBean(coverImage, CoverImageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得封面图分页")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:query')")
    public CommonResult<PageResult<CoverImageRespVO>> getCoverImagePage(@Valid CoverImagePageReqVO pageReqVO) {
        PageResult<CoverImageDO> pageResult = coverImageService.getCoverImagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CoverImageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出封面图 Excel")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCoverImageExcel(@Valid CoverImagePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CoverImageDO> list = coverImageService.getCoverImagePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "封面图.xls", "数据", CoverImageRespVO.class,
                        BeanUtils.toBean(list, CoverImageRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('edu:cover-image:create')")
    public CommonResult<CoverImageDO> uploadFile(@RequestParam("file") MultipartFile file) throws IOException{
        return success(coverImageService.uploadFile(file));
    }

}