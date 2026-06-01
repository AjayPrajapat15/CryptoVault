package com.univ.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.univ.dao.PortfolioDao;
import com.univ.pojo.Portfolio;

public class PortfolioDaoImpl implements PortfolioDao {

	Connection con;
	public PortfolioDaoImpl() {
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
    public void addOrUpdate(int userId, int cryptoId, double qty, double price) {

        try {
            PreparedStatement ps = con.prepareStatement(
                "select * from portfolio where userid=? and cryptoid=?"
            );

            ps.setInt(1, userId);
            ps.setInt(2, cryptoId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                double oldQty = rs.getDouble("quantity");
                double oldAvg = rs.getDouble("avgprice");

                double newQty = oldQty + qty;
                double newAvg = ((oldQty * oldAvg) + (qty * price)) / newQty;
                
                PreparedStatement ps2 = con.prepareStatement(
                        "update portfolio set quantity=?, avgprice=? where userid=? and cryptoid=?"
                    );

                    ps2.setDouble(1, newQty);
                    ps2.setDouble(2, newAvg);
                    ps2.setInt(3, userId);
                    ps2.setInt(4, cryptoId);
                    ps2.executeUpdate();

                } else {

                    PreparedStatement ps3 = con.prepareStatement(
                        "insert into portfolio(userid,cryptoid,quantity,avgprice) values(?,?,?,?)"
                    );

                    ps3.setInt(1, userId);
                    ps3.setInt(2, cryptoId);
                    ps3.setDouble(3, qty);
                    ps3.setDouble(4, price);
                    ps3.executeUpdate();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
	
	//SELL (quantity minus)
	
	 @Override
	    public void sell(int userId, int cryptoId, double qty) {

	        try {
	            PreparedStatement ps = con.prepareStatement(
	                "update portfolio set quantity = quantity - ? where userid=? and cryptoid=?"
	            );

	            ps.setDouble(1, qty);
	            ps.setInt(2, userId);
	            ps.setInt(3, cryptoId);

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	 
	//  GET USER PORTFOLIO
	 
	    @Override
	    public List<Portfolio> getUserPortfolio(int userId) {

	        List<Portfolio> list = new ArrayList<>();

	        try {
	            PreparedStatement ps = con.prepareStatement(
	                "SELECT p.*, c.coinname, c.symbol, c.price " +
	                "FROM portfolio p JOIN crypto c ON p.cryptoid = c.id " +
	                "WHERE p.userid=?"
	            );

	            ps.setInt(1, userId);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                Portfolio p = new Portfolio();

	                p.setId(rs.getInt("id"));
	                p.setUserid(rs.getInt("userid"));
	                p.setCryptoid(rs.getInt("cryptoid"));
	                p.setQuantity(rs.getDouble("quantity"));
	                p.setAvgprice(rs.getDouble("avgprice"));

	                p.setCoinname(rs.getString("coinname"));
	                p.setSymbol(rs.getString("symbol"));
	                p.setCurrentprice(rs.getDouble("price"));
	                

	                list.add(p);
	            }

	        } 
	        catch (Exception e) 
	        {
	            e.printStackTrace();
	        }

	        return list;
	    }
	    
	    @Override
	    public double getQuantity(int userId, int cryptoId) {
	        double qty = 0;

	        try {
	            PreparedStatement ps = con.prepareStatement(
	                "select quantity from portfolio where userid=? and cryptoid=?");

	            ps.setInt(1, userId);
	            ps.setInt(2, cryptoId);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                qty = rs.getDouble("quantity");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return qty;
	    }
	    
	    @Override
	    public boolean sellCrypto(int userId, int cryptoId, double qty) {
	        boolean flag = false;

	        try {
	            PreparedStatement ps = con.prepareStatement(
	                "update portfolio set quantity = quantity - ? where userid=? and cryptoid=?");

	            ps.setDouble(1, qty);
	            ps.setInt(2, userId);
	            ps.setInt(3, cryptoId);

	            int i = ps.executeUpdate();
	            if (i > 0) flag = true;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return flag;
	    }
}