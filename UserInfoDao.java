package com.univ.dao;

import java.util.List;

import com.univ.pojo.UserInfo;

public interface UserInfoDao {

	boolean addNewUser(UserInfo u);
	UserInfo checkUserCredentials(UserInfo u);
	List<UserInfo> getAllUsers();
	boolean approveUser(int id);
	boolean rejectUser(int id);
	boolean deleteUser(int id);
	boolean deposit(int userid, double amount);
	boolean withdraw(int userid, double amount);
	UserInfo getUserById(int id);
	
	
	double getBalance(int userId); // ye h balance update karne ke liye buy/sell time
	
	boolean updateUser(UserInfo u); //profile update k liye
	
	
	
	boolean updatePassword(int id, String newPass);
	
	
	
	
}