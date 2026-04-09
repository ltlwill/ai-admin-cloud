package cn.iocoder.yudao.module.erp.convert.chip;


import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipFailRecordResVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpChipFailRecordDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface ChipConvert {

    ChipConvert INSTANCE = Mappers.getMapper(ChipConvert.class);

    default ChipFailRecordResVO convert(ErpChipFailRecordDO erpChipFailRecordDO) {
        ChipFailRecordResVO chipFailRecordResVO = BeanUtils.toBean(erpChipFailRecordDO, ChipFailRecordResVO.class);
        return chipFailRecordResVO;
    }



    default List<ChipFailRecordResVO> convertList(List<ErpChipFailRecordDO> list) {
        return CollectionUtils.convertList(list, erpChipFailRecordDO -> convert(erpChipFailRecordDO));
    }

}
