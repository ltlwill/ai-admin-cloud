package cn.iocoder.yudao.module.erp.service.laserpatentcategory;

import java.io.IOException;
import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentcategory.LaserPatentCategoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 激光专利分类信息 Service 接口
 *
 * @author 星汉管理员
 */
public interface LaserPatentCategoryService {

    /**
     * 创建激光专利分类信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLaserPatentCategory(@Valid LaserPatentCategorySaveReqVO createReqVO);

    /**
     * 更新激光专利分类信息
     *
     * @param updateReqVO 更新信息
     */
    void updateLaserPatentCategory(@Valid LaserPatentCategorySaveReqVO updateReqVO);

    /**
     * 删除激光专利分类信息
     *
     * @param id 编号
     */
    void deleteLaserPatentCategory(Long id);

    /**
     * 获得激光专利分类信息
     *
     * @param id 编号
     * @return 激光专利分类信息
     */
    LaserPatentCategoryDO getLaserPatentCategory(Long id);

    /**
     * 获得激光专利分类信息分页
     *
     * @param pageReqVO 分页查询
     * @return 激光专利分类信息分页
     */
    PageResult<LaserPatentCategoryDO> getLaserPatentCategoryPage(LaserPatentCategoryPageReqVO pageReqVO);

    /**
     *  获取激光专利分类信息分页
     * @param pageReqVO
     * @return
     */
    PageResult<LaserPatentCategoryRespVO> getLaserPatentCategoryVOPage(LaserPatentCategoryPageReqVO pageReqVO);

    /**
     * 文件上传
     * @param file
     * @throws IOException
     */
    void uploadFile(MultipartFile file) throws IOException;


     /**
      * @description: 爬取专利
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/25 9:39
      */
    String patentSpider() throws IOException;
}