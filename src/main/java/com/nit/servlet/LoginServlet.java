package com.nit.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.nit.bean.AdminBean;
import com.nit.dao.LoginDAO;

@WebServlet("/log")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String password = request.getParameter("password");

		AdminBean ab = new LoginDAO().login(name, password, getServletContext());

		System.out.println("Login attempt: " + name + ", Result: " + ab);

		if (ab != null) {
			HttpSession session = request.getSession();
			session.setAttribute("admin", ab);
			session.setMaxInactiveInterval(30 * 60); // 30-minute session
			response.sendRedirect("adminDashboard.jsp");
		} else {
			request.setAttribute("errorMsg", "Invalid Admin Name or Password!");
			request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
		}
	}

}
