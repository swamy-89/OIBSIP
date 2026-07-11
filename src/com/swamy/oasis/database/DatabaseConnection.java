package com.swamy.oasis.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	
	private static Connection connection;
	
	public static Connection getConnection() {
		
		try {
			if(connection == null){
				
				connection = DriverManager.getConnection(
					    "jdbc:postgresql://localhost:5432/online_exam_db",
					    "postgres",
					    "Swamy@123"
					);				
			}

		} catch (SQLException e) {

		    e.printStackTrace();

		}
		
		return connection;
	    
	}
}
