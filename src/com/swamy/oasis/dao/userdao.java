package com.swamy.oasis.dao;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.swamy.oasis.database.DatabaseConnection;
import com.swamy.oasis.model.User;

public class UserDAO {
	
	
	//       ADD USER DAO LAYER
	
	
public void addUser(User user) {
	
    try{
    	Connection connection = DatabaseConnection.getConnection();

    	String sql = "INSERT INTO users(username, password, role) VALUES(?, ?, ?)";
    	
    	PreparedStatement ps= connection.prepareStatement(sql);
    	
    	ps.setString(1,user.getUsername());	
    	ps.setString(2,user.getPassword());
    	ps.setString(3,user.getRole());
    	
    	ps.executeUpdate();
    	
    	System.out.println("user added successfully");
    
	
  } catch (SQLException e) {
	  
	  e.printStackTrace();
	  
  }
}


//        VIEW ALL USER DAO LAYER

public void viewAllUser() {
	
	try {
		Connection connection= DatabaseConnection.getConnection();
		
		String sql= "SELECT * FROM users";
		
	    PreparedStatement ps= connection.prepareStatement(sql);
	    ResultSet rs= ps.executeQuery();
	    
	    while(rs.next()) {
	    	
	    	System.out.println("ID: " + rs.getInt("id"));
	    	System.out.println("Username: " + rs.getString("username"));
	    	System.out.println("Password: " + rs.getString("password"));
	    	System.out.println("Role: " + rs.getString("role"));
	    	System.out.println("----------------------------");
	    	
	    }
		
	}catch(SQLException e) {
		
		e.printStackTrace();
		
	}
    
	
}


//        UPDATE USER DAO LAYER

public void updateUser(User user) {
	
	try {
		Connection connection = DatabaseConnection.getConnection();
		
		String sql = "UPDATE users SET username=?, password=?, role=? WHERE id=?";
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1, user.getUsername());
		ps.setString(2, user.getPassword());
		ps.setString(3, user.getRole());
		ps.setInt(4, user.getId());
	    	
		int rows = ps.executeUpdate();

		if (rows > 0) {
		    System.out.println("User updated successfully.");
		} else {
		    System.out.println("User not found.");
		}
		
	}catch(SQLException e) {
		
		e.printStackTrace();
		
	}
	

}


//    DELETE USER DAO LAYER

public void deleteUser(int id) {
	
	try {

	    Connection connection = DatabaseConnection.getConnection();

	    String sql = "DELETE FROM users WHERE id=?";
	    
	    PreparedStatement ps = connection.prepareStatement(sql);
	    
	    ps.setInt(1, id);
	    int rows = ps.executeUpdate();
	    
	    if (rows > 0) {
	        System.out.println("User deleted successfully.");
	    } else {
	        System.out.println("User not found.");
	    }

	} catch (SQLException e) {

	    e.printStackTrace();

	}

}

}
