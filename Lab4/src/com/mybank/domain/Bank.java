package com.mybank.domain;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private static final List<Customer> CUSTOMER_DIRECTORY = new ArrayList<>();

    public static void addCustomer(String firstName, String lastName) {
        CUSTOMER_DIRECTORY.add(new Customer(firstName, lastName));
    }

    public static Customer getCustomer(int index) {
        return CUSTOMER_DIRECTORY.get(index);
    }

    public static int getNumberOfCustomers() {
        return CUSTOMER_DIRECTORY.size();
    }

    public static List<Customer> getCustomers() {
        return CUSTOMER_DIRECTORY;
    }
}