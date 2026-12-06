package com.mybank.domain;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String fullName;
    private int customerId;
    private List<Account> accountList;

    public Customer(int id, String name) {
        customerId = id;
        fullName = name;
        accountList = new ArrayList<>();
    }

    public int getId() {
        return customerId;
    }

    public String getName() {
        return fullName;
    }

    public List<Account> getAccounts() {
        return accountList;
    }

    public void addAccount(Account acc) {
        accountList.add(acc);
    }
}