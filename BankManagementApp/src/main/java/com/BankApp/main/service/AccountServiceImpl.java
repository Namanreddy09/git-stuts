package com.BankApp.main.service;

import com.BankApp.main.entity.Account;
import com.BankApp.main.exception.AccountException;
import com.BankApp.main.repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService
{
    @Autowired
    AccountRepository repo;

    @Override
    public Account createAccount(Account account)
    {
       return repo.save(account);

       //           or

       //   Account account=repo.save(account);
      //    return account;
    }

    @Override
    public Optional<Account> getAccountDetailsByNumber(Long accountNumber) {
       Optional<Account> account=repo.findById(accountNumber);
       if(account.isEmpty())
       {
           throw new AccountException("Account is not present");

       }
       Account account_found=account.get();
       return Optional.of(account_found);


    }

    @Override
    public List<Account> getAllAccountDetails() {
        return repo.findAll();

    }

    @Override
    public Account depositAmount(Long accountNumber, Double Amount) {
        Optional<Account> account=repo.findById(accountNumber);
        if(account.isEmpty())
        {
            throw  new AccountException("Account is not present");
        }
        Account accountPresent=account.get();
        Double totalBalance= Double.valueOf(accountPresent.getAccount_balance()+Amount);
        accountPresent.setAccount_balance(totalBalance);
        repo.save(accountPresent);

        return accountPresent;
    }

    @Override
    public Account withdrawAmount(Long accountNumber, Double Amount)
    {
        Optional<Account> account=repo.findById(accountNumber);
        if(account.isEmpty())
        {
            throw  new AccountException("Account is not present");
        }
        Account accountPresent= account.get();
        Double accountBalance=accountPresent.getAccount_balance()-Amount;
        accountPresent.setAccount_balance(accountBalance);
        repo.save(accountPresent);

        return accountPresent;
    }

    @Override
    public void closeAccount(Long accountNumber)
    {
        getAccountDetailsByNumber(accountNumber);
        repo.deleteById(accountNumber);


    }
}
