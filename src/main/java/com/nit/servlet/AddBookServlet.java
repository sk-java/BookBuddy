package com.nit.servlet;

import java.io.IOException;

import com.nit.bean.BookBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			BookBean book = new BookBean();

			book.setBookId(Integer.parseInt(request.getParameter("bookId")));
			book.setBookName(request.getParameter("bookName"));
			book.setAuthorName(request.getParameter("authorName"));
			book.setBookPrice(Double.parseDouble(request.getParameter("bookPrice")));
			book.setBookQuantity(Integer.parseInt(request.getParameter("bookQuantity")));

			boolean success = new BookDAO().insert(book);
			if (success) {
				request.setAttribute("msg", "✅ Book added successfully!");
			} else {
				request.setAttribute("errorMsg", "❌ Failed to add book. Please try again.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("errorMsg", "⚠️ Invalid input or server error.");
		}

		// Always forward back to the form
		request.getRequestDispatcher("addBook.jsp").forward(request, response);
	}
}
