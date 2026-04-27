package com.poste.virement.entity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DbConnection {
    private final static   String url="jdbc:postgresql://localhost:5432/dbTransfer";
    private final static String username ="postgres";
    private final static String password ="admin";

    private static Connection connection;

    public DbConnection(){
    }

    static {
        try {

            connection = DriverManager.getConnection(url, username, password);
            System.out.println("connected to the database");

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());

        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
