package com.nit.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.nit.bean.BookBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateBook")
public class UpdateBookServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		BookDAO dao = new BookDAO();

		// Fetch all books
		ArrayList<BookBean> bookList = dao.getBooks();
		req.setAttribute("booklist", bookList);

		// If user selected a book ID, fetch its details
		String bookIdStr = req.getParameter("bookid");
		if (bookIdStr != null && !bookIdStr.isEmpty()) {
			try {
				int bookId = Integer.parseInt(bookIdStr);
				BookBean selectedBook = dao.getBookById(bookId);
				req.setAttribute("selectedBook", selectedBook);
			} catch (NumberFormatException e) {
				req.setAttribute("msg", "❗ Invalid book ID format.");
			}
		}

		// If there's a status message from redirect, pass it to JSP
		String msg = req.getParameter("msg");
		if (msg != null && !msg.trim().isEmpty()) {
			req.setAttribute("msg", msg);
		}

		// Forward to JSP
		req.getRequestDispatcher("updateBook.jsp").forward(req, res);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {
			int bookId = Integer.parseInt(req.getParameter("bookId"));
			String name = req.getParameter("bookName");
			String author = req.getParameter("authorName");
			double price = Double.parseDouble(req.getParameter("bookPrice"));
			int qty = Integer.parseInt(req.getParameter("bookQuantity"));

			BookBean book = new BookBean(bookId, name, author, price, qty);
			BookDAO dao = new BookDAO();
			boolean updated = dao.update(book);

			if (updated) {
				res.sendRedirect("updateBook?msg=Book updated successfully with bookid=" + bookId);
			} else {
				res.sendRedirect("updateBook?msg=Failed to update book with bookid=" + bookId);
			}

		} catch (Exception e) {
			e.printStackTrace();
			res.sendRedirect("updateBook?msg=Something went wrong ❗");
		}

	}
}
