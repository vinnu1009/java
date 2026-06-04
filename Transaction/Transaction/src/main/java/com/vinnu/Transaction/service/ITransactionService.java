package com.vinnu.Transaction.service;

import java.util.List;

import com.vinnu.Transaction.entity.Transaction;

public interface ITransactionService {

    Transaction addTransaction(Transaction transaction);

    Transaction getTransactionById(int transactionId);

    List<Transaction> getAllTransactions();

    void deleteTransaction(int transactionId);
}
