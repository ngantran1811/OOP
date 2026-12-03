package dao;

import entity.*;
import jakarta.persistence.EntityManager;

public class TransactionDao {

    // save new transaction object into the database
    public void persist(Transaction trans) {

        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(trans);
        em.getTransaction().commit();
    }
}