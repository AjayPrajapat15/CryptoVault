package com.univ.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;

@WebServlet("/UpdateUserServlet")
public class UpdateUserServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession();
        UserInfo u = (UserInfo) session.getAttribute("user");

        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phoneno = request.getParameter("phoneno");
       
        
    	u.setName(name);
        u.setEmail(email);
        u.setPhoneno(phoneno);

        
        UserInfoDaoImpl dao = new UserInfoDaoImpl();
        boolean status = dao.updateUser(u);

        if (status) {
        	   session.setAttribute("user", u);
            
        }
        session.setAttribute("msg", "Profile Updated Successfully!");
        response.sendRedirect("settings.jsp");
       
    }
   
}