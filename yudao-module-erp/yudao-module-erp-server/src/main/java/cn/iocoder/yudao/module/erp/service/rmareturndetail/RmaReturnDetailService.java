package cn.iocoder.yudao.module.erp.service.rmareturndetail;

import java.io.IOException;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmareturndetail.RmaReturnDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.web.multipart.MultipartFile;

/**
 * RMA客退明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaReturnDetailService {

    /**
     * 创建RMA客退明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRmaReturnDetail(@Valid RmaReturnDetailSaveReqVO createReqVO);

    /**
     * 更新RMA客退明细
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaReturnDetail(@Valid RmaReturnDetailSaveReqVO updateReqVO);

    /**
     * 删除RMA客退明细
     *
     * @param id 编号
     */
    void deleteRmaReturnDetail(Long id);

    /**
     * 获得RMA客退明细
     *
     * @param id 编号
     * @return RMA客退明细
     */
    RmaReturnDetailDO getRmaReturnDetail(Long id);

    /**
     * 获得RMA客退明细分页
     *
     * @param pageReqVO 分页查询
     * @return RMA客退明细分页
     */
    PageResult<RmaReturnDetailDO> getRmaReturnDetailPage(RmaReturnDetailPageReqVO pageReqVO);

    /**
     * 文件上传
     * @param file
     * @throws IOException
     */
    void uploadFile(MultipartFile file,Integer mode) throws IOException;

}