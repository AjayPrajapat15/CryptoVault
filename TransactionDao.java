package com.univ.dao;

import java.util.List;
import com.univ.pojo.Transaction;

public interface TransactionDao {

    void addTransaction(int userId, int cryptoId, String type, double qty, double price);

    List<Transaction> getUserTransactions(int userId);

    List<Transaction> getAllTransactions();
    
    
}