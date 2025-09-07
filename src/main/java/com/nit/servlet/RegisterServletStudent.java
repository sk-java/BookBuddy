package com.nit.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.nit.bean.AdminBean;
import com.nit.bean.StudentBean;
import com.nit.dao.RegisterDAO;
import com.nit.dao.StudentRegisterDAO;

@WebServlet("/studentRegister")
public class RegisterServletStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegisterServletStudent() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StudentBean sb = new StudentBean();

		sb.setFirstName(request.getParameter("firstName"));
		sb.setLastName(request.getParameter("lastName"));
		sb.setFullName(request.getParameter("fullName"));
		sb.setEmail(request.getParameter("email"));
		sb.setPhone(request.getParameter("phone"));
		sb.setPassword(request.getParameter("password"));

		int k = new StudentRegisterDAO().insert(sb, getServletContext());

		if (k > 0) {
			request.setAttribute("success", "Registeration successful! Please login.");
			request.getRequestDispatcher("studentLogin.jsp").forward(request, response);
			;
		} else {
			request.setAttribute("error", "Registration failed. Try again.");
			request.getRequestDispatcher("error.jsp").forward(request, response);
		}
	}
}
