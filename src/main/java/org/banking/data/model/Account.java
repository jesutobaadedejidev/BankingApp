package org.banking.data.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Account {

    private String id;
    private String name;
    private double balance;
    private AccountType accountType;
    private String accountNumber;
    private int bvn;
    private int pin;

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBvn(int bvn) {
        this.bvn = bvn;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBvn() {
        return bvn;
    }

    public int getPin() {
        return pin;
    }
}
