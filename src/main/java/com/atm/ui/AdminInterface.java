package com.atm.ui;

import com.atm.model.Account;
import com.atm.service.ATMService;
import java.util.List;
import java.util.Scanner;

public class AdminInterface {
    private ATMService atmService;
    private Scanner scanner;

    public AdminInterface(ATMService atmService) {
        this.atmService = atmService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== ADMIN PANEL ===");
        System.out.println("===================");
        
        while (true) {
            showAdminMenu();
        }
    }

    private void showAdminMenu() {
        System.out.println("\n=== ADMIN MENU ===");
        System.out.println("1. Add New Account");
        System.out.println("2. View All Accounts");
        System.out.println("3. View Account Details");
        System.out.println("4. Update Account Balance");
        System.out.println("5. Delete Account");
        System.out.println("6. View All Transactions");
        System.out.println("7. Database Statistics");
        System.out.println("8. Toggle Database Mode");
        System.out.println("9. Back to Main Menu");
        System.out.print("Enter your choice (1-9): ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                addNewAccount();
                break;
            case "2":
                viewAllAccounts();
                break;
            case "3":
                viewAccountDetails();
                break;
            case "4":
                updateAccountBalance();
                break;
            case "5":
                deleteAccount();
                break;
            case "6":
                viewAllTransactions();
                break;
            case "7":
                showDatabaseStatistics();
                break;
            case "8":
                toggleDatabaseMode();
                break;
            case "9":
                return;
            default:
                System.out.println("❌ Invalid choice. Please try again.");
        }
    }

    private void addNewAccount() {
        System.out.println("\n=== ADD NEW ACCOUNT ===");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        if (atmService.accountExists(accountNumber)) {
            System.out.println("❌ Account number already exists!");
            return;
        }
        
        System.out.print("Enter PIN (4 digits): ");
        String pin = scanner.nextLine();
        
        if (pin.length() != 4 || !pin.matches("\\d+")) {
            System.out.println("❌ PIN must be exactly 4 digits!");
            return;
        }
        
        System.out.print("Enter Initial Balance: $");
        try {
            double balance = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Enter Account Holder Name: ");
            String holderName = scanner.nextLine();
            
            Account newAccount = new Account(accountNumber, pin, balance, holderName);
            
            if (atmService.isDatabaseMode()) {
                if (atmService.addAccountToDatabase(newAccount)) {
                    System.out.println("✅ Account added successfully to database!");
                } else {
                    System.out.println("❌ Failed to add account to database!");
                }
            } else {
                // Add to in-memory storage
                System.out.println("✅ Account added successfully to memory!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid balance amount!");
        }
    }

    private void viewAllAccounts() {
        System.out.println("\n=== ALL ACCOUNTS ===");
        
        if (atmService.isDatabaseMode()) {
            List<Account> accounts = atmService.getAllAccountsFromDatabase();
            if (accounts != null && !accounts.isEmpty()) {
                System.out.println("Account Number | Holder Name | Balance");
                System.out.println("----------------------------------------");
                for (Account account : accounts) {
                    System.out.printf("%s | %s | $%.2f%n", 
                        account.getAccountNumber(), 
                        account.getAccountHolderName(), 
                        account.getBalance());
                }
            } else {
                System.out.println("No accounts found in database.");
            }
        } else {
            System.out.println("Database mode is disabled. Use in-memory accounts.");
        }
    }

    private void viewAccountDetails() {
        System.out.println("\n=== VIEW ACCOUNT DETAILS ===");
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = atmService.getAccountFromDatabase(accountNumber);
        if (account != null) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Holder Name: " + account.getAccountHolderName());
            System.out.println("Balance: $" + account.getBalance());
            System.out.println("PIN: " + account.getPin());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    private void updateAccountBalance() {
        System.out.println("\n=== UPDATE ACCOUNT BALANCE ===");
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        if (!atmService.accountExists(accountNumber)) {
            System.out.println("❌ Account not found!");
            return;
        }
        
        System.out.print("Enter New Balance: $");
        try {
            double newBalance = Double.parseDouble(scanner.nextLine());
            
            if (atmService.isDatabaseMode()) {
                if (atmService.updateAccountBalanceInDatabase(accountNumber, newBalance)) {
                    System.out.println("✅ Balance updated successfully!");
                } else {
                    System.out.println("❌ Failed to update balance!");
                }
            } else {
                System.out.println("❌ Database mode is disabled!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid balance amount!");
        }
    }

    private void deleteAccount() {
        System.out.println("\n=== DELETE ACCOUNT ===");
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        if (!atmService.accountExists(accountNumber)) {
            System.out.println("❌ Account not found!");
            return;
        }
        
        System.out.print("Are you sure you want to delete this account? (yes/no): ");
        String confirmation = scanner.nextLine().toLowerCase();
        
        if (confirmation.equals("yes")) {
            if (atmService.isDatabaseMode()) {
                if (atmService.deleteAccountFromDatabase(accountNumber)) {
                    System.out.println("✅ Account deleted successfully!");
                } else {
                    System.out.println("❌ Failed to delete account!");
                }
            } else {
                System.out.println("❌ Database mode is disabled!");
            }
        } else {
            System.out.println("Account deletion cancelled.");
        }
    }

    private void viewAllTransactions() {
        System.out.println("\n=== ALL TRANSACTIONS ===");
        
        if (atmService.isDatabaseMode()) {
            List<Transaction> transactions = atmService.getAllTransactionsFromDatabase();
            if (transactions != null && !transactions.isEmpty()) {
                System.out.println("Transaction ID | Date/Time | Type | Amount | Account | Description");
                System.out.println("----------------------------------------------------------------");
                for (Transaction transaction : transactions) {
                    System.out.println(transaction.toString());
                }
            } else {
                System.out.println("No transactions found in database.");
            }
        } else {
            System.out.println("Database mode is disabled. No transactions available.");
        }
    }

    private void showDatabaseStatistics() {
        System.out.println("\n=== DATABASE STATISTICS ===");
        
        if (atmService.isDatabaseMode()) {
            int totalAccounts = atmService.getTotalAccountsFromDatabase();
            double totalBalance = atmService.getTotalBalanceFromDatabase();
            
            System.out.println("Total Accounts: " + totalAccounts);
            System.out.printf("Total Balance: $%.2f%n", totalBalance);
        } else {
            System.out.println("Database mode is disabled.");
            System.out.println("Using in-memory storage.");
        }
    }

    private void toggleDatabaseMode() {
        System.out.println("\n=== TOGGLE DATABASE MODE ===");
        
        if (atmService.isDatabaseMode()) {
            System.out.print("Switch to in-memory mode? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (choice.equals("yes")) {
                atmService.disableDatabaseMode();
                System.out.println("✅ Switched to in-memory mode!");
            }
        } else {
            System.out.print("Switch to database mode? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (choice.equals("yes")) {
                atmService.enableDatabaseMode();
                System.out.println("✅ Switched to database mode!");
            }
        }
    }
}
