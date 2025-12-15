package com.klu.pfm.model;

public class Expense extends Transaction {

    private String paymentMode;

    public Expense() {
        super();
    }

    public Expense(String id, String date, double amount, String category, String paymentMode) {
        super(id, date, amount, category);
        this.paymentMode = paymentMode;
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}