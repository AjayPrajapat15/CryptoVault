package com.univ.controller;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;

@WebServlet("/SaveUserServlet")
@MultipartConfig
public class SaveUserServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		UserInfo u = new UserInfo();
		u.setName(request.getParameter("name"));
		u.setEmail(request.getParameter("email"));
		u.setPassword(request.getParameter("password"));
        u.setPhoneno(request.getParameter("phoneno"));
        u.setAadharno(request.getParameter("aadharno"));
        u.setPanno(request.getParameter("panno"));
		
        u.setStatus("pending");   
        u.setRole("user");        
        u.setBalance(0.0);
        
        MailSender mail = new MailSender();

		mail.sendMail(
		    u.getEmail(),
		    "",           
		    "", 
		    "Welcome to Crypto Vault",
		    "Congratulations! Your Crypto Vault account has been created successfully. Wait for admin approval"
		    
		    +"ThankYou!"
		);
		
		UserInfoDaoImpl daoimpl = new UserInfoDaoImpl();
		String target="";
		
		
		try {
			if(daoimpl.addNewUser(u))
			{
				request.setAttribute("msg","<font color=green size=6>User Register Successfully , Can Login Here</font>");
				target = "/login.jsp";
			}
			else
			{
				request.setAttribute("msg","<font color=red size=5>User Could Not Be Register / Already Exists</font>");
				target = "/register.jsp";
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
		

		RequestDispatcher rd = 
				getServletContext().getRequestDispatcher(target);
		rd.forward(request, response);
	}

}