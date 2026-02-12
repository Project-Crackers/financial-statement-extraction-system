package com.example.financialextractor.service;

import com.example.financialextractor.model.FinancialRow;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@Service
public class CsvService {

    public byte[] generateCsv(List<FinancialRow> rows) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        // Write header
        writer.println("Particular,Current_Q,Previous_Q,Same_Q_Last_Year,Current_YTD,Previous_YTD");

        for (FinancialRow row : rows) {

            Map<String, String> values = row.getPeriodValues();

            writer.printf("%s,%s,%s,%s,%s,%s%n",
                    row.getParticular(),
                    values.getOrDefault("Current_Q", ""),
                    values.getOrDefault("Previous_Q", ""),
                    values.getOrDefault("Same_Q_Last_Year", ""),
                    values.getOrDefault("Current_YTD", ""),
                    values.getOrDefault("Previous_YTD", "")
            );
        }

        writer.flush();
        return out.toByteArray();
    }
}
