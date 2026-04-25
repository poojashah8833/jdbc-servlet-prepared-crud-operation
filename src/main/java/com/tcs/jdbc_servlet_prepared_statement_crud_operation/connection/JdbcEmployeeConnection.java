package com.tcs.jdbc_servlet_prepared_statement_crud_operation.connection;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class JdbcEmployeeConnection {
	
	public static Connection createJdbcEmployeeConnection()
	{
		//step-1 Register Driver
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			//step-2 create connection
			String url = "jdbc:mysql://localhost:3306/jdbc-m17";
			String username = "root";
			String password = "root";
			
		return DriverManager.getConnection(url, username, password);
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		
		}
	}

}


