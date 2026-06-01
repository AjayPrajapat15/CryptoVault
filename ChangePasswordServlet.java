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

@WebServlet("/ChangePasswordServlet")
public class ChangePasswordServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


		HttpSession session = request.getSession();

		int userId = ((UserInfo)session.getAttribute("user")).getId();

		String oldPass = request.getParameter("oldPassword");
		String newPass = request.getParameter("newPassword");

		UserInfoDaoImpl dao = new UserInfoDaoImpl();

		
		UserInfo user = dao.getUserById(userId);

		if(user.getPassword().equals(oldPass)) {

		   
		    boolean f = dao.updatePassword(userId, newPass);

		    if(f){
		        session.setAttribute("msg", "Password changed successfully!");
		    } else {
		        session.setAttribute("msg", "Something went wrong!");
		    }

		} else {
		   
		    session.setAttribute("msg", "Old password incorrect!");
		}

		response.sendRedirect("settings.jsp");
	}
}