package controller;

import java.util.ArrayList;
import java.util.List;
import model.Currency;

public class CurrencyController {
    private List<Currency> currencies;

    // currency and name
    public CurrencyController() {
        this.currencies = new ArrayList<>();
        this.currencies.add(new Currency("USD", "US Dollar", 1.0));
        this.currencies.add(new Currency("EUR", "Euro", 0.92));
        this.currencies.add(new Currency("CNY", "Chinese Yuan", 7.25));    }

    // convert
    public double convert(double amount, Currency sourceCurrency, Currency targetCurrency) {
        double amountInUsd = amount / sourceCurrency.getRateToUsd();
        return amountInUsd * targetCurrency.getRateToUsd();
    }
    
    // return the list
    public List<Currency> getCurrencies() {
        return currencies;
    }
}