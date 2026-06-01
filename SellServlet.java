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

@WebServlet("/SellServlet")
public class SellServlet extends HttpServlet {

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

            
            double userQty = pdao.getQuantity(u.getId(), cryptoId);
            
           

           
            if (userQty >= amount) {

                
                boolean sellStatus = pdao.sellCrypto(u.getId(), cryptoId, amount);

                if (sellStatus) {

                    
                    userDao.deposit(u.getId(), totalPrice);
                    
                    
                    tdao.addTransaction(u.getId(), cryptoId, "BUY", amount, c.getPrice());

                   
                    double newBalance = userDao.getBalance(u.getId());
                    u.setBalance(newBalance);
                    session.setAttribute("user", u);

                    response.sendRedirect("markets.jsp?msg=sell_success");

                } else {
                    response.sendRedirect("markets.jsp?msg=failed");
                }

            } else {
               
                response.sendRedirect("markets.jsp?msg=no_crypto");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error in Sell");
        }
    }
}