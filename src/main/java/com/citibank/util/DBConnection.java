package com.citibank.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection createConnection() {
        try {
            String url = System.getenv("JDBC_URL");
            String user = System.getenv("DB_USER");
            String pass = System.getenv("DB_PASSWORD");

            if (url == null || user == null) {
                throw new RuntimeException("Missing DB env vars JDBC_URL / DB_USER / DB_PASSWORD");
            }

            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            throw new RuntimeException("DB connection failed", e);
        }
    }
}
