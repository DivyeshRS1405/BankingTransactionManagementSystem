package com.bank.service;

import java.util.List;

import com.bank.entity.Transaction;

public interface TransactionService {

    Transaction saveTransaction(Transaction transaction);

    List<Transaction> getAllTransactions();

    List<Transaction> getTransactionByFromAccount(String accountNumber);

    List<Transaction> getTransactionByToAccount(String accountNumber);

}