package cn.iocoder.yudao.module.erp.service.laserpatentfiles;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles.LaserPatentFilesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 激光专利文件 Service 接口
 *
 * @author 星汉管理员
 */
public interface LaserPatentFilesService {

    /**
     * 创建激光专利文件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLaserPatentFiles(@Valid LaserPatentFilesSaveReqVO createReqVO);

    /**
     * 更新激光专利文件
     *
     * @param updateReqVO 更新信息
     */
    void updateLaserPatentFiles(@Valid LaserPatentFilesSaveReqVO updateReqVO);

    /**
     * 删除激光专利文件
     *
     * @param id 编号
     */
    void deleteLaserPatentFiles(Long id);

    /**
     * 获得激光专利文件
     *
     * @param id 编号
     * @return 激光专利文件
     */
    LaserPatentFilesDO getLaserPatentFiles(Long id);

    /**
     * 获得激光专利文件分页
     *
     * @param pageReqVO 分页查询
     * @return 激光专利文件分页
     */
    PageResult<LaserPatentFilesDO> getLaserPatentFilesPage(LaserPatentFilesPageReqVO pageReqVO);


    /**
     * 上传文件
     *
     * @param file 文件
     */
    void uploadFile(MultipartFile file);

}