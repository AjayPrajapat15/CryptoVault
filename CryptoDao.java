package com.univ.dao;

import java.util.List;

import com.univ.pojo.Crypto;

public interface CryptoDao {
	
	boolean addCrypto(Crypto c);
	List<Crypto> getAllCrypto();
    boolean deleteCrypto(int id);
    boolean updatePrice(int id, double price);
    
    public Crypto getCryptoById(int id); // ye h buy/sell ke liye 
}
 