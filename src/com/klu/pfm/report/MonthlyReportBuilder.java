package com.klu.pfm.report;

import java.util.Map;

public class MonthlyReportBuilder {
    private String month;
    private double totalIncome;
    private double totalExpense;
    private double savingsRatio;
    private Map<String, Double> categoryTotals;

    public MonthlyReportBuilder setMonth(String month) {
        this.month = month;
        return this;  // returns builder itself for method chaining
    }

    public MonthlyReportBuilder setTotalIncome(double val) {
        this.totalIncome = val;
        return this;
    }

    public MonthlyReportBuilder setTotalExpense(double val) {
        this.totalExpense = val;
        return this;
    }

    public MonthlyReportBuilder setSavingsRatio(double val) {
        this.savingsRatio = val;
        return this;
    }

    public MonthlyReportBuilder setCategoryTotals(Map<String, Double> map) {
        this.categoryTotals = map;
        return this;
    }

    public MonthlyReport build() {
        return new MonthlyReport(month, totalIncome, totalExpense, savingsRatio, categoryTotals);
    }
}
