package com.vinnu.Transaction.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinnu.Transaction.entity.Transaction;
import com.vinnu.Transaction.repository.TransactionRepository;

@Service
public class TransactionServiceImp
        implements ITransactionService {

    @Autowired
    private TransactionRepository repo;

    @Override
    public Transaction addTransaction(
            Transaction transaction) {

        return repo.save(transaction);
    }

    @Override
    public Transaction getTransactionById(
            int transactionId) {

        return repo.findById(transactionId)
                   .orElse(null);
    }

    @Override
    public List<Transaction> getAllTransactions() {

        return repo.findAll();
    }

    @Override
    public void deleteTransaction(
            int transactionId) {

        repo.deleteById(transactionId);
    }
}