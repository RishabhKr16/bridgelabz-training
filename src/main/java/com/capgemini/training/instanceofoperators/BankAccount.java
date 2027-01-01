package com.capgemini.training.instanceofoperators;

class BankAccount {
    private static String bankName = "ABC Bank";
    private static int totalAccounts = 0;

    private final String accountNumber;
    private String accountHolderName;

    public BankAccount(String accountHolderName, String accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        totalAccounts++;
    }

    public void displayDetails() {
        System.out.println("Bank: " + bankName);
        System.out.println("Account holder: " + accountHolderName);
        System.out.println("Account number: " + accountNumber);
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }
}

class BankAccountDemo {
    public static void main(String[] args) {
        Object obj = new BankAccount("Aman", "BA101");

        if (obj instanceof BankAccount) {
            BankAccount account = (BankAccount) obj;
            account.displayDetails();
        }

        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());
    }
}
