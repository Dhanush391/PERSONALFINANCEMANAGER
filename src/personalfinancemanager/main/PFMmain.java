package personalfinancemanager.main;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import pfm.methods.FinanceManager;
import pfm.methods.FlatTaxRule;
import pfm.methods.*;
import pfm.methods.TaxRule;
import pfm.methods.Transaction;
import pfm.exceptions.OverBudgetException;
import pfm.exceptions.InvalidCurrencyException;

public class PFMmain {


public static void main(String[] args) {

    try (Scanner sc = new Scanner(System.in)) {

        System.out.println("Reading Transactions...");
        List<Transaction> list = FinanceManager.readTransactions("transactions.csv");

        System.out.println("\nCategory-wise Summary:");
        Map<String, Double> byCat = FinanceManager.groupByCategory(list);
        byCat.forEach((k, v) -> System.out.println(k + " : " + v));

        TaxRule taxRule = new FlatTaxRule();

        System.out.print("\nEnter Monthly Budget Limit: ");
        double budget = sc.nextDouble();

        Report report = FinanceManager.generateMonthlyReport(list, taxRule, budget);

        report.generateReport();

        FinanceManager.writeMonthlySummary(report);
        System.out.println("\nmonthly_summary.csv created successfully!");

    } catch (OverBudgetException e) {
        System.out.println(e.getMessage());
    } catch (InvalidCurrencyException e) {
        System.out.println("Invalid Currency: " + e.getMessage());
    } catch (Exception e) {
        System.out.println("Technical Error: " + e.getMessage());
        e.printStackTrace();
    }
}


}