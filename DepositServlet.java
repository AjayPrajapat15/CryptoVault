package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.univ.dao.UserInfoDao;
import com.univ.daoimpl.TransactionDaoImpl;
import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException
			, IOException {
		
		

		
		try {
			
			double amount = Double.parseDouble(request.getParameter("amount"));

			
			HttpSession session = request.getSession();
			
			UserInfo user = (UserInfo) session.getAttribute("user");

			
			double newBalance = user.getBalance() + amount;

			
			UserInfoDaoImpl dao = new UserInfoDaoImpl();
			boolean status = dao.deposit(user.getId(), amount);
			
			
			
			MailSender mail = new MailSender();
			mail.sendMail(
				    user.getEmail(),  
				    "",                
				    "",                
				    "Deposit Successful",  
				    "You have successfully deposited ₹" + amount +
				    "\nNew Balance: ₹" + newBalance
				);
			 


			if (status) {
				
				user.setBalance(newBalance);
				session.setAttribute("user", user);
				
				TransactionDaoImpl tdao = new TransactionDaoImpl();
				tdao.addTransaction(user.getId(), 0, "DEPOSIT", 0, amount);


				response.sendRedirect("wallet.jsp");
			} else {
				response.sendRedirect("wallet.jsp?error=failed");
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("wallet.jsp?error=exception");
		}
	}
}