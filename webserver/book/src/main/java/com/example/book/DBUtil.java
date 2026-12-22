package com.example.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    static String url ="jdbc:oracle:thin:@localhost:1521:xe";
    static String user = "system";
    static String password = "1234";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
