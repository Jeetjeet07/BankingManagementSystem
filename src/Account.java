import java.util.ArrayList;

public class Account {

    private int accountNumber;
    private String accountHolder;
    private double balance;
    private ArrayList<String> transactions;

    public Account(int accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        balance += amount;
        transactions.add("Deposited ₹" + amount);
        System.out.println("Deposit Successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= amount;
        transactions.add("Withdrawn ₹" + amount);
        System.out.println("Withdrawal Successful.");
    }

    public void showBalance() {
        System.out.println("Current Balance : ₹" + balance);
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("Transaction History:");
        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public void updateBalance(double amount) {
        balance += amount;
    }

    public void addTransaction(String message) {
        transactions.add(message);
    }
}