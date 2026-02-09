package BankingSystem.scr.bank;


import java.util.ArrayList;

public class Bank {

    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) {
        customers.add(c);
        System.out.println("Customer added successfully!");
    }

    public Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id)
                return c;
        }
        return null;
    }

    public boolean hasCustomers() {
        return !customers.isEmpty();
    }
}
