package com.univ.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.univ.dao.CryptoDao;
import com.univ.pojo.Crypto;

public class CryptoDaoImpl implements CryptoDao {
	Connection con;
	public CryptoDaoImpl() 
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
	public boolean addCrypto(Crypto c) {
		try {
			PreparedStatement ps = con.prepareStatement("insert into crypto(coinname,symbol,price) values(?,?,?)");
			
			ps.setString(1, c.getCoinname());
			ps.setString(2, c.getSymbol());
			ps.setDouble(3, c.getPrice());
			
			int x = ps.executeUpdate();
			
			 if(x > 0){
		            return true;   
		        }

		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
	@Override
	public List<Crypto> getAllCrypto() {
		List<Crypto> list = new ArrayList<>();
		try {
			PreparedStatement ps = con.prepareStatement("select*from crypto");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				Crypto c = new Crypto();
				c.setId(rs.getInt("id"));
				c.setCoinname(rs.getString("coinname"));
				c.setSymbol(rs.getString("symbol"));
				c.setPrice(rs.getDouble("price"));
				list.add(c);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public boolean deleteCrypto(int id) {
		try {
			PreparedStatement ps = con.prepareStatement("delete from crypto where id=?");
			ps.setInt(1, id);
			
			int x = ps.executeUpdate();
			
			 if(x > 0){
		            return true;   
		        }

			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
	}
	@Override
	public Crypto getCryptoById(int id) {
	    Crypto c = null;

	    try {
	        PreparedStatement ps = con.prepareStatement("select * from crypto where id=?");
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            c = new Crypto();
	            c.setId(rs.getInt("id"));
	            c.setCoinname(rs.getString("coinname"));
	            c.setSymbol(rs.getString("symbol"));
	            c.setPrice(rs.getDouble("price"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return c;
	}
	@Override
	public boolean updatePrice(int id, double price) {
	    boolean status = false;

	    try {
	        PreparedStatement ps = con.prepareStatement(
	            "update crypto set price=? where id=?");

	        ps.setDouble(1, price);
	        ps.setInt(2, id);

	        int i = ps.executeUpdate();
	        if(i > 0) status = true;

	    } catch(Exception e){
	        e.printStackTrace();
	    }

	    return status;
	}
}
