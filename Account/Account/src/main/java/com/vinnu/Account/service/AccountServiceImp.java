package com.vinnu.Account.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinnu.Account.entity.Account;
import com.vinnu.Account.repository.AccountRepository;

@Service
public class AccountServiceImp implements IAccountService {

    @Autowired
    private AccountRepository repo;

    @Override
    public Account addAccount(Account account) {
        return repo.save(account);
    }

    @Override
    public Account getAccountById(int accountId) {
        return repo.findById(accountId)
                   .orElse(null);
    }

    @Override
    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    @Override
    public Account updateAccount(Account account) {
        return repo.save(account);
    }

    @Override
    public void deleteAccount(int accountId) {
        repo.deleteById(accountId);
    }

	@Override
	public List<Account> findByCustomerId(int CustomerID) {
		// TODO Auto-generated method stub
		return repo.findByCustomerId(CustomerID);
	}
    
    
    
}