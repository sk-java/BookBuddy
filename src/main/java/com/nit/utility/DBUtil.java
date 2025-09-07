package com.nit.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import jakarta.servlet.ServletContext;

public class DBUtil {
	public static Connection getConnection(ServletContext context) throws Exception {
		Properties props = (Properties) context.getAttribute("DB_PROPS");
		Class.forName(props.getProperty("DB_DRIVER"));
		return DriverManager.getConnection(props.getProperty("DB_URL"), props.getProperty("DB_USN"),
				props.getProperty("DB_PWD"));
	}

}
