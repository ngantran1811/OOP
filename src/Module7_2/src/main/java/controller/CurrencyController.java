package controller;

import dao.CurrencyDao;
import entity.Currency;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao;

    public CurrencyController() {
        this.currencyDao = new CurrencyDao();
    }

    // the list of all currencies from the database
    public List<Currency> getCurrencies() throws SQLException {
        return currencyDao.getAllCurrencies();
    }

    // converts an amount between two currencies using exchange rates fetched from the database
    public double convert(double amount, Currency sourceCurrency, Currency targetCurrency) throws SQLException {
        double sourceRate = currencyDao.getExchangeRate(sourceCurrency.getAbbreviation());
        double targetRate = currencyDao.getExchangeRate(targetCurrency.getAbbreviation());

        // Convert source amount to base currency (USD), then to target currency
        double amountInUsd = amount * sourceRate;
        return amountInUsd / targetRate;
    }
}