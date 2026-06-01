package com.univ.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/MailServlet")
public class MailServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String to = request.getParameter("email");
		String cc = request.getParameter("ccemail");
		String bcc = request.getParameter("bccemail");
		String subject = request.getParameter("subject");
		String content = request.getParameter("content");
		
		MailSender send = new MailSender();
		send.sendMail(to,cc,bcc,subject,content);
		
		RequestDispatcher rd = 
				request.getRequestDispatcher("/sendmail.jsp");
		rd.forward(request, response);
	}

}