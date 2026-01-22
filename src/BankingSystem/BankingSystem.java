package BankingSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BankingSystem {
    static Scanner sc = new Scanner(System.in);

    public static void registerUser(Connection con) throws SQLException {
        String query = "INSERT INTO user(name, email, pin) VALUES (?, ?, ?)";
        System.out.println("Enter the name: ");
        String name = sc.next();
        System.out.println("Enter the email: ");
        String email = sc.next();
        System.out.println("Enter the pin: ");
        int pin = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setInt(3, pin);

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Registered successfully!");
        } else {
            System.out.println("Registration failed!");
        }
    }


    public static void createAccount(Connection con) throws SQLException {
        String query = "INSERT INTO accounts(name, email, pin) VALUES (?, ?, ?)";
        System.out.println("Enter the name: ");
        String name = sc.next();
        System.out.println("Enter the email: ");
        String email = sc.next();
        System.out.println("Enter the pin: ");
        int pin = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setInt(3, pin);

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Account created successfully!");

            String query1 = "SELECT accountnumber FROM accounts WHERE email = ?";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ps1.setString(1, email);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                System.out.println("Your Account Number: " + rs.getInt("accountnumber"));
            }
        } else {
            System.out.println("Account creation failed!");
        }
    }

 
    public static void loginAccount(Connection con) throws SQLException {
        System.out.println("Enter your email: ");
        String email = sc.next();
        System.out.println("Enter your pin: ");
        int pin = sc.nextInt();

        String query = "SELECT * FROM accounts WHERE email = ? AND pin = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, email);
        ps.setInt(2, pin);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Logged in successfully to your account!");
            System.out.println("Account Number: " + rs.getInt("accountnumber"));
        } else {
            System.out.println("Invalid email or pin!");
        }
    }


    public static void loginUser(Connection con) throws SQLException {
        System.out.println("Enter your email: ");
        String email = sc.next();
        System.out.println("Enter your pin: ");
        int pin = sc.nextInt();

        String query = "SELECT * FROM user WHERE email = ? AND pin = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, email);
        ps.setInt(2, pin);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("User logged in successfully!");

            int choice;
            do {
                System.out.println("\nEnter choice:");
                System.out.println("1. Create Account");
                System.out.println("2. Login to Account");
                System.out.println("3. Logout");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> createAccount(con);
                    case 2 -> loginAccount(con);
                    case 3 -> System.out.println("Thank you for using our service!");
                    default -> System.out.println("Invalid choice!");
                }

            } while (choice != 3);

        } else {
            System.out.println("Invalid email or pin!");
        }
    }

    // Main function
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bankingsystem";
        String username = "root";
        String password = "sriram@14112005";

        try (Connection con = DriverManager.getConnection(url, username, password)) {
            int choice;
            do {
                System.out.println("\nEnter your choice:");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> registerUser(con);
                    case 2 -> loginUser(con);
                    case 3 -> System.out.println("Exiting... Thank you!");
                    default -> System.out.println("Invalid choice!");
                }

            } while (choice != 3);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
