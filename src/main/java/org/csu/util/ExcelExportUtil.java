package org.csu.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.csu.pojo.Record;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

public class ExcelExportUtil {

    /**
     * 导出借阅记录到Excel
     */
    public static void exportRecordsToExcel(List<Record> records, HttpServletResponse response, String fileName) throws IOException {
        // 创建工作簿
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("借阅记录");

        // 创建标题行
        Row headerRow = sheet.createRow(0);
        String[] headers = {"序号", "图书名称", "ISBN", "借阅人", "借阅时间", "归还状态", "实际归还时间"};

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // 填充数据
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        int rowNum = 1;

        for (Record record : records) {
            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(rowNum - 1);
            row.createCell(1).setCellValue(record.getRecordBookname());
            row.createCell(2).setCellValue(record.getRecordBookisbn());
            row.createCell(3).setCellValue(record.getRecordBorrower());

            if (record.getRecordBorrowtime() != null) {
                row.createCell(4).setCellValue(sdf.format(record.getRecordBorrowtime()));
            } else {
                row.createCell(4).setCellValue("");
            }

            // 归还状态
            String returnStatus = "未归还";
            if (record.getRecordRemandtime() != null) {
                returnStatus = "已归还";
            }
            row.createCell(5).setCellValue(returnStatus);

            if (record.getRecordRemandtime() != null) {
                row.createCell(6).setCellValue(sdf.format(record.getRecordRemandtime()));
            } else {
                row.createCell(6).setCellValue("");
            }
        }

        // 自动调整列宽
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + fileName);

        // 写入响应流
        workbook.write(response.getOutputStream());
        workbook.close();
    }
}