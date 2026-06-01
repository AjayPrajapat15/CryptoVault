package com.univ.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.univ.dao.WalletDao;
import com.univ.pojo.Wallet;

public class WalletDaoImpl implements WalletDao {
	
	Connection con = null;

	public WalletDaoImpl() {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/23feb26ad?user=root&password=root");
			
		} catch (Exception e) 
		{
			System.out.println("Error in loading driver or making connection");
		}
	}

	@Override
	public List<Wallet> getWalletByUserId(int userid) {
		List<Wallet> list= new ArrayList<>();
		try {
			PreparedStatement ps = con.prepareStatement("select * from wallet where userid=?");
			ps.setInt(1, userid);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Wallet w = new Wallet();
				w.setId(rs.getInt("id"));
				w.setUserid(rs.getInt("userid"));
				w.setCoinname(rs.getString("coinname"));
				w.setCoinsymbol(rs.getString("coinsymbol"));
				list.add(w);
			}
			
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return list;
	}
	
	
	
	

}
