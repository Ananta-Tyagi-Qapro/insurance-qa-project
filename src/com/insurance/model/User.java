package com.insurance.model;

public class User {
	
	private String userId;
	
	private String name;
	private String dob;
	private String gender;
	
	private String phoneNumber;
	private String email;
	private String address;
	
	private String idProofType;
	private String idProofNum;
	public User(String userId, String name, String dob, String gender, String phoneNumber, String email, String address,
			String idProofType, String idProofNum) {
		super();
		this.userId = userId;
		this.name = name;
		this.dob = dob;
		this.gender = gender;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.address = address;
		this.idProofType = idProofType;
		this.idProofNum = idProofNum;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getIdProofType() {
		return idProofType;
	}
	public void setIdProofType(String idProofType) {
		this.idProofType = idProofType;
	}
	public String getIdProofNum() {
		return idProofNum;
	}
	public void setIdProofNum(String idProofNum) {
		this.idProofNum = idProofNum;
	}

}
