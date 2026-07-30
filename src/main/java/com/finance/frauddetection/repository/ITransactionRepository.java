package com.finance.frauddetection.repository;

import com.finance.frauddetection.model.Transaction;

import java.util.List;

public interface ITransactionRepository {
    List<Transaction> findAll();

    Transaction findById(int id);

    int save(Transaction transaction);

    void update(int id, String status);
}
