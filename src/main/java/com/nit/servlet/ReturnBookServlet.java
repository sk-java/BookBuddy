package com.nit.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.nit.bean.StudentBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/returnBook")
public class ReturnBookServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		int bookId = Integer.parseInt(req.getParameter("bookid"));
		StudentBean student = (StudentBean) req.getSession().getAttribute("student");

		if (student == null) {
			res.sendRedirect("studentLogin.jsp");
			return;
		}

		boolean success = false;

		try (Connection con = DBUtil.getConnection(getServletContext())) {
			con.setAutoCommit(false);

			// 1. Delete from studentbooks
			PreparedStatement ps1 = con.prepareStatement(
					"DELETE FROM studentbooks WHERE studentid = ? AND bookid = ? AND status = 'BORROWED'");
			ps1.setInt(1, student.getStudentId());
			ps1.setInt(2, bookId);
			int deleted = ps1.executeUpdate();

			// 2. Increase quantity if deleted
			if (deleted > 0) {
				PreparedStatement ps2 = con
						.prepareStatement("UPDATE bookdetails SET bookqty = bookqty + 1 WHERE bookid = ?");
				ps2.setInt(1, bookId);
				ps2.executeUpdate();

				con.commit();
				success = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (success) {
			req.getSession().setAttribute("msg", "Book returned successfully!");
		} else {
			req.getSession().setAttribute("msg", "Book return failed.");
		}

		// Use redirect instead of forward
		res.sendRedirect("borrowedBooks");

	}
}
