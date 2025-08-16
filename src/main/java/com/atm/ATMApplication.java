package com.atm;

import com.atm.ui.ATMInterface;

public class ATMApplication {
    public static void main(String[] args) {
        System.out.println("Starting ATM Management System...");
        ATMInterface atmInterface = new ATMInterface();
        atmInterface.start();
    }
}
