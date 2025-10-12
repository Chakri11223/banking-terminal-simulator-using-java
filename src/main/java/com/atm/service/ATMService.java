package com.atm.service;


import com.atm.model.Account;
import com.atm.model.Transaction;
import com.atm.database.AccountDAO;
import com.atm.database.TransactionDAO;
import java.util.List;

public class ATMService {
    private Account currentAccount;
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;

    public ATMService() {
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
        initializeDatabase();
    }
    
    private void initializeDatabase() {
        try {
            accountDAO.createTables();
        } catch (Exception e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            System.exit(1); // Exit if database fails
        }
    }

    public boolean authenticate(String accountNumber, String pin) {
        Account account = accountDAO.getAccount(accountNumber);
        if (account != null && account.validatePin(pin)) {
            currentAccount = account;
            return true;
        }
        return false;
    }

    public void logout() {
        currentAccount = null;
    }

    public boolean isAuthenticated() {
        return currentAccount != null;
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }

    public double getBalance() {
        if (currentAccount != null) {
            // Get fresh balance from database
            Account freshAccount = accountDAO.getAccount(currentAccount.getAccountNumber());
            if (freshAccount != null) {
                currentAccount = freshAccount;
            }
            
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.BALANCE_INQUIRY,
                0.0,
                "Balance inquiry"
            );
            transactionDAO.addTransaction(transaction);
            return currentAccount.getBalance();
        }
        return 0.0;
    }

    public boolean withdraw(double amount) {
        if (currentAccount != null && currentAccount.withdraw(amount)) {
            // Update balance in database
            accountDAO.updateBalance(currentAccount.getAccountNumber(), currentAccount.getBalance());
            
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.WITHDRAWAL,
                amount,
                "Cash withdrawal"
            );
            transactionDAO.addTransaction(transaction);
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (currentAccount != null && currentAccount.deposit(amount)) {
            // Update balance in database
            accountDAO.updateBalance(currentAccount.getAccountNumber(), currentAccount.getBalance());
            
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.DEPOSIT,
                amount,
                "Cash deposit"
            );
            transactionDAO.addTransaction(transaction);
            return true;
        }
        return false;
    }

    public boolean transfer(String targetAccountNumber, double amount) {
        if (currentAccount != null && accountDAO.accountExists(targetAccountNumber)) {
            Account targetAccount = accountDAO.getAccount(targetAccountNumber);
            
            if (currentAccount.withdraw(amount) && targetAccount.deposit(amount)) {
                // Update both accounts in database
                accountDAO.updateBalance(currentAccount.getAccountNumber(), currentAccount.getBalance());
                accountDAO.updateBalance(targetAccountNumber, targetAccount.getBalance());
                
                // Create transaction records for both accounts
                Transaction withdrawalTransaction = new Transaction(
                    currentAccount.getAccountNumber(),
                    Transaction.TransactionType.TRANSFER,
                    amount,
                    "Transfer to " + targetAccountNumber
                );
                transactionDAO.addTransaction(withdrawalTransaction);

                Transaction depositTransaction = new Transaction(
                    targetAccountNumber,
                    Transaction.TransactionType.TRANSFER,
                    amount,
                    "Transfer from " + currentAccount.getAccountNumber()
                );
                transactionDAO.addTransaction(depositTransaction);
                
                return true;
            }
        }
        return false;
    }

    public List<Transaction> getTransactionHistory() {
        if (currentAccount != null) {
            return transactionDAO.getTransactionsByAccount(currentAccount.getAccountNumber());
        }
        return null;
    }

    public boolean changePin(String newPin) {
        if (currentAccount != null && newPin != null && newPin.length() == 4) {
            currentAccount.setPin(newPin);
            accountDAO.updatePin(currentAccount.getAccountNumber(), newPin);
            return true;
        }
        return false;
    }

    public boolean accountExists(String accountNumber) {
        return accountDAO.accountExists(accountNumber);
    }

    public String getAccountHolderName(String accountNumber) {
        Account account = accountDAO.getAccount(accountNumber);
        return account != null ? account.getAccountHolderName() : null;
    }
    
    // Database operations for admin interface
    public boolean addAccountToDatabase(Account account) {
        return accountDAO.addAccount(account);
    }
    
    public List<Account> getAllAccountsFromDatabase() {
        return accountDAO.getAllAccounts();
    }
    
    public Account getAccountFromDatabase(String accountNumber) {
        return accountDAO.getAccount(accountNumber);
    }
    
    public boolean deleteAccountFromDatabase(String accountNumber) {
        // Note: This method would need to be implemented in AccountDAO
        return false; // Not implemented yet
    }
    
    public List<Transaction> getAllTransactionsFromDatabase() {
        return transactionDAO.getAllTransactions();
    }
    
    public int getTotalAccountsFromDatabase() {
        return transactionDAO.getTotalAccounts();
    }
    
    public double getTotalBalanceFromDatabase() {
        return transactionDAO.getTotalBalance();
    }
    
    public boolean updateAccountBalanceInDatabase(String accountNumber, double newBalance) {
        return accountDAO.updateBalance(accountNumber, newBalance);
    }
}
