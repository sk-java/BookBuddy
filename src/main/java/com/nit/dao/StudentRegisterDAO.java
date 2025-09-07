package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.nit.bean.StudentBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class StudentRegisterDAO {

	public int insert(StudentBean sb, ServletContext context) {
		int k = 0;

		String insertSQL = "INSERT INTO student (fname, lname, fullname, email, phone, password) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = DBUtil.getConnection(context); PreparedStatement ps = con.prepareStatement(insertSQL)) {
			ps.setString(1, sb.getFirstName());
			ps.setString(2, sb.getLastName());
			ps.setString(3, sb.getFullName());
			ps.setString(4, sb.getEmail());
			ps.setString(5, sb.getPhone());
			ps.setString(6, sb.getPassword());

			k = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return k;
	}
}
