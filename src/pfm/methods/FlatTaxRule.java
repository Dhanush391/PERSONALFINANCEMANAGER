package pfm.methods;

public class FlatTaxRule implements TaxRule {
    // Example: reduce expense by 10% (change to your real rule)
    @Override
    public double applyTax(double amount) {
        return amount * 0.9;
    }
}