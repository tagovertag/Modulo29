package br.com.cris.dao.generic.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/exercicio_mod29_teste";

    private static final String USER = "postgres";

    private static final String PASSWORD =
        System.getenv("DB_PASSWORD");

    private ConnectionFactory() {
    }

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }
}