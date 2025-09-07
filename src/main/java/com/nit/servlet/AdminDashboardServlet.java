package com.nit.servlet;

import java.io.IOException;

import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		BookDAO dao = new BookDAO();
		int totalBooks = dao.getTotalBooksCount();

		request.setAttribute("totalBooks", totalBooks);

		request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
	}
}
