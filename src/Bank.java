import java.util.HashMap;
import java.util.Scanner;

public class Bank {

    private HashMap<Integer, Account> accounts = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void createAccount() {

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        Account account = new Account(accNo, name);

        accounts.put(accNo, account);

        System.out.println("Account Created Successfully!");
    }

    private Account findAccount() {

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        Account account = accounts.get(accNo);

        if (account == null) {
            System.out.println("Account not found!");
        }

        return account;
    }

    public void deposit() {

        Account account = findAccount();

        if (account == null)
            return;

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        account.deposit(amount);
    }

    public void withdraw() {

        Account account = findAccount();

        if (account == null)
            return;

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        account.withdraw(amount);
    }

    public void checkBalance() {

        Account account = findAccount();

        if (account != null)
            account.showBalance();
    }

    public void transactionHistory() {

        Account account = findAccount();

        if (account != null)
            account.showTransactions();
    }

    public void showAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (Account account : accounts.values()) {

            System.out.println("----------------------");
            System.out.println("Account No : " + account.getAccountNumber());
            System.out.println("Name       : " + account.getAccountHolder());
            System.out.println("Balance    : ₹" + account.getBalance());
        }
    }

    public void transferMoney() {

        System.out.print("Enter Sender Account Number: ");
        int senderAccNo = sc.nextInt();

        System.out.print("Enter Receiver Account Number: ");
        int receiverAccNo = sc.nextInt();

        if (senderAccNo == receiverAccNo) {
            System.out.println("Cannot transfer to the same account.");
            return;
        }

        Account sender = accounts.get(senderAccNo);
        Account receiver = accounts.get(receiverAccNo);

        if (sender == null) {
            System.out.println("Sender account not found!");
            return;
        }

        if (receiver == null) {
            System.out.println("Receiver account not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient Balance!");
            return;
        }

        sender.updateBalance(-amount);
        receiver.updateBalance(amount);

        sender.addTransaction("Transferred ₹" + amount +
                " to " + receiver.getAccountHolder() +
                " (A/C " + receiver.getAccountNumber() + ")");

        receiver.addTransaction("Received ₹" + amount +
                " from " + sender.getAccountHolder() +
                " (A/C " + sender.getAccountNumber() + ")");

        System.out.println("Money transferred successfully!");
    }
}