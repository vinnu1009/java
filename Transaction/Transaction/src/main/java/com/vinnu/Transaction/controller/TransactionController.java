package com.vinnu.Transaction.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinnu.Transaction.entity.Transaction;
import com.vinnu.Transaction.service.ITransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private ITransactionService service;

    @PostMapping("/add")
    public Transaction addTransaction(
            @RequestBody Transaction transaction) {

        return service.addTransaction(transaction);
    }

    @GetMapping("/get/{id}")
    public Transaction getTransactionById(
            @PathVariable int id) {

        return service.getTransactionById(id);
    }

    @GetMapping("/getall")
    public List<Transaction> getAllTransactions() {

        return service.getAllTransactions();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransaction(
            @PathVariable int id) {

        service.deleteTransaction(id);

        return "Transaction Deleted Successfully";
    }
}