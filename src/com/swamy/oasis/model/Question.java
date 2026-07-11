package com.swamy.oasis.model;

public class Question {

	private int id;
	private String question;
	private String optionA;
	private String optionB;
	private String optionC;
    private String optionD;
    
    private String correctAns;
    
    public Question()
    {
    	
    }
    
    public Question(int id,String question,String optionA,String optionB,String optionC,String optionD,String correctAns) {
    	
    	this.id=id;
    	this.question=question;
    	this.optionA=optionA;
    	this.optionB=optionB;
    	this.optionC= optionC;
    	this.optionD=optionD;
    	this.correctAns= correctAns;
    	
    	
    }
    
    public int getid() {
    	return id;
    	
    }
    public void setid() {
    	this.id=id;
    	
    }
    public String getquestion() {
    	return question;
    	
    }
    public void setquestion() {
    	this.question=question;
    	
    }
    public String getoptionA() {
    	return optionA;
    	
    }
    public void setoptionA() {
    	this.optionA=optionA;
    	
    }
    public String getoptionB() {
    	return optionB;
    	
    }
    public void setoptionB() {
    	this.optionB=optionB;
    	
    }
    public String getoptionC() {
    	return optionC;
    	
    }
    public void setoptionC() {
    	this.optionC=optionC;
    	
    }
    public String getoptionD() {
    return optionD;
    }
    public void setoptionD() {
    	this.optionD=optionD;
    	
    }
    public String getcorrectAns() {
    	return correctAns;
    	
    }
    public void setcorrectAns() {
    	this.correctAns=correctAns;
    	
    }
    
    
	
}
