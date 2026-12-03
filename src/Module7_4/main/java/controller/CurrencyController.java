package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao;
    private final TransactionDao transdao;

    public CurrencyController() {
        this.currencyDao = new CurrencyDao();
        this.transdao = new TransactionDao();
    }

    // return the list
    public List<Currency> getCurrencies() {
        return currencyDao.getAllCurrencies();
    }

    // convert the amount and stores the transaction in the database
    public double convert(double amount, Currency sourceCurrency, Currency targetCurrency) throws Exception {
        double sourceRate = currencyDao.getExchangeRate(sourceCurrency.getAbbreviation());
        double targetRate = currencyDao.getExchangeRate(targetCurrency.getAbbreviation());

        double amountInUsd = amount * sourceRate;
        double convertedAmount = amountInUsd / targetRate;

        // save the currency exchange transaction to the database
        transdao.persist(new Transaction(amount, sourceCurrency, targetCurrency));

        return convertedAmount;
    }

    // add a new currency to the database
    public void addCurrency(String abbreviation, String name, double rate) {
        Currency newCurrency = new Currency(abbreviation.toUpperCase(), name, rate);
        currencyDao.persist(newCurrency);
    }
}