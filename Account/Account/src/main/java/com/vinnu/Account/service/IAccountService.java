package com.vinnu.Account.service;

import java.util.List;

import com.vinnu.Account.entity.Account;

public interface IAccountService {

    Account addAccount(Account account);

    Account getAccountById(int accountId);

    List<Account> getAllAccounts();

    Account updateAccount(Account account);

    void deleteAccount(int accountId);
    
    List<Account> findByCustomerId(int customerID);

}