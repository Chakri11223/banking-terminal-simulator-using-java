package com.atm.ui;

import com.atm.model.Transaction;
import com.atm.service.ATMService;
import com.atm.ui.AdminInterface;
import java.util.List;
import java.util.Scanner;

public class ATMInterface {
    private ATMService atmService;
    private Scanner scanner;

    public ATMInterface() {
        this.atmService = new ATMService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        ATMInterface atmInterface = new ATMInterface();
        atmInterface.start();
    }

    public void start() {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    WELCOME TO BANKING SYSTEM                ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();
        if (!atmService.isAuthenticated()) {
            showLoginMenu();
        } else {
            showMainMenu();
        }
    }

    private void showLoginMenu() {
        try {
            System.out.println("Login");
            System.out.print("Enter Account Number: ");
            String accountNumber = scanner.nextLine();
            
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();
            System.out.println();

            if (atmService.authenticate(accountNumber, pin)) {
                System.out.println("✅ Login successful!");
                System.out.println("Welcome, " + atmService.getCurrentAccount().getAccountHolderName() + "!");
                System.out.println();
                showMainMenu();
            } else {
                System.out.println("❌ Invalid account number or PIN. Please try again.");
                System.out.println();
                showLoginMenu(); // Try login again
            }
        } catch (Exception e) {
            // This will be handled by the main start() method
            throw e;
        }
    }


    private void showMainMenu() {
        while (atmService.isAuthenticated()) {
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Cash");
            System.out.println("3. Deposit Cash");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Change PIN");
            System.out.println("7. Admin Panel");
            System.out.println("8. Logout");
            System.out.println("9. Exit");
            System.out.print("Enter your choice (1-9): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    checkBalance();
                    break;
                case "2":
                    withdrawCash();
                    break;
                case "3":
                    depositCash();
                    break;
                case "4":
                    transferMoney();
                    break;
                case "5":
                    showTransactionHistory();
                    break;
                case "6":
                    changePin();
                    break;
                case "7":
                    showAdminPanel();
                    break;
                case "8":
                    logout();
                    return; // Exit the loop
                case "9":
                    exit();
                    return; // Exit the loop
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void checkBalance() {
        double balance = atmService.getBalance();
        System.out.printf("Current Balance: $%.2f%n", balance);
        System.out.println("Account: " + atmService.getCurrentAccount().getAccountNumber());
        System.out.println("Holder: " + atmService.getCurrentAccount().getAccountHolderName());
    }

    private void withdrawCash() {
        System.out.println("Available amounts: $20, $50, $100, $200, $500, Custom");
        System.out.print("Enter amount to withdraw: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            if (amount <= 0) {
                System.out.println("❌ Invalid amount. Please enter a positive value.");
                return;
            }

            if (atmService.withdraw(amount)) {
                System.out.println("✅ Withdrawal successful!");
                System.out.printf("Amount withdrawn: $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", atmService.getBalance());
            } else {
                System.out.println("❌ Withdrawal failed. Insufficient funds or invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input. Please enter a valid number.");
        }
    }

    private void depositCash() {
        System.out.print("Enter amount to deposit: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            if (amount <= 0) {
                System.out.println("❌ Invalid amount. Please enter a positive value.");
                return;
            }

            if (atmService.deposit(amount)) {
                System.out.println("✅ Deposit successful!");
                System.out.printf("Amount deposited: $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", atmService.getBalance());
            } else {
                System.out.println("❌ Deposit failed. Please try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input. Please enter a valid number.");
        }
    }

    private void transferMoney() {
        System.out.print("Enter recipient account number: ");
        String targetAccount = scanner.nextLine();
        
        if (!atmService.accountExists(targetAccount)) {
            System.out.println("❌ Account not found.");
            return;
        }

        if (targetAccount.equals(atmService.getCurrentAccount().getAccountNumber())) {
            System.out.println("❌ Cannot transfer to your own account.");
            return;
        }

        System.out.print("Enter amount to transfer: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            if (amount <= 0) {
                System.out.println("❌ Invalid amount. Please enter a positive value.");
                return;
            }

            if (atmService.transfer(targetAccount, amount)) {
                System.out.println("✅ Transfer successful!");
                System.out.printf("Amount transferred: $%.2f%n", amount);
                System.out.println("To: " + atmService.getAccountHolderName(targetAccount));
                System.out.printf("New balance: $%.2f%n", atmService.getBalance());
            } else {
                System.out.println("❌ Transfer failed. Insufficient funds or invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input. Please enter a valid number.");
        }
    }

    private void showTransactionHistory() {
        List<Transaction> transactions = atmService.getTransactionHistory();
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Transaction ID | Date/Time | Type | Amount | Account | Description");
            System.out.println("----------------------------------------------------------------");
            for (Transaction transaction : transactions) {
                System.out.println(transaction.toString());
            }
        }
    }

    private void changePin() {
        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine();
        
        if (newPin.length() != 4 || !newPin.matches("\\d+")) {
            System.out.println("❌ PIN must be exactly 4 digits.");
            return;
        }

        if (atmService.changePin(newPin)) {
            System.out.println("✅ PIN changed successfully!");
        } else {
            System.out.println("❌ Failed to change PIN. Please try again.");
        }
    }

    private void showAdminPanel() {
        System.out.print("Enter Admin Password: ");
        String adminPassword = scanner.nextLine();
        
        // Simple admin password check (in real system, this should be more secure)
        if ("admin123".equals(adminPassword)) {
            System.out.println("✅ Admin access granted!");
            AdminInterface adminInterface = new AdminInterface(atmService);
            adminInterface.start();
        } else {
            System.out.println("❌ Invalid admin password!");
        }
    }

    private void logout() {
        atmService.logout();
        System.out.println("✅ Logged out successfully!");
        showLoginMenu(); // Return to login
    }

    private void exit() {
        System.out.println("Thank you for using ATM Management System!");
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
