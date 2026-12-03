package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    //fetch the exchange rate for currency abbreviation
    public double getExchangeRate(String abbreviation) throws Exception {
        EntityManager em = MariaDbJpaConnection.getInstance();
        Currency currency = em.find(Currency.class, abbreviation);

        if (currency != null) {
            return currency.getRateToUsd();
        }
        throw new Exception("Currency not found: " + abbreviation);
    }

    // fetch all currencies from the database
    public List<Currency> getAllCurrencies() {
        EntityManager em = MariaDbJpaConnection.getInstance();
        return em.createQuery("SELECT c FROM Currency c", Currency.class).getResultList();
    }

    // save new object into database
    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}