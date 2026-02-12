package com.example.financialextractor.service;

import com.example.financialextractor.model.FinancialRow;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

@Service
public class ExcelService {

    public byte[] generateExcel(List<FinancialRow> rows) throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Financial Report");

        Row header = sheet.createRow(0);

        String[] headers = {
                "Particular",
                "Current_Q",
                "Previous_Q",
                "Same_Q_Last_Year",
                "Current_YTD",
                "Previous_YTD"
        };

        for (int i = 0; i < headers.length; i++) {
            header.createCell(i).setCellValue(headers[i]);
        }

        int rowNum = 1;

        for (FinancialRow row : rows) {

            Row excelRow = sheet.createRow(rowNum++);
            Map<String, String> values = row.getPeriodValues();

            excelRow.createCell(0).setCellValue(row.getParticular());
            excelRow.createCell(1).setCellValue(values.getOrDefault("Current_Q", ""));
            excelRow.createCell(2).setCellValue(values.getOrDefault("Previous_Q", ""));
            excelRow.createCell(3).setCellValue(values.getOrDefault("Same_Q_Last_Year", ""));
            excelRow.createCell(4).setCellValue(values.getOrDefault("Current_YTD", ""));
            excelRow.createCell(5).setCellValue(values.getOrDefault("Previous_YTD", ""));
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return out.toByteArray();
    }
}
