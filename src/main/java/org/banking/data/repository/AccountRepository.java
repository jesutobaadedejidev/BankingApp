package org.banking.data.repository;

import org.banking.data.model.Account;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends MongoRepository<Account, String> {
//    Account save(Account account);
//    String findByAccountNumber(String accountNumber);
//    String findByName(String name);
//    double findByBalance(double balance);
//    AccountType findByAccountType(String accountType);
//
//    void deleteByBvn(int bvn);
//    void deleteAccount(Account account);

}
