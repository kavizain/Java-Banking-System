package BankingSystem.scr.bank;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int mainChoice;

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Select Customer");
            System.out.println("3. Exit");

            mainChoice = sc.nextInt();

            switch (mainChoice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.println("1. Savings  2. Current");
                    int type = sc.nextInt();

                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    Account account = (type == 1)
                            ? new SavingsAccount(accNo, name, balance)
                            : new CurrentAccount(accNo, name, balance);

                    bank.addCustomer(new Customer(custId, name, account));
                    break;

                case 2:
                    if (!bank.hasCustomers()) {
                        System.out.println("No customers available.");
                        break;
                    }

                    System.out.print("Enter Customer ID: ");
                    Customer customer = bank.findCustomerById(sc.nextInt());

                    if (customer == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    int option;
                    do {
                        System.out.println("\n1.Deposit 2.Withdraw 3.Interest 4.Balance 5.History 6.Back");
                        option = sc.nextInt();

                        switch (option) {
                            case 1:
                                System.out.print("Amount: ");
                                customer.getAccount().deposit(sc.nextDouble());
                                break;
                            case 2:
                                System.out.print("Amount: ");
                                customer.getAccount().withdraw(sc.nextDouble());
                                break;
                            case 3:
                                customer.getAccount().calculateInterest();
                                break;
                            case 4:
                                customer.getAccount().displayBalance();
                                break;
                            case 5:
                                customer.getAccount().showTransactionHistory();
                                break;
                        }

                    } while (option != 6);
                    break;
            }

        } while (mainChoice != 3);

        sc.close();
    }
}

