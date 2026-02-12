package com.example.financialextractor.service;

import com.example.financialextractor.model.FinancialRow;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class FinancialParserService {

    public List<FinancialRow> parseFinancialData(String ocrText) {

        List<FinancialRow> extractedRows = new ArrayList<>();

        if (ocrText == null || ocrText.isEmpty()) {
            return extractedRows;
        }

        String[] lines = ocrText.split("\\r?\\n");

        for (String line : lines) {

            if (line.trim().isEmpty()) continue;

            List<String> numbers = extractNumbers(line);

            if (!numbers.isEmpty()) {

                String particular = extractParticular(line);

                if (isValidFinancialLine(particular, numbers)) {


                    Map<String, String> periodValues = mapPeriods(numbers);

                    extractedRows.add(
                            new FinancialRow(particular, periodValues)
                    );
                }
            }
        }

        return removeDuplicates(extractedRows);
    }

    // =========================================
    // Extract numeric values from a line
    // =========================================
    private List<String> extractNumbers(String text) {

        List<String> numbers = new ArrayList<>();

        Pattern pattern = Pattern.compile("-?\\(?\\d{1,3}(?:,\\d{3})*(?:\\.\\d+)?\\)?");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String number = matcher.group();
            number = number.replace(",", "");
            numbers.add(number);
        }

        return numbers;
    }

    // =========================================
    // Extract text before first number as particular
    // =========================================
    private String extractParticular(String line) {

        Pattern pattern = Pattern.compile("^(.*?)(?=-?\\(?\\d)");
        Matcher matcher = pattern.matcher(line);

        if (matcher.find()) {
            return matcher.group(1).replaceAll("[|_]+", "").trim();
        }

        return null;
    }

    // =========================================
    // Smart Period Mapping (Professional Logic)
    // =========================================
    private Map<String, String> mapPeriods(List<String> numbers) {

        Map<String, String> periodValues = new LinkedHashMap<>();

        List<String> periods = generateSmartPeriods(numbers.size());

        for (int i = 0; i < numbers.size(); i++) {
            periodValues.put(periods.get(i), numbers.get(i));
        }

        return periodValues;
    }

    // =========================================
    // Intelligent Period Naming
    // =========================================
    private List<String> generateSmartPeriods(int count) {

        List<String> periods = new ArrayList<>();

        if (count == 5) {
            periods.add("Current_Q");
            periods.add("Previous_Q");
            periods.add("Same_Q_Last_Year");
            periods.add("Current_YTD");
            periods.add("Previous_YTD");
        }
        else if (count == 4) {
            periods.add("Current_Q");
            periods.add("Previous_Q");
            periods.add("Current_YTD");
            periods.add("Previous_YTD");
        }
        else if (count == 3) {
            periods.add("Current_Period");
            periods.add("Previous_Period");
            periods.add("Year_To_Date");
        }
        else if (count == 2) {
            periods.add("Current_Year");
            periods.add("Previous_Year");
        }
        else {
            for (int i = 1; i <= count; i++) {
                periods.add("Period_" + i);
            }
        }

        return periods;
    }

    // =========================================
    // Remove duplicate financial rows
    // =========================================
    private List<FinancialRow> removeDuplicates(List<FinancialRow> rows) {

        Map<String, FinancialRow> uniqueMap = new LinkedHashMap<>();

        for (FinancialRow row : rows) {
            if (!uniqueMap.containsKey(row.getParticular())) {
                uniqueMap.put(row.getParticular(), row);
            }
        }

        return new ArrayList<>(uniqueMap.values());
    }
    
    private boolean isValidFinancialLine(String particular, List<String> numbers) {

        if (particular == null || particular.length() < 5)
            return false;

        // Ignore header words
        String lower = particular.toLowerCase();

        if (lower.contains("regd.office") ||
            lower.contains("cin") ||
            lower.contains("particulars") ||
            lower.contains("note") ||
            lower.contains("statement") ||
            lower.contains("assets") ||
            lower.contains("liabilities") ||
            lower.contains("cash flows"))
            return false;

        // Financial rows usually have at least 2 numbers
        if (numbers.size() < 2)
            return false;

        return true;
    }

}
