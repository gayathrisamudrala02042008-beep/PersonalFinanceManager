package com.klu.pfm.report;

import java.util.Map;

public class MonthlyReport implements Reportable {
    private String month;
    private double totalIncome;
    private double totalExpense;
    private double savingsRatio;
    private Map<String, Double> categoryTotals;

    // Constructor
    public MonthlyReport(String month, double totalIncome, double totalExpense, double savingsRatio,
                         Map<String, Double> categoryTotals) {
        this.month = month;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.savingsRatio = savingsRatio;
        this.categoryTotals = categoryTotals;
    }

    // Display report on console
    public void display() {
        System.out.println("===== Monthly Report: " + month + " =====");
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expense: " + totalExpense);
        System.out.println("Savings Ratio: " + savingsRatio);
        System.out.println("Category Totals:");
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    // Generate report (could include saving to CSV later)
    @Override
    public void generateMonthlyReport(String month) throws Exception {
        // For now, simply display the report
        if (!this.month.equals(month)) {
            throw new Exception("No data for the given month");
        }
        display();
    }
}
