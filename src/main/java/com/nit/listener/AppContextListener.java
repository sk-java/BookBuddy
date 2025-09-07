package com.nit.listener;

import java.io.InputStream;
import java.util.Properties;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {
	public void contextInitialized(ServletContextEvent sce) {
		try (InputStream in = getClass().getClassLoader().getResourceAsStream("db.properties")) {
			Properties props = new Properties();
			props.load(in);
			sce.getServletContext().setAttribute("DB_PROPS", props);
			System.out.println("DB properties loaded ✅");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void contextDestroyed(ServletContextEvent sce) {
		System.out.println("Shutting down...");
	}
}
