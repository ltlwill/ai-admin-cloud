package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fhs.core.trans.vo.TransPojo;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@TableName("wip_rcard_profile")
public class RcardProfileDo  {

    private static final long serialVersionUID=1L;


    @TableId(value = "rcard_id")
    private Integer rcardId;

    private String rcardNo;

    private Long pcardId;

    private String pcardNo;

    private Long scardId;

    private String scardNo;

    private String routeState;

    private String productState;

    private String rcardState;

    private Integer prevStepId;

    private String prevStepCode;

    private Integer lastStepId;

    private String lastStepCode;

    private Integer nextStepId;

    private String nextStepCode;

    private Integer routeId;

    private String routeCode;

    private Integer locationId;

    private String locationCode;

    private Integer orderId;

    private String orderNo;

    private Integer productId;

    private String productCode;

    private Integer rcardInitQty;

    private Integer rcardQty;

    private String lastEventId;

    private LocalDateTime lastEventTime;

    private String lastEventType;

    private String lastEventCode;

    private Integer lastStepSeq;

    private LocalDateTime lastMoveinTime;

    private LocalDateTime lastMoveoutTime;

    private Integer defectCount;

    private String defectInLine;

    private Integer carrierId;

    private Integer repeatCount;

    private Integer repeatStepSeq;

    private String prevProductState;

    private Integer repeatDefectCount;

    private Integer completed;

    private Integer lastQclotId;

    private String lastPackageId;

    private LocalDateTime createTime;

}
