package com.swamy.oasis.model;

public class Result {

	private int id;
	private int userid;
	private int score;
	
	public Result() {
		
	}
	
	public Result(int id,int userid, int score) {
		this.id= id;
		this.userid= userid;
		this.score=score;
	}
	
	public int getid() {
		return id;
	}
	public void setid() {
		this.id=id;
		
	}
	
	public int getuserid() {
		return userid;
	}
	public void setuserid() {
		this.userid=userid;
		
	}
	
	public int getscore() {
		return score;
	}
	public void setscore() {
		this.score=score;
	}
	
}
