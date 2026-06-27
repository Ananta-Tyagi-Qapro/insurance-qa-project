package com.insurance.model;

public class Claim {
	
	private String claimId;
	private String policyId;

	private String claimType;

	private double claimAmount;

	private String claimDate;

	private String claimStatus;

	public Claim(String claimId, String policyId, String claimType, double claimAmount, String claimDate,
			String claimStatus) {
		super();
		this.claimId = claimId;
		this.policyId = policyId;
		this.claimType = claimType;
		this.claimAmount = claimAmount;
		this.claimDate = claimDate;
		this.claimStatus = claimStatus;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public String getPolicyId() {
		return policyId;
	}

	public void setPolicyId(String policyId) {
		this.policyId = policyId;
	}

	public String getClaimType() {
		return claimType;
	}

	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}

	public double getClaimAmount() {
		return claimAmount;
	}

	public void setClaimAmount(double claimAmount) {
		this.claimAmount = claimAmount;
	}

	public String getClaimDate() {
		return claimDate;
	}

	public void setClaimDate(String claimDate) {
		this.claimDate = claimDate;
	}

	public String getClaimStatus() {
		return claimStatus;
	}

	public void setClaimStatus(String claimStatus) {
		this.claimStatus = claimStatus;
	}
	

}
