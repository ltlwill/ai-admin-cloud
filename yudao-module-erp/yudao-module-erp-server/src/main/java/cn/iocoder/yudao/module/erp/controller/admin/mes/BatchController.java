package cn.iocoder.yudao.module.erp.controller.admin.mes;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.PackAgeBatchVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkBomVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.PackageBatch;
import cn.iocoder.yudao.module.erp.service.mes.PackageBatchServiceImpl;
import cn.iocoder.yudao.module.erp.service.mes.WorkOrderBomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;

@Tag(name = "管理后台 -MES入库相关")
@RestController
@RequestMapping("/erp/Batch")
@Validated
@Slf4j
public class BatchController {

    @Resource
    private PackageBatchServiceImpl packageBatchService;

    private static final String DOWNLOAD_PACKAGE_PATH = "packagebatch/package.xlsx";


    @PostMapping("/selectBatch")
    @Operation(summary = "查询仓库信息")
    public CommonResult<List<PackageBatch>> workBom(@RequestBody @Valid PackAgeBatchVO queryVO){
        List<PackageBatch> batches = packageBatchService.selectBatch(queryVO);
        return CommonResult.success(batches);
    }

    @PostMapping("/batch-import")
    @Operation(summary = "仓库信息批量导入")
    public CommonResult<Integer> batchImport(@RequestParam("file") MultipartFile file){
        try{
            Integer integer = this.packageBatchService.batchImport(file);
            return success(integer);
        }catch (Exception e) {
            log.error(e.getMessage());
            return error(503,"导入失败");
        }
    }

    @PostMapping("/batch-update")
    @Operation(summary = "仓库信息批量修改")
    public CommonResult<Integer> batchUpdate(@RequestParam("file") MultipartFile file ,@RequestParam("customerCode")String customerCode){
        Integer update = this.packageBatchService.updateBatch(file, customerCode);
        return success(update);
    }

    @GetMapping("/template")
    @Operation(summary = "下载模板文件")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        InputStream templateIns =  new ClassPathResource(DOWNLOAD_PACKAGE_PATH).getInputStream();
        ExcelUtils.write(response, "仓库导入模板.xlsx", 0,1, templateIns, null);
    }

}
