package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.nit.bean.AdminBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class RegisterDAO {

	public int insert(AdminBean ab, ServletContext context) {
		int k = 0;

		String insertSQL = "INSERT INTO admin (username, password, fname, lname, email, phno) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = DBUtil.getConnection(context); PreparedStatement ps = con.prepareStatement(insertSQL)) {
			ps.setString(1, ab.getName());
			ps.setString(2, ab.getPassword());
			ps.setString(3, ab.getfName());
			ps.setString(4, ab.getlName());
			ps.setString(5, ab.getEmail());
			ps.setString(6, ab.getPhNo());

			k = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return k;
	}
}