package com.univ.dao;

import java.util.List;

import com.univ.pojo.Wallet;

public interface WalletDao {
	List<Wallet> getWalletByUserId(int userid);

}
