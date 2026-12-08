package com.example.baitapc12_01.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Đọc từ biến môi trường, nếu không có thì dùng giá trị mặc định
    private static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/baitap");
    private static final String USER = env("DB_USER", "postgres");
    private static final String PASSWORD = env("DB_PASSWORD", "12345");

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Không tìm thấy PostgreSQL driver", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
