package com.univ.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.univ.daoimpl.UserInfoDaoImpl;
import com.univ.pojo.UserInfo;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UserInfo u = new UserInfo();
        u.setEmail(request.getParameter("email"));
        u.setPassword(request.getParameter("password"));

        UserInfoDaoImpl dao = new UserInfoDaoImpl();
        UserInfo user = dao.checkUserCredentials(u);

        if (user != null) {

            String status = user.getStatus();

            
            if ("approve".equalsIgnoreCase(status)) {

                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                
                response.sendRedirect("dashboard.jsp");
            }

            
            else if ("pending".equalsIgnoreCase(status)) {
                request.setAttribute("msg",
                        "Your account is pending approval by admin.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

           
            else if ("blocked".equalsIgnoreCase(status)) {
                request.setAttribute("msg",
                        "Your account has been blocked. Contact admin.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

            else {
                request.setAttribute("msg",
                        "Invalid account status. Contact support.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
     

        } else {
            request.setAttribute("msg", "Invalid Email or Password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}