package com.mybank.domain;

public class Account {
    protected double funds;

    public Account(double initBalance) {
        funds = initBalance;
    }

    public double getBalance() {
        return funds;
    }

    public void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Сума має бути більшою за нуль!");
        }
        funds += amount;
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Сума має бути більшою за нуль!");
        }
        if (amount > funds) {
            throw new Exception("Недостатньо коштів на рахунку!");
        }
        funds -= amount;
    }
}