package com.example.email;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:emails.db";

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(URL);
    }

    public static void init() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS emails (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "destinatario TEXT," +
                    "assunto TEXT," +
                    "corpo TEXT," +
                    "estado TEXT," +
                    "data TEXT" +
                    ")";

            stmt.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}