package com.iamsrahimi.basicqueries;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class sqlQuery {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("Connected to MySQL successfully!");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }


        System.out.println("What do you want to do?\n" +
                "1) Display all products\n" +
                "2) Display all customers\n" +
                "3) Insert Shipper Name\n" +
                "0) Exit\n" +
                "Select an option:");

        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt(); scanner.nextLine();

        switch (option) {
            case 1:
                selectQuery();
                break;

            case 2:
                selectCustomerQuery();
                break;

            case 3:
                insertQuery();
                break;

                default:
                    System.out.println("Invalid option!");
        }

    }

    private static void selectCustomerQuery() {
        String sql = "SELECT * FROM Customers";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    String id = results.getString("CustomerID");
                    String name = results.getString("CompanyName");
                    String contactName = results.getString("ContactName");

                    System.out.println("Customer ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Contact Name: " + contactName);
                    System.out.println("-----------------------\n");
                }
            }

        } catch (SQLException e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }


    public static void selectQuery () {
        String sql = "SELECT * FROM Products";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    int id = results.getInt("ProductID");
                    String name = results.getString("ProductName");
                    double price = results.getDouble("UnitPrice");
                    int stock = results.getInt("UnitsInStock");

                    System.out.println("Product ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Price: " + price);
                    System.out.println("Stock: " + stock);
                    System.out.println("-----------------------\n");
                }
            }

        } catch (SQLException e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void insertQuery() {
        String sql = "INSERT INTO Shippers (CompanyName, Phone) VALUES (?, ?)";
        System.out.println("Please insert shipper Name:.");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();

        System.out.println("Please insert shipper Phone:.");
        String phone = scanner.nextLine();


        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, phone);

            int rowsInserted = statement.executeUpdate();
            System.out.println(rowsInserted + " row(s) inserted.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }

    }
}
