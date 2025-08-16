package com.atm.database;

import com.atm.model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    private DatabaseConnection dbConnection;
    
    public TransactionDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    public boolean addTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (transaction_id, account_number, transaction_type, amount, description, timestamp) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, transaction.getTransactionId());
            pstmt.setString(2, transaction.getAccountNumber());
            pstmt.setString(3, transaction.getType().toString());
            pstmt.setDouble(4, transaction.getAmount());
            pstmt.setString(5, transaction.getDescription());
            pstmt.setTimestamp(6, Timestamp.valueOf(transaction.getTimestamp()));
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding transaction: " + e.getMessage());
            return false;
        }
    }
    
    public List<Transaction> getTransactionsByAccount(String accountNumber) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_number = ? ORDER BY timestamp DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getString("account_number"),
                    Transaction.TransactionType.valueOf(rs.getString("transaction_type")),
                    rs.getDouble("amount"),
                    rs.getString("description")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting transactions: " + e.getMessage());
        }
        return transactions;
    }
    
    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY timestamp DESC";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getString("account_number"),
                    Transaction.TransactionType.valueOf(rs.getString("transaction_type")),
                    rs.getDouble("amount"),
                    rs.getString("description")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all transactions: " + e.getMessage());
        }
        return transactions;
    }
    
    public List<Transaction> getTransactionsByDateRange(String accountNumber, String startDate, String endDate) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_number = ? AND DATE(timestamp) BETWEEN ? AND ? ORDER BY timestamp DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, startDate);
            pstmt.setString(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getString("account_number"),
                    Transaction.TransactionType.valueOf(rs.getString("transaction_type")),
                    rs.getDouble("amount"),
                    rs.getString("description")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting transactions by date range: " + e.getMessage());
        }
        return transactions;
    }
    
    public double getTotalBalance() {
        String sql = "SELECT SUM(balance) as total_balance FROM accounts";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("total_balance");
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting total balance: " + e.getMessage());
        }
        return 0.0;
    }
    
    public int getTotalAccounts() {
        String sql = "SELECT COUNT(*) as total_accounts FROM accounts";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total_accounts");
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting total accounts: " + e.getMessage());
        }
        return 0;
    }
}
