# Database Setup Guide for ATM Management System

This guide explains how to set up MySQL database integration for the ATM Management System.

## Prerequisites

1. **MySQL Server** (version 5.7 or higher)
2. **MySQL JDBC Driver** (included in pom.xml)
3. **Java 11 or higher**
4. **Maven** (for dependency management)

## Database Setup

### 1. Install MySQL Server

#### Windows:
- Download MySQL Installer from https://dev.mysql.com/downloads/installer/
- Run the installer and follow the setup wizard
- Remember the root password you set

#### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install mysql-server
sudo mysql_secure_installation
```

#### macOS:
```bash
brew install mysql
brew services start mysql
```

### 2. Create Database and Tables

1. **Start MySQL service**
2. **Connect to MySQL:**
   ```bash
   mysql -u root -p
   ```

3. **Run the setup script:**
   ```sql
   source database_setup.sql;
   ```

   Or copy and paste the contents of `database_setup.sql` directly into MySQL.

### 3. Verify Setup

After running the setup script, you should see:
- Database `atm_db` created
- Tables `accounts` and `transactions` created
- Sample accounts inserted
- Indexes created for performance

## Configuration

### Database Connection Settings

Edit `src/main/java/com/atm/database/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/atm_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_mysql_password";
```

### Enable Database Mode

In `src/main/java/com/atm/service/ATMService.java`, change:

```java
private boolean useDatabase = false; // Change to true
```

## Features

### Database Operations

1. **Account Management:**
   - Add new accounts
   - Update account balances
   - Delete accounts
   - View all accounts

2. **Transaction Tracking:**
   - Store all transactions permanently
   - View transaction history
   - Date range filtering
   - Transaction statistics

3. **Admin Panel:**
   - Access via main menu (option 7)
   - Admin password: `admin123`
   - Full account management
   - Database statistics

### Admin Panel Features

1. **Add New Account**
   - Create accounts with custom details
   - Automatic validation

2. **View All Accounts**
   - List all accounts in database
   - Account details and balances

3. **Update Account Balance**
   - Modify account balances
   - Real-time updates

4. **Delete Account**
   - Remove accounts from database
   - Confirmation required

5. **View All Transactions**
   - Complete transaction history
   - Detailed transaction information

6. **Database Statistics**
   - Total accounts count
   - Total balance across all accounts

7. **Toggle Database Mode**
   - Switch between database and in-memory storage
   - Useful for testing

## Usage Examples

### Running with Database

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Run the application:**
   ```bash
   java -cp target/classes com.atm.ATMApplication
   ```

3. **Access admin panel:**
   - Login with any account
   - Select option 7 (Admin Panel)
   - Enter password: `admin123`

### Sample Admin Operations

```bash
# Add new account
Account Number: 5555666677
PIN: 1234
Balance: 10000
Holder Name: Alice Johnson

# View all accounts
# Update balance
# View transactions
```

## Troubleshooting

### Common Issues

1. **Connection Failed:**
   - Check MySQL service is running
   - Verify connection settings
   - Ensure database exists

2. **Driver Not Found:**
   - Run `mvn clean compile` to download dependencies
   - Check MySQL JDBC driver in pom.xml

3. **Permission Denied:**
   - Verify MySQL user permissions
   - Check database access rights

### Error Messages

- `MySQL JDBC Driver not found`: Run Maven compile
- `Connection refused`: Start MySQL service
- `Access denied`: Check username/password
- `Database not found`: Run database_setup.sql

## Security Considerations

1. **Change default admin password** in production
2. **Use environment variables** for database credentials
3. **Implement proper authentication** for admin access
4. **Enable SSL** for database connections
5. **Regular backups** of transaction data

## Performance Tips

1. **Indexes** are automatically created for better performance
2. **Connection pooling** can be implemented for high traffic
3. **Transaction batching** for bulk operations
4. **Regular database maintenance** and optimization

## Backup and Recovery

### Create Backup:
```bash
mysqldump -u root -p atm_db > atm_backup.sql
```

### Restore Backup:
```bash
mysql -u root -p atm_db < atm_backup.sql
```

## Migration from In-Memory to Database

1. **Enable database mode** in ATMService
2. **Run database setup** script
3. **Existing in-memory data** will be preserved during session
4. **New data** will be stored in database

## Support

For issues or questions:
1. Check MySQL logs
2. Verify connection settings
3. Test database connectivity
4. Review error messages in console output
