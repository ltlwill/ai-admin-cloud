package cn.iocoder.yudao.module.erp.dal.mysql.tcas;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipRateReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpChipFailRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * pc1与pc3芯片死亡记录 Mapper
 *
 * @author 蒋文艺
 */
@Mapper
public interface ErpChipFailRecordMapper extends BaseMapperX<ErpChipFailRecordDO> {

    default PageResult<ErpChipFailRecordDO> selectPage(ChipRateReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpChipFailRecordDO>()
                .likeIfPresent(ErpChipFailRecordDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ErpChipFailRecordDO::getOrderNo, reqVO.getOrderNo())
                .betweenIfPresent(ErpChipFailRecordDO::getWorkTime, reqVO.getStartTime(),reqVO.getEndTime())
                .orderByDesc(ErpChipFailRecordDO::getId));
    }
    List<ErpChipFailRecordDO> selectChipFailRecordList(ChipRateReqVO chipRateReqVO);


    List<ErpChipFailRecordDO> selectChipFailRecordPage(ChipRateReqVO chipRateReqVO);

    List<ErpChipFailRecordDO> selectChipFailRecordPageCount(ChipRateReqVO chipRateReqVO);

    void deleteByWorkDay(@Param("workDay") String workDay);
}