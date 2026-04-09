package cn.iocoder.yudao.framework.excel.core.util;

import com.alibaba.excel.annotation.ExcelProperty;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel模板写入工具类
 * @author TianLong Liu
 * @Date 2025/08/18 09:05:09
 */
public class ExcelTemplateWriter {

    /**
     * 填充数据到模板并返回字节数组
     * @param templateInputStream 模板文件输入流
     * @param dataList 数据列表
     * @param headRowNumber 表头所在行号（从0开始）
     * @param sheetIndex 工作表索引
     * @return 字节数组
     * @throws Exception
     */
    public static byte[] fillDataAsBytes(InputStream templateInputStream,
                                            List<?> dataList,
                                            int headRowNumber,
                                            int sheetIndex) throws Exception{
        Workbook workbook = null;
        ByteArrayOutputStream baos = null;
        try{
            workbook = fillDataAsWorkbook(templateInputStream, dataList, headRowNumber, sheetIndex);
            baos = new ByteArrayOutputStream();
            workbook.write(baos);
        }catch (Exception e){
            throw e;
        }finally {
            if(null != templateInputStream){
                try {
                    templateInputStream.close();
                }catch (IOException e){}
            }
            if(null != workbook){
                try {
                    workbook.close();
                }catch (IOException e){}
            }
            if(null != baos){
                try {
                    baos.close();
                }catch (IOException e){}
            }
        }
        return baos.toByteArray();
    }

    /**
     * 根据Excel模板填写数据
     * 
     * @param templateInputStream 模板文件输入流
     * @param dataList 数据列表
     * @param headRowNumber 表头所在行号（从0开始）
     * @param sheetIndex 工作表索引
     * @return 填充后的Workbook
     */
    public static Workbook fillDataAsWorkbook(InputStream templateInputStream,
                                              List<?> dataList, 
                                              int headRowNumber, 
                                              int sheetIndex) throws Exception {
        Workbook workbook = new XSSFWorkbook(templateInputStream);
        Sheet sheet = workbook.getSheetAt(sheetIndex);
        Map<String, Integer> headerMap = getHeaderMap(sheet, headRowNumber);
        if(dataList != null && !dataList.isEmpty()) {
            int currentRowNum = headRowNumber + 1;
            for (Object data : dataList) {
                Row row = sheet.getRow(currentRowNum);
                if (row == null) {
                    row = sheet.createRow(currentRowNum);
                }
                fillRowData(row, data, headerMap);
                currentRowNum++;
            }
        }
        return workbook;
    }
    
    /**
     * 获取表头映射关系
     * 
     * @param sheet Excel工作表
     * @param headRowNumber 表头行号
     * @return 表头名称到列索引的映射
     */
    private static Map<String, Integer> getHeaderMap(Sheet sheet, int headRowNumber) {
        Map<String, Integer> headerMap = new HashMap<>();
        Row headerRow = sheet.getRow(headRowNumber);
        
        if (headerRow != null) {
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                Cell cell = headerRow.getCell(i);
                if (cell != null) {
                    String headerName = getCellValueAsString(cell);
                    if (headerName != null && !headerName.trim().isEmpty()) {
                        headerMap.put(headerName.trim(), i);
                    }
                }
            }
        }
        
        return headerMap;
    }
    
    /**
     * 填充行数据
     * 
     * @param row 要填充的行
     * @param data 数据对象
     * @param headerMap 表头映射
     */
    private static void fillRowData(Row row, Object data, Map<String, Integer> headerMap) throws Exception {
        Class<?> clazz = data.getClass();
        Field[] fields = clazz.getDeclaredFields();
        
        for (Field field : fields) {
            // 获取ExcelProperty注解
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            if (excelProperty != null && excelProperty.value().length > 0) {
                String headerName = excelProperty.value()[0]; // 取第一个值作为表头名称
                Integer columnIndex = headerMap.get(headerName);
                if (columnIndex != null) {
                    field.setAccessible(true);
                    Object value = field.get(data);
                    Cell cell = row.getCell(columnIndex);
                    if (cell == null) {
                        cell = row.createCell(columnIndex);
                    }
                    setCellValue(cell, value);
                }
            }
        }
    }
    
    /**
     * 获取单元格值作为字符串
     * 
     * @param cell 单元格
     * @return 单元格值字符串
     */
    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
    
    /**
     * 设置单元格值
     * 
     * @param cell 单元格
     * @param value 值
     */
    private static void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
        } else if (value instanceof Date) {
            cell.setCellValue((Date) value);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            cell.setCellValue(value.toString());
        }
    }
    
    /**
     * 简化版方法：直接写入输出流
     * 
     * @param templateInputStream 模板输入流
     * @param outputStream 输出流
     * @param dataList 数据列表
     * @param headRowNumber 表头行号（从0开始）
     */
    public static void fillDataToTemplateAndWrite(InputStream templateInputStream,
                                                  OutputStream outputStream,
                                                  List<?> dataList,
                                                  int headRowNumber) throws Exception {
        Workbook workbook = fillDataAsWorkbook(templateInputStream, dataList, headRowNumber, 0);
        workbook.write(outputStream);
        workbook.close();
    }
}
