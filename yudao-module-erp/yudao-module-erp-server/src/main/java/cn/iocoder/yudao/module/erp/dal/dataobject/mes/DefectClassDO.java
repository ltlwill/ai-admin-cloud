package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.sql.Timestamp;


@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("basic_defect_class")
public class DefectClassDO {
    @TableId("defect_class_id")
    private Integer defectClassId;

    private String defectClassCode;

    private String defectClassDesc;

    private Integer defectClassType;

    private String defectClassKind;

    private Integer parentId;

    private String createUser;

    private Timestamp createTime;

    private String modifyUser;

    private Timestamp modifyTime;

}
