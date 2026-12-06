package com.mybank.domain;

public class SavingsAccount extends Account {
    private double yearlyRate;

    public SavingsAccount(double openingFunds, double rate) {
        super(openingFunds);
        yearlyRate = rate;
    }

    public double getInterestRate() {
        return yearlyRate;
    }
}