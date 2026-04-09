/**
 * @author TianLong Liu
 * @date 2025-11-03 11:39:19
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.filemanage;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
import cn.iocoder.yudao.module.erp.service.filemanage.UploadFileManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author TianLong Liu
 * @date 2025-11-03 11:39:19
 */

@Tag(name = "文件管理 - 上传文件")
@RestController
@RequestMapping("/erp/file")
@Validated
@Slf4j
public class FileManageController {

    @Resource
    private UploadFileManageService uploadFileManageService;

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    public CommonResult<UploadFileManageRespVO> uploadFile(MultipartFile file, String type) {
        try {
            UploadFileManageRespVO vo = uploadFileManageService.saveUploadFile(file, type);
            return CommonResult.success(vo);
        } catch (Exception e) {
            throw new RuntimeException("文件上传失败: " + e.getMessage());
        }
    }
}
