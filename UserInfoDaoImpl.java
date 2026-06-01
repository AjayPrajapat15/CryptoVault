package com.univ.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.univ.dao.UserInfoDao;
import com.univ.pojo.UserInfo;

public class UserInfoDaoImpl implements UserInfoDao{

	
	Connection con;
	public UserInfoDaoImpl() 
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
	public boolean addNewUser(UserInfo u) {
		
		try {
		PreparedStatement ps = 
		con.prepareStatement(
				"insert into userinfo(name,email,password,phoneno,aadharno,panno,balance,role,status) values(?,?,?,?,?,?,?,?,?)");
				
		ps.setString(1, u.getName());
		ps.setString(2, u.getEmail());
		ps.setString(3, u.getPassword());
		ps.setString(4, u.getPhoneno());
		ps.setString(5, u.getAadharno());
		ps.setString(6, u.getPanno());
		ps.setDouble(7, u.getBalance());
		ps.setString(8, u.getRole());
		ps.setString(9, u.getStatus());
		int x = ps.executeUpdate();
		if(x>0)
			return true;
		else
			return false;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public UserInfo checkUserCredentials(UserInfo u) {
		UserInfo user = new UserInfo();
		try {
			PreparedStatement ps = 
					con.prepareStatement("select * from userinfo"
					+ " where email = ? and password = ?");
			ps.setString(1, u.getEmail());
			ps.setString(2, u.getPassword());
			ResultSet rs = ps.executeQuery();
			if(rs.next()==true)
			{
				user.setId(rs.getInt("id"));
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				user.setPassword(rs.getString("password"));
				user.setPhoneno(rs.getString("phoneno"));
				user.setAadharno(rs.getString("aadharno"));
				user.setPanno(rs.getString("panno"));
				user.setBalance(rs.getDouble("balance"));
				user.setRole(rs.getString("role"));
				user.setStatus(rs.getString("status"));
				return user;
			}
			else
			{
				return null;
			}
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
				return null;
			}
		
	}
	public List<UserInfo> getAllUsers(){
		List<UserInfo> list = new ArrayList<>();
		
		try {
			PreparedStatement ps = con.prepareStatement("select * from userinfo");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				UserInfo u = new UserInfo();
				u.setId(rs.getInt("id"));
				u.setName(rs.getString("name"));
				u.setEmail(rs.getString("email"));
				u.setStatus(rs.getString("status"));
				u.setRole(rs.getString("role"));
				list.add(u);
			}
		} 
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	
	}
	public boolean approveUser(int id) {
		boolean status = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("update userinfo set status=? where id=?");
			ps.setString(1, "approve");
			ps.setInt(2, id);
			
			int i = ps.executeUpdate();
			if(i>0) {
				status = true;
			}
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return status;
	}
	public boolean rejectUser(int id) {
            boolean status = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("update userinfo set status=? where id=?");
			ps.setString(1, "rejected");
			ps.setInt(2, id);
			
			int i = ps.executeUpdate();
			if(i>0) {
				status = true;
			}
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return status;
	}
	public boolean deleteUser(int id) {
		boolean status = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("delete from userinfo where id=?");
			ps.setInt(1, id);
			int i = ps.executeUpdate();
	        if(i > 0){
	            status = true;
	        }
	    } catch(Exception e){
	        e.printStackTrace();
	    }
	    return status;
    
	}
	public boolean deposit(int userid, double amount) {
	    boolean flag = false;

	    try {
	        PreparedStatement ps = con.prepareStatement(
	            "update userinfo set balance = balance + ? where id=?");

	        ps.setDouble(1, amount);
	        ps.setInt(2, userid);

	        int i = ps.executeUpdate();
	        if(i > 0) flag = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return flag;
	}
	public boolean withdraw(int userid, double amount) {
	    boolean flag = false;

	    try {
	        // check balance
	        PreparedStatement ps1 = con.prepareStatement(
	            "select balance from userinfo where id=?");

	        ps1.setInt(1, userid);
	        ResultSet rs = ps1.executeQuery();

	        if(rs.next()) {
	            double currentBalance = rs.getDouble("balance");

	            if(currentBalance >= amount) {

	                PreparedStatement ps2 = con.prepareStatement(
	                    "update userinfo set balance = balance - ? where id=?");

	                ps2.setDouble(1, amount);
	                ps2.setInt(2, userid);

	                int i = ps2.executeUpdate();
	                if(i > 0) flag = true;
	            }
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return flag;
	}
	public UserInfo getUserById(int id){
	    UserInfo u = null;

	    try {
	        PreparedStatement ps = con.prepareStatement(
	            "select * from userinfo where id=?");
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()){
	            u = new UserInfo();
	            u.setId(rs.getInt("id"));
	            u.setName(rs.getString("name"));
	            u.setEmail(rs.getString("email"));
	            u.setPassword(rs.getString("password"));  
                u.setBalance(rs.getDouble("balance"));
	            u.setRole(rs.getString("role"));
	            u.setStatus(rs.getString("status"));
	        }

	    } catch(Exception e){
	        e.printStackTrace();
	    }

	    return u;
	}


	@Override
	public double getBalance(int userId) {
		 double balance = 0;

		    try {
		        PreparedStatement ps = con.prepareStatement("select balance from userinfo where id=?");
		        ps.setInt(1, userId);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            balance = rs.getDouble("balance");
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return balance;
		}
	public boolean updateUser(UserInfo u) {
	    boolean status = false;

	    try {
	        
	        PreparedStatement ps = con.prepareStatement("update userinfo set name=?, email=?, phoneno=? where id=?");

	        ps.setString(1, u.getName());
	        ps.setString(2, u.getEmail());
	        ps.setString(3, u.getPhoneno());
	        ps.setInt(4, u.getId());

	        int i = ps.executeUpdate();
	       

	        if (i > 0) {
	            status = true;
	        }

	    } catch (Exception e)
	    {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean updatePassword(int id, String newPass) {
	    boolean f = false;

	    try {
	        
	        PreparedStatement ps = con.prepareStatement("update userinfo set password=? where id=?");

	        ps.setString(1, newPass);
	        ps.setInt(2, id);

	        int i = ps.executeUpdate();

	        if(i == 1){
	            f = true;
	        }

	    } catch(Exception e){
	        e.printStackTrace();
	    }

	    return f;
	}
}