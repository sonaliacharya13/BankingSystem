import java.sql.*;

public class Bank{

    public void createAccount(String name, int pin) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO accounts(name, pin, balance) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, pin);
            ps.setDouble(3, 0.0);

            ps.executeUpdate();

            System.out.println("Account Created Successfully!");

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }

    public boolean login(int accountNumber, int pin) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM accounts WHERE account_number=? AND pin=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, accountNumber);
            ps.setInt(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                return true;
            } else {
                System.out.println("Invalid Account Number or PIN");
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }

        return false;
    }

    public void deposit(int accountNumber, double amount) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);

            ps.executeUpdate();

            System.out.println("Money Deposited Successfully");

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }

    public void withdraw(int accountNumber, double amount) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE accounts SET balance = balance - ? WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);
            ps.executeUpdate();

            System.out.println("Money Withdrawn Successfully");

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }

    public void checkBalance(int accountNumber) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT balance FROM accounts WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Balance: " + rs.getDouble("balance"));
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
    public void showTransactionHistory(int accountNumber) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM transactions WHERE account_number = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nTransaction History:");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                String type = rs.getString("type");
                double amount = rs.getDouble("amount");
                String dateTime = rs.getString("date_time");

                System.out.println(type + " : " + amount + " at " + dateTime);
            }

            if (!hasData) {
                System.out.println("No transactions found.");
            } 
        }
        catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
    public void transferMoney(int fromAccount, int toAccount, double amount) {

    try {
        Connection con = DBConnection.getConnection();
        String withdrawQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
        PreparedStatement ps1 = con.prepareStatement(withdrawQuery);
        ps1.setDouble(1, amount);
        ps1.setInt(2, fromAccount);
        ps1.executeUpdate();

        String depositQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        PreparedStatement ps2 = con.prepareStatement(depositQuery);
        ps2.setDouble(1, amount);
        ps2.setInt(2, toAccount);
        ps2.executeUpdate();

        String transQuery = "INSERT INTO transactions(account_number, type, amount, date_time) VALUES (?, ?, ?, NOW())";
        PreparedStatement ps3 = con.prepareStatement(transQuery);
        ps3.setInt(1, fromAccount);
        ps3.setString(2, "Transfer Sent");
        ps3.setDouble(3, amount);
        ps3.executeUpdate();

        PreparedStatement ps4 = con.prepareStatement(transQuery);
        ps4.setInt(1, toAccount);
        ps4.setString(2, "Transfer Received");
        ps4.setDouble(3, amount);
        ps4.executeUpdate();

        System.out.println("Money transferred successfully.");

    } catch (SQLException e) {
        System.out.println("SQL Error: " + e.getMessage());
    }
}}