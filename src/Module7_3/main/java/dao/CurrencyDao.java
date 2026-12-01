package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

// fetch the exchange rate for currency abbreviation using jpa
    public double getExchangeRate(String abbreviation) throws Exception {
        EntityManager em = MariaDbJpaConnection.getInstance();
        Currency currency = em.find(Currency.class, abbreviation);

        if (currency != null) {
            return currency.getRate();
        }
        throw new Exception("Currency not found in database: " + abbreviation);
    }

    // Fetches all currencies from the database
    public List<Currency> getAllCurrencies() {
        EntityManager em = MariaDbJpaConnection.getInstance();

        return em.createQuery("SELECT c FROM Currency c", Currency.class).getResultList();
    }

    // save new currency object into the database
    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}