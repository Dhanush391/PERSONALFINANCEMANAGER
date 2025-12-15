package pfm.methods;

import pfm.exceptions.*;

public abstract class Transaction {
    public final String date;
    public final String category;
    public final double amount;

    public Transaction(String date, String category, double amount) throws InvalidCurrencyException {
        if (amount < 0) throw new InvalidCurrencyException("Amount cannot be negative");
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    public abstract String getType();
}