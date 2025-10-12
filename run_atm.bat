@echo off
echo Starting ATM Management System...
echo.
java -cp "target/classes;lib/mysql-connector-java-8.0.33.jar" com.atm.ui.ATMInterface
echo.
echo Press any key to exit...
pause > nul
