package com.univ.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.univ.dao.TransactionDao;
import com.univ.daoimpl.TransactionDaoImpl;
import com.univ.pojo.Transaction;
import com.univ.pojo.UserInfo;

@WebServlet("/TransactionServlet")
public class TransactionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        UserInfo user = (UserInfo) session.getAttribute("user");

        // 🔒 Login check
        if (user == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getId();

        TransactionDao tdao = new TransactionDaoImpl();

        List<Transaction> list = tdao.getAllTransactions();

        req.setAttribute("transactions", list);

        req.getRequestDispatcher("transaction.jsp").forward(req, res);
    }
}