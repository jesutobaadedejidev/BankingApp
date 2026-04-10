package org.banking.service;

import org.banking.data.model.Account;
import org.banking.data.repository.AccountRepository;

public interface AccountService {
    double getBalance(String id, int pin);
    Account getAccountDetails(String id);
    Account deposit(String accountNumber, double amount, int pin);
    Account withdraw(double amount, int pin);





}
