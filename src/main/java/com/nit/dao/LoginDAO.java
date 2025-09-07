package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.bean.AdminBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class LoginDAO {

	public AdminBean login(String name, String password, ServletContext context) {

		AdminBean ab = null;
		String selectSQL = "SELECT * FROM Admin WHERE username = ? AND password = ?";

		try (Connection con = DBUtil.getConnection(context); PreparedStatement ps = con.prepareStatement(selectSQL)) {
			ps.setString(1, name);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				ab = new AdminBean();
				ab.setName(rs.getString("username"));
				ab.setPassword(rs.getString("password"));
				ab.setfName(rs.getString("fname"));
				ab.setlName(rs.getString("lname"));
				ab.setEmail(rs.getString("email"));
				ab.setPhNo(rs.getString("phno"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ab;
	}
}