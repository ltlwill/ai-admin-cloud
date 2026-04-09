package cn.iocoder.yudao.module.erp.excel;

import com.alibaba.excel.metadata.Head;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteTableHolder;
import org.apache.poi.ss.usermodel.*;

import java.util.List;

public class ProductionPlanOrderExcelColorHandler implements CellWriteHandler {

    @Override
    public void afterCellDispose(WriteSheetHolder writeSheetHolder, WriteTableHolder writeTableHolder,
                                 List<WriteCellData<?>> cellDataList, Cell cell, Head head, Integer relativeRowIndex, Boolean isHead) {
        if (isHead || cell.getRowIndex() == 0) {
            return;
        }
        Workbook workbook = writeSheetHolder.getSheet().getWorkbook();
        CellStyle newCellStyle = workbook.createCellStyle();
//        cellStyle.cloneStyleFrom(cell.getCellStyle());
        String fieldName = head.getFieldName();
        if("priority".equals(fieldName)){
            String priority = cell.getStringCellValue();
            if("P1".equals(priority)){
                newCellStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
                newCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            }else if("P2".equals(priority)){
                newCellStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
                newCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            }else if("P3".equals(priority)){
                newCellStyle.setFillForegroundColor(IndexedColors.GREEN.getIndex());
                newCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            }
        }
        CellStyle existingStyle = cell.getCellStyle();
        if(existingStyle == null){
            cell.setCellStyle(newCellStyle);
        }else{
            mergeStyles(existingStyle, newCellStyle);
        }
    }

    private void mergeStyles(CellStyle base, CellStyle newStyle) {
        base.setAlignment(newStyle.getAlignment());
        base.setVerticalAlignment(newStyle.getVerticalAlignment());
        base.setBorderTop(newStyle.getBorderTop());
        base.setBorderBottom(newStyle.getBorderBottom());
        base.setBorderLeft(newStyle.getBorderLeft());
        base.setBorderRight(newStyle.getBorderRight());
        base.setFillForegroundColor(newStyle.getFillForegroundColor());
        base.setFillPattern(newStyle.getFillPattern());
    }
}
