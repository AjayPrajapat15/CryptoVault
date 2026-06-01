package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.daoimpl.CryptoDaoImpl;

@WebServlet("/UpdateCryptoServlet")
public class UpdateCryptoServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        double price = Double.parseDouble(request.getParameter("price"));

        CryptoDaoImpl dao = new CryptoDaoImpl();

        if(dao.updatePrice(id, price)){
            response.sendRedirect("admincrypto.jsp");
        } else {
            response.getWriter().println("Update Failed");
        }
    }
}
