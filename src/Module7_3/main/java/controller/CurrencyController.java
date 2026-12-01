package controller;

import dao.CurrencyDao;
import entity.Currency;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao;

    public CurrencyController() {
        this.currencyDao = new CurrencyDao();
    }

    // Returns the list of all currencies from the database
    public List<Currency> getCurrencies() {
        return currencyDao.getAllCurrencies();
    }

    public double convert(double amount, Currency sourceCurrency, Currency targetCurrency) throws Exception {
        double sourceRate = currencyDao.getExchangeRate(sourceCurrency.getAbbreviation());
        double targetRate = currencyDao.getExchangeRate(targetCurrency.getAbbreviation());

        double amountInUsd = amount * sourceRate;
        return amountInUsd / targetRate;
    }

    public void addCurrency(String abbreviation, String name, double rate) {
        Currency newCurrency = new Currency(abbreviation.toUpperCase(), name, rate);
        currencyDao.persist(newCurrency);
    }
}