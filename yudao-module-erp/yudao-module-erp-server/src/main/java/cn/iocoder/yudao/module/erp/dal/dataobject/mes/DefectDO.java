package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.sql.Timestamp;

/**
 * @author devserver
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("basic_defect")
public class DefectDO {

    @TableId("defect_id")
    private Integer defectId;

    private String defectCode;

    private String defectDesc;

    private Integer defectClassId;

    private String defectClassCode;

    private String defectGrade;

    private String createUser;

    private Timestamp createTime;

    private String modifyUser;

    private Timestamp modifyTime;

}
