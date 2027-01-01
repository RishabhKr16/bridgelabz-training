package com.capgemini.training.constructors;

class BankAccount {
    public String accountNumber;
    protected String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        setBalance(balance);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    public void displayDetails() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Balance: " + getBalance());
    }
}

public class BankAccountAccess {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount("AC101", "Neha", 12000);
        account.displayDetails();
        account.setBalance(15000);
        System.out.println("Updated balance: " + account.getBalance());
    }
}