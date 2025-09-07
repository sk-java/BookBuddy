package com.nit.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.nit.bean.BookBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	private void processRequest(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String button = request.getParameter("button");

		// You can move this DAO creation inside the if block if needed
		BookDAO bookDAO = new BookDAO();
		ArrayList<BookBean> bookList = bookDAO.getBooks();

		if ("Get All Books".equals(button) || "load".equals(button)) {
			request.setAttribute("bookList", bookList);
			request.getRequestDispatcher("./viewBooks.jsp").forward(request, response);
		} else {
			// default action
			request.setAttribute("bookList", bookList);
			request.getRequestDispatcher("./removeBook.jsp").forward(request, response);
		}
	}
}