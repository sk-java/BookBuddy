package com.nit.servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;

import com.nit.bean.BookBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/removeBook")
public class RemoveBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		BookDAO dao = new BookDAO();

		ArrayList<BookBean> books = dao.getBooks();
		req.setAttribute("bookList", books);

		String bookIdStr = req.getParameter("bookid");
		if (bookIdStr != null && !bookIdStr.isEmpty()) {
			try {
				int bookId = Integer.parseInt(bookIdStr);
				BookBean book = dao.getBookById(bookId);
				req.setAttribute("bookdetails", book);
			} catch (NumberFormatException e) {
				req.setAttribute("errorMsg", "Invalid book ID format.");
			}
		}

		String msg = req.getParameter("msg");
		if (msg != null) {
			if (msg.contains("❗") || msg.contains("Failed"))
				req.setAttribute("errorMsg", msg);
			else
				req.setAttribute("successMsg", msg);
		}

		req.getRequestDispatcher("removeBook.jsp").forward(req, res);
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String bookIdStr = req.getParameter("bookid");
		String action = req.getParameter("action");

		if (bookIdStr == null || action == null) {
			res.sendRedirect("removeBook?msg=" + URLEncoder.encode("❗ Invalid request parameters.", "UTF-8"));
			return;
		}

		try {
			int bookId = Integer.parseInt(bookIdStr);
			BookDAO dao = new BookDAO();
			BookBean book = dao.getBookById(bookId);

			if (book == null) {
				res.sendRedirect("removeBook?msg=" + URLEncoder.encode("❗ Book not found.", "UTF-8"));
				return;
			}

			boolean success = false;
			String msg;

			switch (action) {
			case "decrease":
				if (book.getBookQuantity() > 1) {
					success = dao.updateBookQuantity(bookId, book.getBookQuantity() - 1);
					msg = success ? "➖ Removed 1 copy from \"" + book.getBookName() + "\"."
							: "❗ Failed to update quantity.";
				} else {
					success = dao.delete(bookId);
					msg = success ? "🗑️ Removed last copy of \"" + book.getBookName() + "\"." : "❗ Deletion failed.";
				}
				break;

			case "adjust":
				String qtyStr = req.getParameter("quantity");
				int qty = Integer.parseInt(qtyStr);

				if (qty < book.getBookQuantity()) {
					success = dao.updateBookQuantity(bookId, book.getBookQuantity() - qty);
					msg = success ? "✅ Removed " + qty + " copies of \"" + book.getBookName() + "\"."
							: "❗ Quantity update failed.";
				} else {
					success = dao.delete(bookId);
					msg = success ? "📦 Removed all " + qty + " copies of \"" + book.getBookName() + "\"."
							: "❗ Could not delete book.";
				}
				break;

			case "delete":
				success = dao.delete(bookId);
				msg = success ? "🗑️ Book \"" + book.getBookName() + "\" deleted successfully."
						: "❗ Failed to delete book.";
				break;

			default:
				msg = "❗ Unknown action.";
			}

			// Encode msg before sending in URL
			res.sendRedirect("removeBook?msg=" + URLEncoder.encode(msg, "UTF-8"));

		} catch (Exception e) {
			e.printStackTrace();
			res.sendRedirect("removeBook?msg=" + URLEncoder.encode("❗ An error occurred.", "UTF-8"));
		}
	}
}
