package com.nit.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.nit.bean.AdminBean;
import com.nit.dao.RegisterDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		AdminBean ab = new AdminBean();

		ab.setName(request.getParameter("name"));
		ab.setPassword(request.getParameter("password"));
		ab.setfName(request.getParameter("fName"));
		ab.setlName(request.getParameter("lName"));
		ab.setEmail(request.getParameter("email"));
		ab.setPhNo(request.getParameter("phNo"));

		int k = new RegisterDAO().insert(ab, getServletContext());

		if (k > 0) {
			request.setAttribute("successMsg", "Registeration successful! Please login.");
			request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
			;
		} else {
			request.setAttribute("errormsg", "Registration failed. Try again.");
			request.getRequestDispatcher("error.jsp").forward(request, response);
		}
	}

}
