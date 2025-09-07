package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.bean.StudentBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class StudentLoginDAO {

	public StudentBean login(String name, String password, ServletContext context) {

		StudentBean sb = null;
		String selectSQL = "SELECT * FROM student WHERE email = ? AND password = ?";

		try (Connection con = DBUtil.getConnection(context); PreparedStatement ps = con.prepareStatement(selectSQL)) {
			ps.setString(1, name);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				sb = new StudentBean();
				sb.setStudentId(rs.getInt("studentid"));
				sb.setFirstName(rs.getString("fname"));
				sb.setLastName(rs.getString("lname"));
				sb.setFullName(rs.getString("fullname"));
				sb.setEmail(rs.getString("email"));
				sb.setPhone(rs.getString("phone"));
				sb.setPassword(rs.getString("password"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return sb;
	}
}
