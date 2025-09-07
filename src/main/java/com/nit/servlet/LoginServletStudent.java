package com.nit.servlet;

import java.io.IOException;

import com.nit.bean.StudentBean;
import com.nit.dao.StudentLoginDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/studentLogin")
public class LoginServletStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServletStudent() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		StudentBean sb = new StudentLoginDAO().login(email, password, getServletContext());

		System.out.println("Login attempt: " + email + ", Result: " + sb);

		if (sb != null) {
			HttpSession session = request.getSession();
			session.setAttribute("student", sb);
			session.setMaxInactiveInterval(30 * 60); // 30-minute session
			response.sendRedirect("studentDashboard.jsp");
		} else {
			request.setAttribute("errorMsg", "Invalid Student email or Password!");
			request.getRequestDispatcher("studentLogin.jsp").forward(request, response);
		}
	}

}
