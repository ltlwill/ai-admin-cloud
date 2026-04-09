package cn.iocoder.yudao.module.erp.service.cloudstorage;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage.CloudStorageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 网盘 Service 接口
 *
 * @author 星汉管理员
 */
public interface CloudStorageService {

    /**
     * 创建网盘
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCloudStorage(@Valid CloudStorageSaveReqVO createReqVO);

    /**
     *  创建文件夹
     * @param createReqVO
     * @return
     */
    Long createFolder(@Valid CloudStorageSaveReqVO createReqVO);

    /**
     * 更新网盘
     *
     * @param updateReqVO 更新信息
     */
    void updateCloudStorage(@Valid CloudStorageSaveReqVO updateReqVO);

    /**
     *  更新文件夹
     * @param updateReqVO
     */
    void updateFolder(@Valid CloudStorageSaveReqVO updateReqVO);

    /**
     * 删除网盘
     *
     * @param id 编号
     */
    void deleteCloudStorage(Long id, boolean realDelete);

    /**
     *  批量删除网盘
     * @param ids
     * @param realDelete
     */
    void batchDeleteCloudStorage(List<Long> ids, boolean realDelete);

    /**
     *  递归逻辑删除文件
     * @param id
     */
    void recursiveLogicDeletedFile(Long id);

    /**
     *  递归物理删除文件
     * @param id
     */
    void recursivePhysicalDeleteFile(Long id);


    /**
     *  恢复文件
     * @param id
     */
    void recoverCloudStorage(Long id);

    /**
     *  批量恢复文件
     * @param ids
     */
    void batchRecoverCloudStorage(List<Long> ids);

    /**
     *   递归恢复文件
     * @param id
     */
    void recursiveRecoverFile(Long id);

     /**
     * 清空回收站
     * @param ids
     */
    void clearRecycleBin(List<Long> ids);

    /**
     * 获得网盘
     *
     * @param id 编号
     * @return 网盘
     */
    CloudStorageDO getCloudStorage(Long id);

    /**
     * 获得网盘分页
     *
     * @param pageReqVO 分页查询
     * @return 网盘分页
     */
    PageResult<CloudStorageDO> getCloudStoragePage(CloudStoragePageReqVO pageReqVO);

    /**
     * 上传文件
     * @param file
     * @param reqVO
     * @return
     */
    CloudStorageRespVO uploadFile(MultipartFile file, CloudStorageSaveReqVO reqVO);

}