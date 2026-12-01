package com.score.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBUtil {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/score_db"
            + "?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "root123";

    private static final String URL = setting("DB_URL", DEFAULT_URL);
    private static final String USER = setting("DB_USER", DEFAULT_USER);
    private static final String PASSWORD = setting("DB_PASSWORD", DEFAULT_PASSWORD);

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DBUtil() {
    }

    private static String setting(String key, String fallback) {
        String value = System.getenv(key);
        if (value == null || value.trim().isEmpty()) {
            value = System.getProperty(key);
        }
        return (value == null || value.trim().isEmpty()) ? fallback : value.trim();
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
