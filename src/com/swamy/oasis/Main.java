package com.swamy.oasis;
import java.sql.Connection;
import com.swamy.oasis.database.DatabaseConnection;

public class Main {
	
public static void main(String [] args) {
	
	Connection connection = DatabaseConnection.getConnection();

    System.out.println("Database Connected Successfully");	
}
}
