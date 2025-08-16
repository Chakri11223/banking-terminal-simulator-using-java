# ATM Management System

A comprehensive console-based Java ATM management system that simulates real ATM operations with user authentication, transaction management, and account services.

## Features

### 🔐 Authentication & Security
- Secure PIN-based authentication
- Account number validation
- Session management with automatic logout
- PIN change functionality

### 💰 Banking Operations
- **Balance Inquiry**: Check current account balance
- **Cash Withdrawal**: Withdraw money with balance validation
- **Cash Deposit**: Deposit money to increase balance
- **Money Transfer**: Transfer funds between accounts
- **Transaction History**: View complete transaction records

### 📊 Account Management
- Multiple account support
- Transaction tracking with timestamps
- Account holder information
- Real-time balance updates

## Project Structure

```
ATM/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── atm/
│                   ├── model/
│                   │   ├── Account.java
│                   │   └── Transaction.java
│                   ├── service/
│                   │   └── ATMService.java
│                   ├── ui/
│                   │   └── ATMInterface.java
│                   └── ATMApplication.java
├── pom.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Installation & Running

### Option 1: Using Maven (Recommended)

1. **Clone or download the project**
2. **Navigate to the project directory**
   ```bash
   cd ATM
   ```

3. **Compile and run using Maven**
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="com.atm.ATMApplication"
   ```

### Option 2: Build and Run JAR

1. **Build the project**
   ```bash
   mvn clean package
   ```

2. **Run the JAR file**
   ```bash
   java -jar target/atm-management-system-1.0.0.jar
   ```

### Option 3: Direct Java Compilation

1. **Compile all Java files**
   ```bash
   javac -d target/classes src/main/java/com/atm/**/*.java
   ```

2. **Run the application**
   ```bash
   java -cp target/classes com.atm.ATMApplication
   ```

## Sample Account Credentials

The system comes with pre-configured sample accounts for testing:

| Account Number | PIN | Account Holder | Initial Balance |
|----------------|-----|----------------|-----------------|
| 1234567890     | 1234| Chakri         | $5,000.00       |
| 0987654321     | 5678| Harsha         | $3,000.00       |
| 1122334455     | 9999| Manohar        | $7,500.00       |

## Usage Guide

### 1. Login
- Enter your account number and PIN
- The system validates your credentials
- Upon successful login, you'll see the main menu

### 2. Main Menu Options

**1. Check Balance**
- View your current account balance
- See account details

**2. Withdraw Cash**
- Enter the amount to withdraw
- System validates available balance
- Transaction is recorded

**3. Deposit Cash**
- Enter the amount to deposit
- Balance is updated immediately
- Transaction is recorded

**4. Transfer Money**
- Enter recipient account number
- Enter transfer amount
- System validates both accounts and balance
- Transfer is processed and recorded

**5. Transaction History**
- View all your recent transactions
- See transaction details including timestamps

**6. Change PIN**
- Enter a new 4-digit PIN
- PIN is updated immediately

**7. Logout**
- End your current session
- Return to login screen

**8. Exit**
- Close the application

## Technical Details

### Architecture
- **Model Layer**: `Account` and `Transaction` classes for data representation
- **Service Layer**: `ATMService` for business logic and operations
- **UI Layer**: `ATMInterface` for user interaction and console output

### Key Classes

#### Account.java
- Represents a bank account with account number, PIN, balance, and holder name
- Handles balance operations (withdraw/deposit)
- Maintains transaction history

#### Transaction.java
- Records all ATM transactions with unique IDs
- Includes transaction type, amount, timestamp, and description
- Supports multiple transaction types (WITHDRAWAL, DEPOSIT, BALANCE_INQUIRY, TRANSFER)

#### ATMService.java
- Core business logic for all ATM operations
- Manages account authentication and session
- Handles transaction processing and validation

#### ATMInterface.java
- User interface for console interaction
- Menu-driven navigation
- Input validation and error handling

## Error Handling

The system includes comprehensive error handling for:
- Invalid account numbers or PINs
- Insufficient funds for withdrawals
- Invalid input formats
- Non-existent accounts for transfers
- Invalid PIN formats

## Security Features

- PIN validation for all operations
- Session-based authentication
- Transaction logging for audit trails
- Input sanitization and validation

## Future Enhancements

Potential improvements for the system:
- Database integration for persistent storage
- File-based data storage
- Enhanced security features (encryption, PIN hashing)
- Multiple currency support
- ATM machine status monitoring
- Admin interface for account management
- Receipt generation
- Card blocking functionality

## Contributing

Feel free to contribute to this project by:
- Reporting bugs
- Suggesting new features
- Submitting pull requests
- Improving documentation

## License

This project is open source and available under the MIT License.

---

**Note**: This is a demonstration system for educational purposes. In a real-world scenario, additional security measures, database integration, and proper encryption would be implemented.
