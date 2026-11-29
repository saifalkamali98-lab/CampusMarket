package com.campusmarket.dao;

import java.sql.Connection;
import java.sql.DriverManager;

/** Opens a connection to the MySQL database. Change USER / PASSWORD to your MySQL login. */
public class DB {

    private static final String URL = "jdbc:mysql://localhost:3306/campus_market_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
