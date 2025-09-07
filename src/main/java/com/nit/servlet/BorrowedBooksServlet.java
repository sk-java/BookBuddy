package com.nit.servlet;

import java.io.IOException;
import java.util.List;

import com.nit.bean.StudentBean;
import com.nit.bean.StudentBooksBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/borrowedBooks")
public class BorrowedBooksServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		StudentBean student = (StudentBean) req.getSession().getAttribute("student");

		if (student == null) {
			resp.sendRedirect("studentLogin.jsp");
			return;
		}

		int studentId = student.getStudentId();
		BookDAO dao = new BookDAO();

		List<StudentBooksBean> borrowedBooks = dao.getBorrowedBooksByStudentId(studentId);

		req.setAttribute("borrowedBooks", borrowedBooks);

		// Optionally pass a success or info message from session
		String msg = (String) req.getSession().getAttribute("msg");
		if (msg != null) {
			req.setAttribute("msg", msg);
			req.getSession().removeAttribute("msg");
		}

		req.getRequestDispatcher("borrowedBooks.jsp").forward(req, resp);
	}
}
