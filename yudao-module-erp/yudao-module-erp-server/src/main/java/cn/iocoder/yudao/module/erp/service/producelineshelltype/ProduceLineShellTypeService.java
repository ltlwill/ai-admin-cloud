package cn.iocoder.yudao.module.erp.service.producelineshelltype;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 产线壳体关系 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProduceLineShellTypeService {

    /**
     * 创建产线壳体关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduceLineShellType(@Valid ProduceLineShellTypeSaveReqVO createReqVO);

    /**
     * 更新产线壳体关系
     *
     * @param updateReqVO 更新信息
     */
    void updateProduceLineShellType(@Valid ProduceLineShellTypeSaveReqVO updateReqVO);

    /**
     * 删除产线壳体关系
     *
     * @param id 编号
     */
    void deleteProduceLineShellType(Long id);

    /**
     * 获得产线壳体关系
     *
     * @param id 编号
     * @return 产线壳体关系
     */
    ProduceLineShellTypeDO getProduceLineShellType(Long id);

    /**
     * 获得产线壳体关系分页
     *
     * @param pageReqVO 分页查询
     * @return 产线壳体关系分页
     */
    PageResult<ProduceLineShellTypeDO> getProduceLineShellTypePage(ProduceLineShellTypePageReqVO pageReqVO);

    void uploadFile(MultipartFile file) throws Exception;

    /**
     * 创建或更新
     * @param shellType
     * @param produceLineId
     */
    void createOrUpdate(String shellType, Long produceLineId);


}