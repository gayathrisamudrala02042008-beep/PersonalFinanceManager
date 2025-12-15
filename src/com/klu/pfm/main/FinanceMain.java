package com.klu.pfm.main;

import java.util.Scanner;
import com.klu.pfm.service.FinanceService;

public class FinanceMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FinanceService service = new FinanceService();

        // ✅ Pre-load sample transactions at startup
        service.addSampleData();
        boolean sampleAdded = true;  // already added

        while (true) {
            System.out.println("\n===== PERSONAL FINANCE MANAGER =====");
            System.out.println("1. Add Sample Transactions");
            System.out.println("2. View Total Income");
            System.out.println("3. View Total Expense");
            System.out.println("4. View Savings Ratio");
            System.out.println("5. View All Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (!sampleAdded) {
                        service.addSampleData();
                        sampleAdded = true;
                    } else {
                        System.out.println("Sample transactions already added.");
                    }
                    break;

                case 2:
                    System.out.println("Total Income: " + service.getTotalIncome());
                    break;

                case 3:
                    System.out.println("Total Expense: " + service.getTotalExpense());
                    break;

                case 4:
                    // Display savings ratio as percentage
                    System.out.println("Savings Ratio: " + String.format("%.2f%%", service.getSavingsRatio() * 100));
                    break;

                case 5:
                    service.showAllTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using Personal Finance Manager!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
