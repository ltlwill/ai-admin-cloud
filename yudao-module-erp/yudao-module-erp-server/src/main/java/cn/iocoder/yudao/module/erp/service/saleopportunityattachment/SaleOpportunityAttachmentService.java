package cn.iocoder.yudao.module.erp.service.saleopportunityattachment;

import java.io.IOException;
import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 销售机会附件 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityAttachmentService {

    /**
     * 创建销售机会附件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOpportunityAttachment(@Valid SaleOpportunityAttachmentSaveReqVO createReqVO);

    /**
     * 更新销售机会附件
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunityAttachment(@Valid SaleOpportunityAttachmentSaveReqVO updateReqVO);

    /**
     * 删除销售机会附件
     *
     * @param id 编号
     */
    void deleteSaleOpportunityAttachment(Long id);

    /**
     * 删除销售机会附件(硬删)
     * @param id
     */
    void deleteSaleOpportunityAttachmentById(Long id);

    /**
     * 获得销售机会附件
     *
     * @param id 编号
     * @return 销售机会附件
     */
    SaleOpportunityAttachmentDO getSaleOpportunityAttachment(Long id);

    /**
     * 获得销售机会附件分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会附件分页
     */
    PageResult<SaleOpportunityAttachmentDO> getSaleOpportunityAttachmentPage(SaleOpportunityAttachmentPageReqVO pageReqVO);


    /**
     * 上传文件
     * @param file
     * @return
     * @throws IOException
     */
    SaleOpportunityAttachmentDO uploadFile(MultipartFile file,Long opportunityId,Integer type,Integer rdStage
            ,String tempOpportunityId,String developerId) throws IOException;


}