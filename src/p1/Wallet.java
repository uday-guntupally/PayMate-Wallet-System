package p1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Wallet {
    private double balance;
    private String pin = "1234"; // Default PIN
    private List<Transaction> transactionHistory;
    public boolean money = false;

    public Wallet() {
        this.balance = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean verifyPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public boolean deduct(double amount, String description) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        transactionHistory.add(new Transaction(-amount, description));
        return true;
    }

    public void addMoney(double amount, String description) {
        money = true;
        balance += amount;
        transactionHistory.add(new Transaction(amount, description));
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void changePin(String oldPin, String newPin) {
        if (oldPin.equals(pin)) {
            pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }

    public boolean verifyPin(Scanner sc) {
        System.out.print("Enter your PIN: ");
        String input = sc.nextLine();
        return input.equals(pin);
    }
}