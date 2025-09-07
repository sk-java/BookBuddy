package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class StudentDAO {
	public static boolean updatePassword(int studentId, String newPassword, ServletContext context) {
		boolean success = false;
		try (Connection con = DBUtil.getConnection(context);
				PreparedStatement ps = con.prepareStatement("UPDATE student SET password = ? WHERE studentid = ?")) {
			ps.setString(1, newPassword);
			ps.setInt(2, studentId);
			int rows = ps.executeUpdate();
			success = (rows > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return success;
	}
}
