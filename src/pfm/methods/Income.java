 package pfm.methods;

import pfm.methods.*;

public class Income extends Transaction {
    public Income(String date, String category, double amount) throws InvalidCurrencyException {
        super(date, category, amount);
    }

    @Override
    public String getType() {
        return "INCOME";
    }
}