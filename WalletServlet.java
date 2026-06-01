package com.univ.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.univ.daoimpl.WalletDaoImpl;
import com.univ.pojo.UserInfo;
import com.univ.pojo.Wallet;


@WebServlet("/WalletServlet")
public class WalletServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
        UserInfo u = (UserInfo) session.getAttribute("user");

        if (u == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        WalletDaoImpl dao = new WalletDaoImpl();
        List<Wallet> list = dao.getWalletByUserId(u.getId());

        request.setAttribute("wallets", list);

        RequestDispatcher rd = request.getRequestDispatcher("wallet.jsp");
        rd.forward(request, response);
	}
	

}
