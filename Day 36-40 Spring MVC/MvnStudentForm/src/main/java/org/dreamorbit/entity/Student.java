package org.dreamorbit.entity;


public class Student {
	
	private String rollNum;
	private String name;
	private String password;
	private String phoneNum;
	private String email;
	private String marks;
	
	public Student(String rollNum, String name, String password, String phoneNum, String email, String marks) {
		super();
		this.rollNum = rollNum;
		this.name = name;
		this.password = password;
		this.phoneNum = phoneNum;
		this.email = email;
		this.marks = marks;
	}
	
	public Student() {
		super();
	}
	
	public String getRollNum() {
		return rollNum;
	}
	public void setRollNum(String rollNum) {
		this.rollNum = rollNum;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMarks() {
		return marks;
	}
	public void setMarks(String marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [rollNum=" + rollNum + ", name=" + name + ", password=" + password + ", phoneNum=" + phoneNum
				+ ", email=" + email + ", marks=" + marks + "]";
	}
	
	

}
