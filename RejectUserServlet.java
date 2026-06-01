package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;

@WebServlet("/RejectUserServlet")
public class RejectUserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        UserInfoDaoImpl dao = new UserInfoDaoImpl();
        dao.rejectUser(id);
        

        response.sendRedirect("manageuser.jsp");
    }
}