package cn.iocoder.yudao.module.erp.service.filemanage;

import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * 上传文件管理接口
 * @author TianLong Liu
 * @date 2025-11-03 11:47:10
 */
public interface UploadFileManageService {

    /**
     * 保存上传文件
     * @param file
     * @param type
     * @return
     */
    UploadFileManageRespVO saveUploadFile(MultipartFile file, String type);

    /**
     * 保存上传文件，并指定模块名(如 erp.test，文件将存储在erp/test下，注：.符号将替换为文件系统的目录分隔符，如linux的"/"，windows的"\")
     * @param file
     * @param moduleName
     * @return
     */
    UploadFileManageRespVO saveUploadFileWithModuleName(MultipartFile file, String moduleName);

    /**
     * 物理删除文件
     * @param id
     */
    void physicalDeleteFile(Long id);
}
