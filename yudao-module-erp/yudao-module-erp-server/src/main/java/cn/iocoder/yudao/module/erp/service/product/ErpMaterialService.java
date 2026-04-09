package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.dto.ErpMaterialDTO;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-08-06 14:00:06
 */
public interface ErpMaterialService {

    void createOrUpdateMaterials(List<ErpMaterialDTO> dtoList);

    void createMaterials(List<ErpMaterialDTO> dtoList);

    void updateMaterials(List<ErpMaterialDTO> dtoList);

    void deleteMaterials(List<String> codeList);

    void disableMaterials(List<String> codeList);
}
