package bank.management.system;

import java.sql.*;

public class Conn {
    Connection connection;
    public Statement statement;

    public Conn() {
        try {
            // Load MySQL JDBC driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankSystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "rahul123"
            );

            statement = connection.createStatement();
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.err.println("Failed to connect to database.");
            e.printStackTrace();
        }
    }
}
