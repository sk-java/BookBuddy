package com.nit.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.nit.bean.StudentBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/borrowBook")
public class BorrowBookServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bookIdStr = req.getParameter("bookid");

		if (bookIdStr == null || bookIdStr.trim().isEmpty()) {
			resp.sendRedirect("viewAvailableBooks?error=missing_bookid");
			return;
		}

		try {
			int bookId = Integer.parseInt(bookIdStr);
			HttpSession session = req.getSession();
			StudentBean student = (StudentBean) session.getAttribute("student");

			if (student != null) {
				int studentId = student.getStudentId();
				BookDAO dao = new BookDAO();

				// Check if already borrowed
				if (dao.isAlreadyBorrowed(bookId, studentId)) {
					resp.sendRedirect("viewAvailableBooks");
					return;
				}

				boolean success = dao.borrowBook(bookId, studentId);

				if (success) {
					session.setAttribute("successBookId", bookId);

					List<Integer> borrowedBooks = (List<Integer>) session.getAttribute("borrowedBooks");
					if (borrowedBooks == null)
						borrowedBooks = new ArrayList<>();
					if (!borrowedBooks.contains(bookId)) {
						borrowedBooks.add(bookId);
						session.setAttribute("borrowedBooks", borrowedBooks);
					}
				}

				resp.sendRedirect("viewAvailableBooks");
			} else {
				resp.sendRedirect("studentLogin.jsp");
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.sendRedirect("viewAvailableBooks?error=server_error");
		}
	}
}
