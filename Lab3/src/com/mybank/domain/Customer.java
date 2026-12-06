package com.mybank.domain;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String givenName;
    private String familyName;
    private List<Account> wallet;

    public Customer(String firstName, String lastName) {
        givenName = firstName;
        familyName = lastName;
        wallet = new ArrayList<>();
    }

    public String getFirstName() {
        return givenName;
    }

    public String getLastName() {
        return familyName;
    }

    public void addAccount(Account acc) {
        wallet.add(acc);
    }

    public Account getAccount(int index) {
        return wallet.get(index);
    }

    public int getNumberOfAccounts() {
        return wallet.size();
    }
}