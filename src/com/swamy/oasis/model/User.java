package com.swamy.oasis.model;

public class User {
	
	private int id;
	private String username;
	private String password;
	private String Role;
	
	public User() {
		
	}
	
	public User(int id,String username,String password,String Role) {
		
		this.id=id;
		this.username=username;
		this.password=password;
		this.Role=Role;
		
		
	}

	public int getid() {
		return id;
	}
	public void setid() {
		this.id=id;
	
	}
	
	public String getusername() {
		return username;
	}
	public void setusername() {
		this.username=username;
	
	}
	
	public String getpassword() {
		return password;
	}
	public void setPassword() {
		this.password=password;
	
	}
	public String getRole() {
		return Role;
	}
	public void setRole() {
		this.Role=Role;
	
	}



}
