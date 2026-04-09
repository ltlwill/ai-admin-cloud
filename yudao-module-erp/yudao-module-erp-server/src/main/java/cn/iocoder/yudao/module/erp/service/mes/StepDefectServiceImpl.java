package cn.iocoder.yudao.module.erp.service.mes;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.DefectMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.StepDefectMapper;
import cn.iocoder.yudao.module.erp.dal.postresql.mes.WorkInProgressProductMapper;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class StepDefectServiceImpl implements StepDefectService{

    @Resource
    private StepDefectMapper stepDefectMapper;

    @Override
    public List<DefectTopVO> SelectDefectTop(MesQueryVO query) {
        if (query.getStartTime() == null && query.getLineCode() == null && query.getOrderNo() == null && query.getProductModel() == null ) {
            query.setStartTime(new Date().getTime());
        }

        List<DefectTopVO> defectTopVOS = this.stepDefectMapper.selectDefectTop(query);
        return defectTopVOS;
    }

    @Override
    public List<WipYieldVO> SelectWipYield(MesQueryVO query) {
        if (query.getStartTime() == null && query.getLineCode() == null && query.getOrderNo() == null && query.getProductModel() == null ) {
            query.setStartTime(new Date().getTime());
        }
        List<WipYieldVO> wipYieldVOS = this.stepDefectMapper.selectWipYield(query);
        return wipYieldVOS;
    }
}
