package com.univ.dao;

import java.util.List;
import com.univ.pojo.Portfolio;

public interface PortfolioDao {

    void addOrUpdate(int userId, int cryptoId, double qty, double price);

    void sell(int userId, int cryptoId, double qty);
    
    double getQuantity(int userId, int cryptoId);

    boolean sellCrypto(int userId, int cryptoId, double qty);

    List<Portfolio> getUserPortfolio(int userId);
    
    
}