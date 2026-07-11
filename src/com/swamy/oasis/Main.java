package com.swamy.oasis;
import java.sql.Connection;

import com.swamy.oasis.dao.UserDAO;
import com.swamy.oasis.database.DatabaseConnection;
import com.swamy.oasis.model.User;

public class Main {
	
public static void main(String [] args) {
	
	Connection connection = DatabaseConnection.getConnection();
	
	////    ADD USER    ////// 
	
	
	
//	User user= new User();
	
//	user.setUsername("Swamy");
//	user.setPassword("123456");
//	user.setRole("ADMIN");
//	
//	UserDAO userDAO = new UserDAO();
	
	//userDAO.addUser(user);
	
	
	/////  VIEW ALL USER  ////
	
	
	
//	userDAO.viewAllUser();
	
	
	//// UPDATE THE USER ////
	
	
	
	
	User user = new User();

	user.setId(1);
	user.setUsername("Swamy Kumar");
	user.setPassword("987654");
	user.setRole("ADMIN");

//	UserDAO userDAO = new UserDAO();

//userDAO.updateUser(user);
//	userDAO.viewAllUser();
	
    


///     DELETE THE USER FROM TABLE


UserDAO userDAO = new UserDAO();
userDAO.deleteUser(1);

userDAO.viewAllUser();


          

}
}
