package pfm.methods;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;
import java.util.stream.Collectors;

import pfm.exceptions.*;


public class FinanceManager {

    // Read transactions from CSV 
    public static List<Transaction> readTransactions(String file) throws Exception {
        List<Transaction> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 4) continue; 
                String date = data[0].trim();
                String type = data[1].trim();
                String category = data[2].trim();
                double amount = Double.parseDouble(data[3].trim());

                if ("INCOME".equalsIgnoreCase(type)) {
                    list.add(new Income(date, category, amount));
                } else {
                    list.add(new Expense(date, category, amount));
                }
            }
        }
        return list;
    }

    // Group by category and sum amounts (for both incomes and expenses)
    
    public static Map<String, Double> groupByCategory(List<Transaction> list) {
        return list.stream()
                .collect(Collectors.groupingBy(
                        t -> t.category,
                        Collectors.summingDouble(t -> t.amount)
                ));
    }

    // Generate monthly report and check budget (expense after applying tax)
    public static Report generateMonthlyReport(List<Transaction> list, TaxRule taxRule, double budgetLimit)
            throws OverBudgetException {

        double totalIncome = list.stream()
                .filter(t -> "INCOME".equalsIgnoreCase(t.getType()))
                .mapToDouble(t -> t.amount)
                .sum();

        double totalExpense = list.stream()
                .filter(t -> "EXPENSE".equalsIgnoreCase(t.getType()))
                .mapToDouble(t -> t.amount)
                .sum();

        // Apply tax/adjustment to expense if a tax rule is provided
        double adjustedExpense = taxRule == null ? totalExpense : taxRule.applyTax(totalExpense);

        if (adjustedExpense > budgetLimit) {
            throw new OverBudgetException("⚠ Budget Exceeded! Expense (" + adjustedExpense + ") > Budget (" + budgetLimit + ")");
        }

        double savingsRatio = (totalIncome == 0) ? 0.0 : (totalIncome - adjustedExpense) / totalIncome;

        return new Report(totalIncome, adjustedExpense, savingsRatio);
    }

    // Write monthly summary CSV
    public static void writeMonthlySummary(Report report) throws Exception {
        try (FileWriter fw = new FileWriter("monthly_summary.csv")) {
            fw.write("Total Income,Total Expense,Savings Ratio\n");
            fw.write(report.getTotalIncome() + "," + report.getTotalExpense() + "," + report.getSavingsRatio());
        }
    }
}