package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    // the exchange rate for a currency abbreviation
    public double getExchangeRate(String abbreviation) throws SQLException {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT rate FROM CURRENCY WHERE abbreviation = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, abbreviation);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("rate");
                }
            }
        }
        throw new SQLException("Currency not found in database: " + abbreviation);
    }

    // fetches all currencies from the database

    public List<Currency> getAllCurrencies() throws SQLException {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT abbreviation, name, rate FROM CURRENCY";
        List<Currency> currencies = new ArrayList<>();

        try (Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                String abbreviation = rs.getString("abbreviation");
                String name = rs.getString("name");
                double rate = rs.getDouble("rate");
                currencies.add(new Currency(abbreviation, name, rate));
            }
        }
        return currencies;
    }
}