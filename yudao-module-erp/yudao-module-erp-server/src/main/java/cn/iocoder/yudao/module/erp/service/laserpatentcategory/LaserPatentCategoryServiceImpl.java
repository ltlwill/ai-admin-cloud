package cn.iocoder.yudao.module.erp.service.laserpatentcategory;

import cn.iocoder.yudao.module.erp.bzutil.ZhihuiyaPatentCrawler;
import cn.iocoder.yudao.module.erp.bzutil.ZhihuiyaSpider;
import cn.hutool.core.collection.ListUtil;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.LaserPatentFilesRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles.LaserPatentFilesDO;
import cn.iocoder.yudao.module.erp.dal.mysql.laserpatentfiles.LaserPatentFilesMapper;
import com.alibaba.excel.EasyExcel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentcategory.LaserPatentCategoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.laserpatentcategory.LaserPatentCategoryMapper;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 激光专利分类信息 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class LaserPatentCategoryServiceImpl implements LaserPatentCategoryService {

    @Resource
    private LaserPatentCategoryMapper laserPatentCategoryMapper;

    @Resource
    private LaserPatentFilesMapper laserPatentFilesMapper;

    @Override
    public Long createLaserPatentCategory(LaserPatentCategorySaveReqVO createReqVO) {
        // 插入
        LaserPatentCategoryDO laserPatentCategory = BeanUtils.toBean(createReqVO, LaserPatentCategoryDO.class);
        laserPatentCategoryMapper.insert(laserPatentCategory);
        // 返回
        return laserPatentCategory.getId();
    }

    @Override
    public void updateLaserPatentCategory(LaserPatentCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateLaserPatentCategoryExists(updateReqVO.getId());
        // 更新
        LaserPatentCategoryDO updateObj = BeanUtils.toBean(updateReqVO, LaserPatentCategoryDO.class);
        laserPatentCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteLaserPatentCategory(Long id) {
        // 校验存在
        validateLaserPatentCategoryExists(id);
        // 删除
        laserPatentCategoryMapper.deleteById(id);
    }

    private void validateLaserPatentCategoryExists(Long id) {
        if (laserPatentCategoryMapper.selectById(id) == null) {
            throw exception(LASER_PATENT_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public LaserPatentCategoryDO getLaserPatentCategory(Long id) {
        return laserPatentCategoryMapper.selectById(id);
    }

    @Override
    public PageResult<LaserPatentCategoryDO> getLaserPatentCategoryPage(LaserPatentCategoryPageReqVO pageReqVO) {
        return laserPatentCategoryMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<LaserPatentCategoryRespVO> getLaserPatentCategoryVOPage(LaserPatentCategoryPageReqVO pageReqVO){
        PageResult<LaserPatentCategoryDO> pageResult = getLaserPatentCategoryPage(pageReqVO);
        PageResult<LaserPatentCategoryRespVO> voPageResult = BeanUtils.toBean(pageResult, LaserPatentCategoryRespVO.class);
        List<LaserPatentCategoryRespVO> doList = voPageResult.getList();
        if(CollectionUtils.isEmpty(doList)){
            return voPageResult;
        }
        Set<String> noticeNoSet = doList.stream().map(d -> d.getNoticeNo()).collect(Collectors.toSet());
        List<LaserPatentFilesDO> filesDOS = laserPatentFilesMapper.selectList(LaserPatentFilesDO::getNoticeNo,noticeNoSet);
        Map<String,List<LaserPatentFilesDO>> filesMap = Optional.ofNullable(filesDOS).orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.groupingBy(LaserPatentFilesDO::getNoticeNo));
        voPageResult.getList().forEach(d -> {
            List<LaserPatentFilesDO> files = filesMap.get(d.getNoticeNo());
            d.setFiles(BeanUtils.toBean( files, LaserPatentFilesRespVO.class));
        });
        return voPageResult;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadFile(MultipartFile file) throws IOException {
        if(file == null || file.isEmpty()){
            throw new IOException("文件为空");
        }
        List<LaserPatentCategoryExcelVO> details = EasyExcel.read(file.getInputStream())
                .head(LaserPatentCategoryExcelVO.class)
                .headRowNumber(1)
                .sheet()
                .doReadSync();
        if(CollectionUtils.isEmpty(details)){
            return;
        }
        List<LaserPatentCategoryDO> doList = BeanUtils.toBean(details, LaserPatentCategoryDO.class);
        Collections.reverse(doList);
        ListUtil.split(doList,200).forEach(spList -> laserPatentCategoryMapper.insertBatch(spList));
    }

     /**
      * @description: 爬取专利
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/25 9:39
      */
    @Override
    public String patentSpider() throws IOException {
        ZhihuiyaPatentCrawler.patentSpider();
        return "";
    }

}