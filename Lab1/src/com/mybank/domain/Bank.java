package com.mybank.domain;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Customer> registry;

    public Bank() {
        registry = new ArrayList<>();

        Customer john = new Customer(1, "John Doe");
        john.addAccount(new Account(200.00, "Checking"));
        john.addAccount(new Account(1500.00, "Savings"));

        Customer jane = new Customer(2, "Jane Smith");
        jane.addAccount(new Account(350.50, "Checking"));

        registry.add(john);
        registry.add(jane);
    }

    public List<Customer> getCustomers() {
        return registry;
    }

    public Customer getCustomer(int id) {
        for (Customer entry : registry) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }
}