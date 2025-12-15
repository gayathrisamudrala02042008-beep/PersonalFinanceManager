package com.klu.pfm.service;

import java.util.ArrayList;
import java.util.List;
import com.klu.pfm.model.Transaction;
import com.klu.pfm.model.Income;
import com.klu.pfm.model.Expense;

public class FinanceService {

    private List<Transaction> transactions = new ArrayList<>();

    // Add sample data only once
    public void addSampleData() {
        if (!transactions.isEmpty()) {
            System.out.println("Sample transactions already added.");
            return;
        }
        transactions.add(new Income("I01", "2024-01-01", 50000, "Salary", "Company"));
        transactions.add(new Expense("E01", "2024-01-02", 1200, "Food", "UPI"));
        transactions.add(new Expense("E02", "2024-01-05", 3000, "Transport", "Cash"));
        System.out.println("Sample transactions added.");
    }

    // Calculate total income
    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Income) total += t.getAmount();
        }
        return total;
    }

    // Calculate total expense
    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Expense) total += t.getAmount();
        }
        return total;
    }

    // Calculate savings ratio
    public double getSavingsRatio() {
        double income = getTotalIncome();
        double expense = getTotalExpense();
        if (income == 0) return 0;
        return (income - expense) / income;
    }

    // Show all transactions
    public void showAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            String extra = t instanceof Income ? ((Income) t).getSource() : ((Expense) t).getPaymentMode();
            System.out.println(t.getType() + " | " + t.getDate() + " | " + t.getCategory() + " | " + t.getAmount() + " | " + extra);
        }
    }
}
