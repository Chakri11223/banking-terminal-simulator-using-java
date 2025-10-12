@echo off
echo ========================================
echo    ATM MySQL Database Setup
echo ========================================
echo.
echo This will create the ATM database and tables.
echo You'll need to enter your MySQL root password.
echo.
pause

echo Step 1: Creating database...
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p -e "CREATE DATABASE IF NOT EXISTS atm_db;"

echo.
echo Step 2: Creating tables and inserting sample data...
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p atm_db < database_setup.sql

echo.
echo Step 3: Verifying setup...
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p -e "USE atm_db; SHOW TABLES; SELECT * FROM accounts;"

echo.
echo ========================================
echo    Database setup complete!
echo ========================================
echo.
echo Next steps:
echo 1. Update the password in DatabaseConnection.java
echo 2. Compile the project: mvn clean compile
echo 3. Run the project: java -cp target/classes com.atm.ATMMain
echo.
pause
