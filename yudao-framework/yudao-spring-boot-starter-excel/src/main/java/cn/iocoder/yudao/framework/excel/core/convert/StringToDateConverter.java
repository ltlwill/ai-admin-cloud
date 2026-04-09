package cn.iocoder.yudao.framework.excel.core.convert;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.CellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StringToDateConverter implements Converter<String> {
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy/MM/dd");

    @Override
    public Class<?> supportJavaTypeKey() {
        return String.class; // 源数据类型（字符串）
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
//        return CellDataTypeEnum.DATE; // 目标Excel类型（日期）
        return CellDataTypeEnum.NUMBER; // 目标Excel类型（日期）
    }

    @Override
    public WriteCellData<?> convertToExcelData(String value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws ParseException {
        if (value == null || value.isEmpty()) {
            return new WriteCellData<>("");
        }
        // 将字符串解析为Date对象，Excel会自动识别为日期类型
        Date date = SDF.parse(value);
        return new WriteCellData<>(date);
    }
}