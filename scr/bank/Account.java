package BankingSystem.scr.bank;



import java.util.ArrayList;

public abstract class Account {

    protected int accountNumber;
    protected String accountHolderName;
    protected double balance;
    protected ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("Amount deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount));
        System.out.println("Amount withdrawn: " + amount);
    }

    public void displayBalance() {
        System.out.println("Current balance: " + balance);
    }

    public void showTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : transactions) {
            t.display();
        }
    }

    public abstract void calculateInterest();
}

