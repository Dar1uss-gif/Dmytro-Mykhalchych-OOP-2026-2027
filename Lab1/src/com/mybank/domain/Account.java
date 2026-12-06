package com.mybank.domain;

public class Account {
    private double availableFunds;
    private String kind;

    public Account(double openingBalance, String typeName) {
        availableFunds = openingBalance;
        kind = typeName;
    }

    public double getBalance() {
        return availableFunds;
    }

    public String getAccountType() {
        return kind;
    }

    public void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Сума має бути більшою за нуль");
        }
        availableFunds += amount;
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Сума має бути більшою за нуль");
        }
        if (amount > availableFunds) {
            throw new Exception("Недостатньо коштів на рахунку!");
        }
        availableFunds -= amount;
    }
}