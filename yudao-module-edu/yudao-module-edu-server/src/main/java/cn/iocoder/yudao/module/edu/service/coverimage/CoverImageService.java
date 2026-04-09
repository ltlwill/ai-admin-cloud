package cn.iocoder.yudao.module.edu.service.coverimage;

import java.io.IOException;

import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coverimage.CoverImageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.web.multipart.MultipartFile;

/**
 * 封面图 Service 接口
 *
 * @author 星汉管理员
 */
public interface CoverImageService {

    /**
     * 创建封面图
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCoverImage(@Valid CoverImageSaveReqVO createReqVO);

    /**
     * 更新封面图
     *
     * @param updateReqVO 更新信息
     */
    void updateCoverImage(@Valid CoverImageSaveReqVO updateReqVO);

    /**
     * 删除封面图
     *
     * @param id 编号
     */
    void deleteCoverImage(Long id);

    /**
     * 获得封面图
     *
     * @param id 编号
     * @return 封面图
     */
    CoverImageDO getCoverImage(Long id);

    /**
     * 获得封面图分页
     *
     * @param pageReqVO 分页查询
     * @return 封面图分页
     */
    PageResult<CoverImageDO> getCoverImagePage(CoverImagePageReqVO pageReqVO);

    /**
     * 上传封面图
     * @param file
     * @throws IOException
     */
    CoverImageDO uploadFile(MultipartFile file) throws IOException;

}