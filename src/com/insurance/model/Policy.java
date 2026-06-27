package com.insurance.model;

public class Policy {
	
	
	private String userId;
	private String policyId;
	
	
	private String policyName;
	private String policyType;
	private String policyNumber;
	
	private String startDate;
	private String endDate;
	
	private double coverageAmt;
	private double premiumAmt;
	
	private String policyStatus;

	public Policy(String userId, String policyId, String policyName, String policyType, String policyNumber,
			String startDate, String endDate, double coverageAmt, double premiumAmt, String policyStatus) {
		super();
		this.userId = userId;
		this.policyId = policyId;
		this.policyName = policyName;
		this.policyType = policyType;
		this.policyNumber = policyNumber;
		this.startDate = startDate;
		this.endDate = endDate;
		this.coverageAmt = coverageAmt;
		this.premiumAmt = premiumAmt;
		this.policyStatus = policyStatus;
		
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPolicyId() {
		return policyId;
	}

	public void setPolicyId(String policyId) {
		this.policyId = policyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public double getCoverageAmt() {
		return coverageAmt;
	}

	public void setCoverageAmt(double coverageAmt) {
		this.coverageAmt = coverageAmt;
	}

	public double getPremiumAmt() {
		return premiumAmt;
	}

	public void setPremiumAmt(double premiumAmt) {
		this.premiumAmt = premiumAmt;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

}
