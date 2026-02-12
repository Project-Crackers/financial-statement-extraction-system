package com.example.financialextractor.model;

import java.util.Map;

public class FinancialRow {

    private String particular;
    private Map<String, String> periodValues;

    public FinancialRow(String particular, Map<String, String> periodValues) {
        this.particular = particular;
        this.periodValues = periodValues;
    }

    public String getParticular() {
        return particular;
    }

    public Map<String, String> getPeriodValues() {
        return periodValues;
    }
}
