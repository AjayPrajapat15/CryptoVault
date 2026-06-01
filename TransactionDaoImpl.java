package com.univ.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.tomcat.jni.User;

import com.univ.dao.TransactionDao;
import com.univ.pojo.Transaction;

public class TransactionDaoImpl implements TransactionDao {
	
	Connection con;
	public TransactionDaoImpl() 
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/23feb26ad?user=root&password=root");
		}
		catch (Exception e) 
		{
			System.out.println("Error in loading driver or making connection");
		}
	}
	 @Override
	 public void addTransaction(int userId, int cryptoId, String type, double qty, double price) {
	        try {
	            PreparedStatement ps = con.prepareStatement(
	                "insert into transactions(userid,cryptoid,type,quantity,price,amount) values(?,?,?,?,?,?)"
	            );

	            ps.setInt(1, userId);
	            ps.setInt(2, cryptoId);
	            ps.setString(3, type);
	            ps.setDouble(4, qty);
	            ps.setDouble(5, price);
	            ps.setDouble(6, (qty == 0) ? price : qty * price);

	            ps.executeUpdate();

	        } catch(Exception e)
	        {
	           e.printStackTrace();
	        }
	 }
	    
	 
	 @Override
	 public List<Transaction> getUserTransactions(int userId) {

         List<Transaction> list = new ArrayList<>();

         try {
        	 PreparedStatement ps = con.prepareStatement(
        			    "SELECT t.*, c.coinname, u.name AS username " +
        			    "FROM transactions t " +
        			    "LEFT JOIN crypto c ON t.cryptoid = c.id " +
        			    "LEFT JOIN userinfo u ON t.userid = u.id " +
        			    "WHERE t.userid=? ORDER BY t.id DESC"
        			);
             ps.setInt(1, userId);

             ResultSet rs = ps.executeQuery();

             while(rs.next()){
                 Transaction t = new Transaction();

                 t.setId(rs.getInt("id"));
                 t.setUserid(rs.getInt("userid"));
                 t.setType(rs.getString("type"));
                 t.setQuantity(rs.getDouble("quantity"));
                 t.setPrice(rs.getDouble("price"));
                 t.setAmount(rs.getDouble("amount"));
                 t.setDate(rs.getTimestamp("date"));
                 t.setCoinname(rs.getString("coinname"));
                 t.setUsername(rs.getString("username"));

                 list.add(t);
             }
         } catch(Exception e){
             e.printStackTrace();
         }

         return list;
     }
	 
	 @Override
	 public List<Transaction> getAllTransactions() {

	     List<Transaction> list = new ArrayList<>();

	     try {
	         PreparedStatement ps = con.prepareStatement(
	             "SELECT t.*, c.coinname, u.name AS username " +
	             "FROM transactions t " +
	             "LEFT JOIN crypto c ON t.cryptoid = c.id " +
	             "LEFT JOIN userinfo u ON t.userid = u.id " +
	             "ORDER BY t.id DESC"
	         );

	         ResultSet rs = ps.executeQuery();

	         while(rs.next()){

	             Transaction t = new Transaction();

	             t.setId(rs.getInt("id"));
	             t.setUserid(rs.getInt("userid"));
	             t.setType(rs.getString("type"));
	             t.setQuantity(rs.getDouble("quantity"));
	             t.setPrice(rs.getDouble("price"));
	             t.setAmount(rs.getDouble("amount"));
	             t.setDate(rs.getTimestamp("date"));
	             t.setCoinname(rs.getString("coinname"));
	             t.setUsername(rs.getString("username")); // ⭐ MOST IMPORTANT

	             list.add(t);
	         }

	     } catch(Exception e){
	         e.printStackTrace();
	     }

	     return list;
	 }
}