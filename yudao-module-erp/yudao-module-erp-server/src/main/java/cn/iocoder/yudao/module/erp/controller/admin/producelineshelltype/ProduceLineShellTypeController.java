package cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype;

import cn.iocoder.yudao.module.erp.controller.admin.employee.vo.EmployeeRespVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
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

import java.io.InputStream;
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

import cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import cn.iocoder.yudao.module.erp.service.producelineshelltype.ProduceLineShellTypeService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 产线壳体关系")
@RestController
@RequestMapping("/erp/produce-line-shell-type")
@Validated
@Slf4j
public class ProduceLineShellTypeController {

    private static final String DOWNLOAD_TEMPLATE_PATH = "schedule/produce-line-shell-template.xlsx";

    @Resource
    private ProduceLineShellTypeService produceLineShellTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建产线壳体关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:create')")
    public CommonResult<Long> createProduceLineShellType(@Valid @RequestBody ProduceLineShellTypeSaveReqVO createReqVO) {
        return success(produceLineShellTypeService.createProduceLineShellType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产线壳体关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:update')")
    public CommonResult<Boolean> updateProduceLineShellType(@Valid @RequestBody ProduceLineShellTypeSaveReqVO updateReqVO) {
        produceLineShellTypeService.updateProduceLineShellType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产线壳体关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:delete')")
    public CommonResult<Boolean> deleteProduceLineShellType(@RequestParam("id") Long id) {
        produceLineShellTypeService.deleteProduceLineShellType(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产线壳体关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:query')")
    public CommonResult<ProduceLineShellTypeRespVO> getProduceLineShellType(@RequestParam("id") Long id) {
        ProduceLineShellTypeDO produceLineShellType = produceLineShellTypeService.getProduceLineShellType(id);
        return success(BeanUtils.toBean(produceLineShellType, ProduceLineShellTypeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产线壳体关系分页")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:query')")
    public CommonResult<PageResult<ProduceLineShellTypeRespVO>> getProduceLineShellTypePage(@Valid ProduceLineShellTypePageReqVO pageReqVO) {
        PageResult<ProduceLineShellTypeDO> pageResult = produceLineShellTypeService.getProduceLineShellTypePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProduceLineShellTypeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产线壳体关系 Excel")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProduceLineShellTypeExcel(@Valid ProduceLineShellTypePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProduceLineShellTypeDO> list = produceLineShellTypeService.getProduceLineShellTypePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产线壳体关系.xls", "数据", ProduceLineShellTypeRespVO.class,
                        BeanUtils.toBean(list, ProduceLineShellTypeRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-shell-type:create')")
    public CommonResult<Boolean> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return success(false);
        }
        try {
            produceLineShellTypeService.uploadFile(file);
            return success(true);
        } catch (Exception e) {
            log.error("文件上传失败: " + e.getMessage());
        }
        return success(false);
    }

    @GetMapping("/download-template")
    @Operation(summary = "下载模板文件")
    public void downloadTemplate(HttpServletResponse response) throws IOException{
        InputStream templateIns =  new ClassPathResource(DOWNLOAD_TEMPLATE_PATH).getInputStream();
        ExcelUtils.write(response, "壳体产线导入模板.xlsx", 0,1, templateIns, null);
    }

}