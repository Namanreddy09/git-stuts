package com.BankApp.main.service;

import com.BankApp.main.entity.Account;

import java.util.List;
import java.util.Optional;


public interface AccountService
{
    public Account createAccount(Account account);
    public Optional<Account> getAccountDetailsByNumber(Long accountNumber);
    public List<Account> getAllAccountDetails();
    public Account depositAmount(Long accountNumber,Double Amount);
    public Account withdrawAmount(Long accountNumber,Double Amount);
    public void closeAccount(Long accountNumber);


}
