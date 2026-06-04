package com.BankApp.main.controller;

import com.BankApp.main.entity.Account;
import com.BankApp.main.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/account")
//@CrossOrigin(origins = "http://localhost:3000")
public class AccountController
{
    @Autowired
    AccountService service;

    //create the account
    @PostMapping("/create")
    //@CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity<Account> createAccount(@RequestBody Account account)
    {
        Account createAccount=service.createAccount(account);
        return  ResponseEntity.status(HttpStatus.CREATED).body(createAccount);

        //                           or

        //return  service.createAccount(account);
    }

    //Get the account details
    @GetMapping("/{accountNumber}")
    //@CrossOrigin(origins = "http://localhost:3000")
    public Optional<Account> getDetailsByAccountNumber(@PathVariable Long accountNumber)
    {
        return service.getAccountDetailsByNumber(accountNumber);

    }

    //Get all accounts details
    @GetMapping("/getallaccounts")
    //@CrossOrigin(origins = "http://localhost:3000")
    public List<Account> getAllAccountDetails()
    {
        return  service.getAllAccountDetails();
    }

    //To deposite some money , means updating the accountBalance so we use @putMapping
    @PutMapping("/deposit/{accountNumber}/{amount}")
    //@CrossOrigin(origins = "http://localhost:3000")
    public Account depositAmount(@PathVariable Long accountNumber, @PathVariable double amount)
    {
        return service.depositAmount(accountNumber,amount);
    }

    //To withdraw some money , means updating the accountBalance  as we reove some money from our account, so we use @putMapping
    @PutMapping("/withdraw/{accountNumber}/{amount}")
    //@CrossOrigin(origins = "http://localhost:3000")
    public Account withDrawAmount(@PathVariable Long accountNumber,@PathVariable Double amount)
    {
        return service.withdrawAmount(accountNumber,amount);
    }

    //If u close or delete amount
    @DeleteMapping("delete/{accountNumber}")
    //@CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity delete_or_closeAccount(@PathVariable Long accountNumber)
    {
        service.closeAccount(accountNumber);
        return ResponseEntity.ok("Account Closed");
    }


}
