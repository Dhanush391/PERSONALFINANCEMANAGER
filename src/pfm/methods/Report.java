package pfm.methods;

public class Report {
private final double totalIncome;
private final double totalExpense;
private final double savingsRatio;


public Report(double totalIncome, double totalExpense, double savingsRatio) {
    this.totalIncome = totalIncome;
    this.totalExpense = totalExpense;
    this.savingsRatio = savingsRatio;
}

public double getTotalIncome() {
    return totalIncome;
}

public double getTotalExpense() {
    return totalExpense;
}

public double getSavingsRatio() {
    return savingsRatio;
}

public void generateReport() {
    System.out.println("\n----- Monthly Report -----");
    System.out.println("Total Income  : " + totalIncome);
    System.out.println("Total Expense : " + totalExpense);
    System.out.println("Savings Ratio : " + savingsRatio);
}


}