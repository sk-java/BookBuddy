package com.nit.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.nit.bean.BookBean;
import com.nit.bean.StudentBean;
import com.nit.bean.StudentBooksBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewAvailableBooks")
public class ViewAvailableBooksServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StudentBean student = (StudentBean) request.getSession().getAttribute("student");
		BookDAO dao = new BookDAO();

		List<BookBean> books = dao.getAvailableBooks();
		request.setAttribute("books", books);

		if (student != null) {
			List<Integer> currentlyBorrowedBookIds = dao.getCurrentlyBorrowedBookIds(student.getStudentId());
			request.setAttribute("borrowedBookIds", currentlyBorrowedBookIds);
		}

		request.getRequestDispatcher("viewAvailableBooks.jsp").forward(request, response);
	}
}
