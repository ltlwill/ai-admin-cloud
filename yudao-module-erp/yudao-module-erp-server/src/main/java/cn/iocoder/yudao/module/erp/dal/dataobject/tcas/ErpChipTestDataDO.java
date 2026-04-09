package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpChipTestDataDO extends BaseDO {

    /**
     * 序列号
     */
    private String rcardNo;
    /**
     * 产品型号
     */
    private String productCode;
    /**
     * 芯片类型
     */
    private String chipType;
    /**
     * 设NA电流
     */
    private String  naCurrent;
    /**
     * 匹配的设电流
     */
    private String matchCurrent;
    /**
     * 设电流稳定时间
     */
    private String stableCurrent;
    /**
     * 功率
     */
    private String power;
    /**
     * 功率PF
     */
    private String powerPF;
    /**
     * 电压
     */
    private String voltage;
    /**
     * 电压PF
     */
    private String voltagePF;
    /**
     * 中心波长
     */
    private String wavelength;
    /**
     * 中心波长PF
     */
    private String wavelengthPF;
    /**
     * FWHM
     */
    private String FWHM;
    /**
     * FWHMPF
     */
    private String FWHMPF;
    /**
     * 斜效率
     */
    private String slopeEfficiency;
    /**
     * 斜效率PF
     */
    private String slopeEfficiencyPF;
    /**
     * 效率
     */
    private String efficiency;
    /**
     * 测试工位
     */
    private String testStation;
    /**
     * 备注
     */
    private String remark;
    /**
     * 功率漂移
     */
    private String  powerDrift;

    /**
     * 波长漂移
     */
    private String wavelengthDrift;

    /**
     * 壳体温度
     */
    private String houseTemperature;
    /**
     * BOOT温度
     */
    private String bootTemperature;
}
