# How to Run the ATM Management System

## 🎯 **How to Run the Application**

### **Method 1: Interactive Mode (Recommended)**
```bash
# Double-click this file in Windows Explorer:
run_interactive.bat
```
**OR** run in Command Prompt:
```bash
java -cp "target/classes;lib/mysql-connector-java-8.0.33.jar" com.atm.ATMMain
```

### **Method 2: Using Maven**
```bash
# Double-click this file in Windows Explorer:
run.bat
```
**OR** run in Command Prompt:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.atm.ATMMain"
```

## 📋 **Available Accounts**

| Account Number | PIN  | Name    | Balance |
|----------------|------|---------|---------|
| 1234567890     | 1234 | Chakri  | $4,450  |
| 0987654321     | 5678 | Harsha  | $3,200  |
| 1122334455     | 9999 | Manohar | $7,500  |

## 🔧 **Troubleshooting**

### **Problem: "MySQL not found" Error**
- **Cause:** MySQL not in system PATH
- **Solution:** Use full path or add MySQL to PATH

### **Problem: "Class not found" Error**
- **Cause:** Missing MySQL JDBC driver
- **Solution:** Ensure `lib/mysql-connector-java-8.0.33.jar` exists

### **Problem: "No line found" Error**
- **Cause:** Running in non-interactive environment
- **Solution:** Use `run_interactive.bat` or run from Command Prompt

## 🎮 **How to Use the ATM**

1. **Run the application** using one of the methods above
2. **Enter account number** (e.g., 1234567890)
3. **Enter PIN** (e.g., 1234)
4. **Choose from menu:**
   - Check Balance
   - Withdraw Money
   - Deposit Money
   - Transfer Money
   - Change PIN
   - View Transaction History
   - Admin Panel

## 🏆 **Success Indicators**

✅ **Database Connected** - "Database tables created successfully!"
✅ **Login Working** - "Welcome, [Name]!"
✅ **Balance Display** - Shows current balance
✅ **Transactions Working** - Can withdraw/deposit/transfer

## 📞 **Quick Start**

**For Interactive Use:**
```bash
run_interactive.bat
```

**For IDE Development:**
- Use `run_interactive.bat` for full interaction
- Use `run.bat` for Maven-based execution
