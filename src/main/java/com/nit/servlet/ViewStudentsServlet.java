package com.nit.servlet;

import java.io.IOException;
import java.util.List;

import com.nit.bean.StudentBean;
import com.nit.dao.AdminDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<StudentBean> students = AdminDAO.getAllStudents(getServletContext());
		request.setAttribute("students", students);
		request.getRequestDispatcher("viewStudents.jsp").forward(request, response);
	}
}
