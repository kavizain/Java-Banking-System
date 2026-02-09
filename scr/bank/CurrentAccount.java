package BankingSystem.scr.bank;



public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance + OVERDRAFT_LIMIT) {
            System.out.println("Overdraft limit exceeded!");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount));
        System.out.println("Amount withdrawn: " + amount);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current account has no interest.");
    }
}

