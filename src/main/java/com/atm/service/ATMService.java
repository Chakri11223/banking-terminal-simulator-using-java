package com.atm.service;


import com.atm.model.Account;
import com.atm.model.Transaction;
import com.atm.database.AccountDAO;
import com.atm.database.TransactionDAO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ATMService {
    private Map<String, Account> accounts;
    private Account currentAccount;
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;
    private boolean useDatabase;

    public ATMService() {
        this.accounts = new HashMap<>();
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
        this.useDatabase = false; // Set to true to use database
        
        if (useDatabase) {
            initializeDatabase();
        } else {
            initializeSampleAccounts();
        }
    }
    
    private void initializeDatabase() {
        try {
            accountDAO.createTables();
            // Load existing accounts from database
            List<Account> dbAccounts = accountDAO.getAllAccounts();
            for (Account account : dbAccounts) {
                accounts.put(account.getAccountNumber(), account);
            }
            System.out.println("Database initialized successfully!");
        } catch (Exception e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            System.out.println("Falling back to in-memory storage...");
            initializeSampleAccounts();
        }
    }

    private void initializeSampleAccounts() {
        // Initialize with sample accounts
        accounts.put("1234567890", new Account("1234567890", "1234", 5000.0, "Chakri"));
        accounts.put("0987654321", new Account("0987654321", "5678", 3000.0, "Harsha"));
        accounts.put("1122334455", new Account("1122334455", "9999", 7500.0, "Manohar"));
    }

    public boolean authenticate(String accountNumber, String pin) {
        Account account = accounts.get(accountNumber);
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
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.BALANCE_INQUIRY,
                0.0,
                "Balance inquiry"
            );
            currentAccount.addTransaction(transaction);
            return currentAccount.getBalance();
        }
        return 0.0;
    }

    public boolean withdraw(double amount) {
        if (currentAccount != null && currentAccount.withdraw(amount)) {
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.WITHDRAWAL,
                amount,
                "Cash withdrawal"
            );
            currentAccount.addTransaction(transaction);
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (currentAccount != null && currentAccount.deposit(amount)) {
            Transaction transaction = new Transaction(
                currentAccount.getAccountNumber(),
                Transaction.TransactionType.DEPOSIT,
                amount,
                "Cash deposit"
            );
            currentAccount.addTransaction(transaction);
            return true;
        }
        return false;
    }

    public boolean transfer(String targetAccountNumber, double amount) {
        if (currentAccount != null && accounts.containsKey(targetAccountNumber)) {
            Account targetAccount = accounts.get(targetAccountNumber);
            
            if (currentAccount.withdraw(amount) && targetAccount.deposit(amount)) {
                // Create transaction records for both accounts
                Transaction withdrawalTransaction = new Transaction(
                    currentAccount.getAccountNumber(),
                    Transaction.TransactionType.TRANSFER,
                    amount,
                    "Transfer to " + targetAccountNumber
                );
                currentAccount.addTransaction(withdrawalTransaction);

                Transaction depositTransaction = new Transaction(
                    targetAccountNumber,
                    Transaction.TransactionType.TRANSFER,
                    amount,
                    "Transfer from " + currentAccount.getAccountNumber()
                );
                targetAccount.addTransaction(depositTransaction);
                
                return true;
            }
        }
        return false;
    }

    public List<Transaction> getTransactionHistory() {
        if (currentAccount != null) {
            return currentAccount.getTransactions();
        }
        return null;
    }

    public boolean changePin(String newPin) {
        if (currentAccount != null && newPin != null && newPin.length() == 4) {
            currentAccount.setPin(newPin);
            return true;
        }
        return false;
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    public String getAccountHolderName(String accountNumber) {
        Account account = accounts.get(accountNumber);
        return account != null ? account.getAccountHolderName() : null;
    }
    
    // Database operations
    public boolean addAccountToDatabase(Account account) {
        if (useDatabase) {
            boolean success = accountDAO.addAccount(account);
            if (success) {
                accounts.put(account.getAccountNumber(), account);
            }
            return success;
        }
        return false;
    }
    
    public boolean saveTransactionToDatabase(Transaction transaction) {
        if (useDatabase) {
            return transactionDAO.addTransaction(transaction);
        }
        return false;
    }
    
    public List<Transaction> getTransactionsFromDatabase(String accountNumber) {
        if (useDatabase) {
            return transactionDAO.getTransactionsByAccount(accountNumber);
        }
        return null;
    }
    
    public boolean updateAccountBalanceInDatabase(String accountNumber, double newBalance) {
        if (useDatabase) {
            return accountDAO.updateBalance(accountNumber, newBalance);
        }
        return false;
    }
    
    public boolean updateAccountPinInDatabase(String accountNumber, String newPin) {
        if (useDatabase) {
            return accountDAO.updatePin(accountNumber, newPin);
        }
        return false;
    }
    
    public void enableDatabaseMode() {
        this.useDatabase = true;
        initializeDatabase();
    }
    
    public void disableDatabaseMode() {
        this.useDatabase = false;
        accounts.clear();
        initializeSampleAccounts();
    }
    
    public boolean isDatabaseMode() {
        return useDatabase;
    }
    
    // Additional database methods for admin interface
    public List<Account> getAllAccountsFromDatabase() {
        if (useDatabase) {
            return accountDAO.getAllAccounts();
        }
        return null;
    }
    
    public Account getAccountFromDatabase(String accountNumber) {
        if (useDatabase) {
            return accountDAO.getAccount(accountNumber);
        }
        return null;
    }
    
    public boolean deleteAccountFromDatabase(String accountNumber) {
        if (useDatabase) {
            // Note: This method would need to be implemented in AccountDAO
            // For now, we'll just remove from memory
            accounts.remove(accountNumber);
            return true;
        }
        return false;
    }
    
    public List<Transaction> getAllTransactionsFromDatabase() {
        if (useDatabase) {
            return transactionDAO.getAllTransactions();
        }
        return null;
    }
    
    public int getTotalAccountsFromDatabase() {
        if (useDatabase) {
            return transactionDAO.getTotalAccounts();
        }
        return 0;
    }
    
    public double getTotalBalanceFromDatabase() {
        if (useDatabase) {
            return transactionDAO.getTotalBalance();
        }
        return 0.0;
    }
}
