package com.nit.servlet;

import java.io.IOException;

import com.nit.bean.StudentBean;
import com.nit.dao.BookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/studentDashboard")
public class StudentDashboardServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		StudentBean student = (StudentBean) req.getSession().getAttribute("student");

		if (student == null) {
			res.sendRedirect("studentLogin.jsp");
			return;
		}

		int studentId = student.getStudentId();
		int borrowedCount = BookDAO.getBorrowedBookCount(getServletContext(), studentId); // You must implement this
//        int overdueCount = BookDAO.getOverdueBookCount(studentId);    // Optional

		req.setAttribute("borrowedCount", borrowedCount);
//        req.setAttribute("overdueCount", overdueCount);
		req.getRequestDispatcher("studentDashboard.jsp").forward(req, res);
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doGet(req, res); // Optional if needed
	}
}
