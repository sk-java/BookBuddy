package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.nit.bean.StudentBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class AdminDAO {

	public static List<StudentBean> getAllStudents(ServletContext context) {
		List<StudentBean> list = new ArrayList<>();

		try (Connection con = DBUtil.getConnection(context);
				PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				StudentBean s = new StudentBean();
				s.setStudentId(rs.getInt("studentid"));
				s.setFirstName(rs.getString("firstname"));
				s.setLastName(rs.getString("lastname"));
				s.setEmail(rs.getString("email"));
				s.setPhone(rs.getString("phone"));
				list.add(s);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
