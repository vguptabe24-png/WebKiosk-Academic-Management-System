package com.webkiosk.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Single shared place to open a JDBC connection.
 * CHANGE the PASSWORD constant below to your own MySQL root password.
 */
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/webkiosk_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL JDBC driver not found. Make sure mysql-connector-j-x.x.x.jar is in WEB-INF/lib.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
