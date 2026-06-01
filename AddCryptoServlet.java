package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.daoimpl.CryptoDaoImpl;
import com.univ.pojo.Crypto;


@WebServlet("/AddCryptoServlet")
public class AddCryptoServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String coinname = request.getParameter("coinname");
		String symbol = request.getParameter("symbol");
		double price = Double.parseDouble(request.getParameter("price"));
		
		Crypto c = new Crypto(0, coinname, symbol, price);
		
		CryptoDaoImpl dao = new CryptoDaoImpl();
		
		if(dao.addCrypto(c)) {
			response.sendRedirect("admincrypto.jsp?success=1");
		}
		else {
			response.getWriter().println("failed");
		}
     }
	


}
