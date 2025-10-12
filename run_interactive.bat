@echo off
echo Starting ATM Management System in Interactive Mode...
echo.
echo This will open the ATM interface where you can interact with it.
echo.
echo Sample accounts:
echo - Account: 1234567890, PIN: 1234 (Chakri)
echo - Account: 0987654321, PIN: 5678 (Harsha)  
echo - Account: 1122334455, PIN: 9999 (Manohar)
echo.
pause
java -cp "target/classes;lib/mysql-connector-java-8.0.33.jar" com.atm.ui.ATMInterface
