package app;

import java.sql.Connection;

public class TestDatabase {
    public static void main(String[] args) {
        try {
            Connection conn = DatabaseManager.getConnection();
            System.out.println("Connected to PostgreSQL!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}