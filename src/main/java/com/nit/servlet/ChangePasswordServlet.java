package com.nit.servlet;

import com.nit.bean.StudentBean;
import com.nit.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/changePassword")
public class ChangePasswordServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		StudentBean student = (StudentBean) req.getSession().getAttribute("student");

		if (student == null) {
			res.sendRedirect("studentLogin.jsp");
			return;
		}

		String oldPwd = req.getParameter("oldPassword");
		String newPwd = req.getParameter("newPassword");
		String confirmPwd = req.getParameter("confirmPassword");

		String msg;

		if (!newPwd.equals(confirmPwd)) {
			msg = "❌ New passwords do not match!";
		} else if (!oldPwd.equals(student.getPassword())) {
			msg = "❌ Current password is incorrect!";
		} else {
			boolean updated = StudentDAO.updatePassword(student.getStudentId(), newPwd, getServletContext());

			if (updated) {
				student.setPassword(newPwd); // Update session
				msg = "✅ Password updated successfully!";
			} else {
				msg = "❌ Failed to update password.";
			}
		}

		req.setAttribute("msg", msg);
		req.getRequestDispatcher("changePassword.jsp").forward(req, res);
	}
}
