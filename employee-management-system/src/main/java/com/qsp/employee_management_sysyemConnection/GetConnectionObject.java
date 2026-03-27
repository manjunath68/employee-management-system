package com.qsp.employee_management_sysyemConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnectionObject {
	public static Connection getConnection() {

		String url = "jdbc:postgresql://localhost:5432/employee-management-system";
		String user = "postgres";
		String pwd = "test"; 
		try {
			Class.forName("org.postgresql.Driver");

			Connection con=DriverManager.getConnection(url, user, pwd);
			return con;
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) { 
			e.printStackTrace();
		}
		return null;
	}
}
