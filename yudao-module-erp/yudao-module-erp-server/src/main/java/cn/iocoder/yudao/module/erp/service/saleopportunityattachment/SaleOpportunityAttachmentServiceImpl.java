package cn.iocoder.yudao.module.erp.service.saleopportunityattachment;

import cn.iocoder.yudao.framework.common.enums.FileStoreModuleConstants;
import cn.iocoder.yudao.framework.common.util.io.FileUploadUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.framework.web.config.FileStorageConfig;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityattachment.SaleOpportunityAttachmentMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 销售机会附件 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityAttachmentServiceImpl implements SaleOpportunityAttachmentService {

    @Resource
    private FileStorageConfig fsConfig;

    @Resource
    private SaleOpportunityAttachmentMapper saleOpportunityAttachmentMapper;

    @Override
    public Long createSaleOpportunityAttachment(SaleOpportunityAttachmentSaveReqVO createReqVO) {
        // 插入
        SaleOpportunityAttachmentDO saleOpportunityAttachment = BeanUtils.toBean(createReqVO, SaleOpportunityAttachmentDO.class);
        saleOpportunityAttachmentMapper.insert(saleOpportunityAttachment);
        // 返回
        return saleOpportunityAttachment.getId();
    }

    @Override
    public void updateSaleOpportunityAttachment(SaleOpportunityAttachmentSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityAttachmentExists(updateReqVO.getId());
        // 更新
        SaleOpportunityAttachmentDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityAttachmentDO.class);
        saleOpportunityAttachmentMapper.updateById(updateObj);
    }

    @Override
    public void deleteSaleOpportunityAttachment(Long id) {
        // 校验存在
        validateSaleOpportunityAttachmentExists(id);
        // 删除
        saleOpportunityAttachmentMapper.deleteById(id);
    }

    @Override
    public void deleteSaleOpportunityAttachmentById(Long id){
        validateSaleOpportunityAttachmentExists(id);
        saleOpportunityAttachmentMapper.deleteAttachmentById( id);
    }

    private void validateSaleOpportunityAttachmentExists(Long id) {
        if (saleOpportunityAttachmentMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_ATTACHMENT_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityAttachmentDO getSaleOpportunityAttachment(Long id) {
        return saleOpportunityAttachmentMapper.selectById(id);
    }

    @Override
    public PageResult<SaleOpportunityAttachmentDO> getSaleOpportunityAttachmentPage(SaleOpportunityAttachmentPageReqVO pageReqVO) {
        return saleOpportunityAttachmentMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaleOpportunityAttachmentDO uploadFile(MultipartFile file,Long opportunityId,Integer type
            ,Integer rdStage,String tempOpportunityId,String developerId) throws IOException {
        if(file == null || file.isEmpty()){
            throw exception(FILE_IS_NULL);
        }
        SaleOpportunityAttachmentDO soaDao = buildSaleOpportunityAttachmentDO(file,opportunityId,type,rdStage,tempOpportunityId,developerId);
        saleOpportunityAttachmentMapper.insert(soaDao);
        return soaDao;
    }

    private SaleOpportunityAttachmentDO buildSaleOpportunityAttachmentDO(MultipartFile file,Long opportunityId,Integer type
            ,Integer rdStage,String tempOpportunityId,String developerId){
        final String moduleName = FileStoreModuleConstants.ERP_SALE_OPPORTUNITY;
        final String baseDir = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseDir(),"/","\\", File.separator);
        final String baseUrl = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseUrl(),"/",File.separator);
        final String urlCxtPath = FileUploadUtils.removeSuffixIfExists(fsConfig.getUrlContextPath(),"/",File.separator);

        String orgFileName = file.getOriginalFilename();
        String fileExt = FileUploadUtils.getFileExt(orgFileName);
        String newFileName = FileUploadUtils.generateStorageFileName(fileExt);
        String absPath = FileUploadUtils.buildAbsolutePath(baseDir,moduleName,newFileName);
        String ralePath = FileUploadUtils.buildRelativePath(moduleName,newFileName);
        String fileUrl = FileUploadUtils.buildUrl(baseUrl, urlCxtPath, ralePath);

        FileUploadUtils.storeFile(file,absPath);
        return SaleOpportunityAttachmentDO.builder()
                .opportunityId(opportunityId)
                .tempOpportunityId(tempOpportunityId)
                .type(type)
                .rdStage(rdStage)
                .fileName(orgFileName)
                .fileAbsPath(absPath)
                .fileRalePath(ralePath)
                .fileUrl(fileUrl)
                .fileSize(file.getSize())
                .developerId(developerId)
                .build();
    }

}