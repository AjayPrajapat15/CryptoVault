package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.univ.dao.TransactionDao;
import com.univ.dao.UserInfoDao;
import com.univ.daoimpl.TransactionDaoImpl;
import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;


@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			double amount = Double.parseDouble(request.getParameter("amount"));

			HttpSession session = request.getSession();
			UserInfo user = (UserInfo) session.getAttribute("user");

			double currentBalance = user.getBalance();

			
			if (amount > currentBalance) {
				response.sendRedirect("wallet.jsp?error=insufficient");
				return;
			}

			
			double newBalance = currentBalance - amount;

			UserInfoDaoImpl dao = new UserInfoDaoImpl();
			boolean status =dao.withdraw(user.getId(), amount);
			
			
			MailSender mail = new MailSender();
			mail.sendMail(
				    user.getEmail(),
				    "",               
				    "", 
				    "Withdrawal Successful",
				    "You have successfully withdrawn ₹" + amount +
				    "\nRemaining Balance: ₹" + newBalance
				);
			
			
			if (status) {
				
				user.setBalance(newBalance);
				session.setAttribute("user", user);
				
				TransactionDaoImpl tdao = new TransactionDaoImpl();
				tdao.addTransaction(user.getId(), 0, "WITHDRAW", 0, amount);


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