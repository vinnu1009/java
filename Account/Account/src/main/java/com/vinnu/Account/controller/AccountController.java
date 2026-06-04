package com.vinnu.Account.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinnu.Account.entity.Account;
import com.vinnu.Account.service.IAccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private IAccountService service;

    @PostMapping("/add")
    public Account addAccount(
            @RequestBody Account account) {

        return service.addAccount(account);
    }

    @GetMapping("/get/{id}")
    public Account getAccountById(
            @PathVariable int id) {

        return service.getAccountById(id);
    }

    @GetMapping("/getall")
    public List<Account> getAllAccounts() {

        return service.getAllAccounts();
    }
    
    @GetMapping("/getbyCustId/{id}")
    public List<Account> getByCustId(@PathVariable int id){
    	
    	return service.findByCustomerId(id);
    	
    }
    
    
    

    @PutMapping("/update")
    public Account updateAccount(
            @RequestBody Account account) {

        return service.updateAccount(account);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAccount(
            @PathVariable int id) {

        service.deleteAccount(id);

        return "Account Deleted Successfully";
    }
    
    
    
    
}