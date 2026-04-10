package org.banking.service;

import org.banking.data.model.Account;
import org.banking.data.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountService accountService;
    @Autowired
    AccountRepository accountRepository;


    @Override
    public double getBalance(String id, int pin) {
      Account account = accountRepository.findById(id).orElse(null);
        assert account != null;
        if (pin == account.getPin()) {
            return account.getBalance();
        }
        throw new  IllegalArgumentException("Invalid pin");
    }

    @Override
    public Account getAccountDetails(String id) {
       Account account = accountRepository.findById(id).orElse(null);
        assert account != null;
        account.setPin(0);
       return account;

    }

    @Override
    public Account deposit(String accountNumber, double amount, int pin) {
        Account account = new Account();
        if (account.getPin() != pin) {
            throw new  IllegalArgumentException("Invalid pin");
        }
        if(!account.getAccountNumber().equals(accountNumber)) {
            throw new  IllegalArgumentException("Invalid account number");
        }
        account.setBalance(account.getBalance() - amount);
    }

    @Override
    public Account withdraw(double amount, int pin) {

    }
}
