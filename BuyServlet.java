package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.univ.dao.PortfolioDao;
import com.univ.daoimpl.CryptoDaoImpl;
import com.univ.daoimpl.PortfolioDaoImpl;
import com.univ.daoimpl.TransactionDaoImpl;
import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.Crypto;
import com.univ.pojo.UserInfo;

@WebServlet("/BuyServlet")
public class BuyServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        UserInfo u = (UserInfo) session.getAttribute("user");

        if (u == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int cryptoId = Integer.parseInt(request.getParameter("cryptoId"));
            double amount = Double.parseDouble(request.getParameter("amount"));

            CryptoDaoImpl cryptoDao = new CryptoDaoImpl();
            UserInfoDaoImpl userDao = new UserInfoDaoImpl();
            PortfolioDao pdao = new PortfolioDaoImpl();
            TransactionDaoImpl tdao = new TransactionDaoImpl();

            Crypto c = cryptoDao.getCryptoById(cryptoId);

            double totalPrice = c.getPrice() * amount;
            double balance = userDao.getBalance(u.getId());
            
            
            
            if (balance >= totalPrice) {

                
                boolean withdrawStatus = userDao.withdraw(u.getId(), totalPrice);

                if (withdrawStatus) {

                    
                    pdao.addOrUpdate(u.getId(), cryptoId, amount, c.getPrice());
                    
                    
                    
                    tdao.addTransaction(u.getId(), cryptoId, "BUY", amount, c.getPrice());

                    
                    double newBalance = userDao.getBalance(u.getId());
                    u.setBalance(newBalance);
                    session.setAttribute("user", u);

                    response.sendRedirect("markets.jsp?msg=buy_success");

                } else {
                    response.sendRedirect("markets.jsp?msg=failed");
                }

            } else {
                response.sendRedirect("markets.jsp?msg=low_balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error in Buy");
        }
    }
}