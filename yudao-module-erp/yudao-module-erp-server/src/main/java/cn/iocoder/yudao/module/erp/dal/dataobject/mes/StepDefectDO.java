package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("wip_rcard_step_defect")
public class StepDefectDO implements Serializable {

    private static final long serialVersionUID=1L;

    private Integer rcardId;

    private String rcardNo;

    private Integer stepId;

    private String stepCode;

    private Integer procedureId;

    private String procedureCode;

    private Integer locationId;

    private String locationCode;

    private Integer defectId;

    private Date createTime;

    private Integer defectClassId;

    private String defectCode;

    private String defectClassCode;

    private String defectGrade;

    private Integer lastStepSeq;

    private Integer wrsdId;


}
