/**
 * @author TianLong Liu
 * @date 2025-08-06 14:00:19
 * @description
 */

package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.dto.ErpMaterialDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.utils.MaterialUtils;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-08-06 14:00:19
 */
@Service
public class ErpMaterialServiceImpl implements ErpMaterialService{

    @Resource
    private ErpProductMapper productMapper;

    public void createOrUpdateMaterials(List<ErpMaterialDTO> dtoList){
        if(CollectionUtils.isEmpty(dtoList)){
            throw new RuntimeException("数据为空");
        }
        List<ErpProductDO> doList = BeanUtils.toBean(dtoList, ErpProductDO.class);
        doList.forEach(item -> {
            Long count = productMapper.selectCount(ErpProductDO::getMaterialCode,item.getMaterialCode());
            setOtherInfoFromMaterialLib(item);
            if(count == 0){
                productMapper.insert(item);
            }else{
                productMapper.update(item, new LambdaQueryWrapperX<ErpProductDO>()
                        .eq(ErpProductDO::getMaterialCode,item.getMaterialCode()));
            }
        });
    }
    private void setOtherInfoFromMaterialLib(ErpProductDO productDO){
        if(productDO == null){
            return;
        }
        if(StringUtils.isBlank(productDO.getShellType())){
            productDO.setShellType(MaterialUtils.extractShellTypeFromMaterialName(productDO.getMaterialName()));
        }
        if(productDO.getChipChannels() == null){
            productDO.setChipChannels(MaterialUtils.extractChipChannelsFromMaterialName(productDO.getMaterialName()));
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createMaterials(List<ErpMaterialDTO> dtoList) {
        if(CollectionUtils.isEmpty(dtoList)){
            throw new RuntimeException("数据为空");
        }
        List<ErpProductDO> doList = BeanUtils.toBean(dtoList, ErpProductDO.class);
        productMapper.insertBatch(doList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMaterials(List<ErpMaterialDTO> dtoList) {
        if(CollectionUtils.isEmpty(dtoList)){
            throw new RuntimeException("数据为空");
        }
        List<ErpProductDO> doList = BeanUtils.toBean(dtoList, ErpProductDO.class);
        doList.forEach(material -> {
            productMapper.update(material, new LambdaQueryWrapperX<ErpProductDO>()
                    .eq(ErpProductDO::getMaterialCode, material.getMaterialCode()));
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMaterials(List<String> codeList) {
        if(CollectionUtils.isEmpty(codeList)){
            throw new RuntimeException("数据为空");
        }
        codeList.forEach(code -> productMapper.delete(ErpProductDO::getMaterialCode, code));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disableMaterials(List<String> codeList){
        if(CollectionUtils.isEmpty(codeList)){
            throw new RuntimeException("数据为空");
        }
        codeList.forEach(code -> {
            productMapper.update(ErpProductDO.builder().disableStatus(ErpProductDO.DisableStatus.DISABLED).build(),
                    new LambdaQueryWrapperX<ErpProductDO>()
                            .eq(ErpProductDO::getMaterialCode, code));
        });
    }
}
