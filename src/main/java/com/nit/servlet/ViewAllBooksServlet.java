package com.nit.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.nit.bean.BookBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewAllBooks")
public class ViewAllBooksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// Handles GET request to load and display all books
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {
			// Fetch book list from DAO
			BookDAO dao = new BookDAO();
			ArrayList<BookBean> books = dao.getBooks();

			// Set attribute to share with JSP
			req.setAttribute("booklist", books);

			// Forward to JSP
			req.getRequestDispatcher("viewAllBooks.jsp").forward(req, res);
		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("errorMsg", "Unable to load book list. Please try again later.");
			req.getRequestDispatcher("viewAllBooks.jsp").forward(req, res);
		}
	}
}
