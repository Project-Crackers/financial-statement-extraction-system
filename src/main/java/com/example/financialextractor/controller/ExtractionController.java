package com.example.financialextractor.controller;

import com.example.financialextractor.model.FinancialRow;
import com.example.financialextractor.service.CsvService;
import com.example.financialextractor.service.ExcelService;
import com.example.financialextractor.service.FinancialParserService;
import com.example.financialextractor.service.OcrService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class ExtractionController {

	@Autowired
	private OcrService ocrService;

	@Autowired
	private FinancialParserService parserService;

	@Autowired
	private CsvService csvService;

	@Autowired
	private ExcelService excelService;

	@PostMapping("/extract")
	public ResponseEntity<?> extractFinancialData(@RequestParam("file") MultipartFile file) {

		try {

			String ocrText = ocrService.extractTextFromScannedPdf(file);

			List<FinancialRow> data = parserService.parseFinancialData(ocrText);

			System.out.println("===== OCR TEXT START =====");
			System.out.println(ocrText);
			System.out.println("===== OCR TEXT END =====");

			String[] debugLines = ocrText.split("\\r?\\n");

			System.out.println("===== HEADER DEBUG START =====");

			for (int i = 0; i < Math.min(80, debugLines.length); i++) {
				System.out.println(i + " : " + debugLines[i]);
			}

			System.out.println("===== HEADER DEBUG END =====");

			return ResponseEntity.ok(data);

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

	@PostMapping("/extract/csv")
	public ResponseEntity<byte[]> extractAndDownloadCsv(@RequestParam("file") MultipartFile file) {

		try {

			String ocrText = ocrService.extractTextFromScannedPdf(file);
			List<FinancialRow> data = parserService.parseFinancialData(ocrText);

			byte[] csvData = csvService.generateCsv(data);

			return ResponseEntity.ok().header("Content-Disposition", "attachment; filename=financial_report.csv")
					.header("Content-Type", "text/csv").body(csvData);

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(("Error: " + e.getMessage()).getBytes());
		}
	}

	@PostMapping("/extract/excel")
	public ResponseEntity<byte[]> extractAndDownloadExcel(@RequestParam("file") MultipartFile file) {

		try {

			String ocrText = ocrService.extractTextFromScannedPdf(file);
			List<FinancialRow> data = parserService.parseFinancialData(ocrText);

			byte[] excelData = excelService.generateExcel(data);

			return ResponseEntity.ok().header("Content-Disposition", "attachment; filename=financial_report.xlsx")
					.header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
					.body(excelData);

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(("Error: " + e.getMessage()).getBytes());
		}
	}

}
