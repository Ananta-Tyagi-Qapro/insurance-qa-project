package com.insurance.app;

import com.insurance.model.User;
import com.insurance.model.Policy;
import com. insurance.model.Claim;
public class Main {

	    public static void main(String[] args) {

	        User u = new User(
	            "U01",
	            "Ananta",
	            "01-01-2000",
	            "M",
	            "9999999999",
	            "a@mail.com",
	            "Kanpur",
	            "Aadhar",
	            "1234"
	        );

	        System.out.println(u.getName());
	        System.out.println(u.getAddress());
	        System.out.println(u.getDob());
	        System.out.println(u.getEmail());
	        System.out.println(u.getGender());
	        System.out.println(u.getIdProofNum());
	        System.out.println(u.getIdProofType());
	        System.out.println(u.getUserId());
	        System.out.println(u.getPhoneNumber());
	        System.out.println("     ");
	        
	        
	        Policy p = new Policy(
	        		"U001",
	        	    "P001",
	        	    "Health Shield",
	        	    "Health",
	        	    "POL123",
	        	    "01-01-2026",
	        	    "01-01-2027",
	        	    500000,
	        	    12000,
	        	    "Active"
	        	);
	        System.out.println(p.getPolicyName());
	        System.out.println(p.getPolicyType());
	        System.out.println(p.getPolicyStatus());qqq
	        System.out.println(p.getCoverageAmt());
	        System.out.println(p.getEndDate());
	        System.out.println(p.getPolicyId());
	        System.out.println(p.getPolicyNumber());
	        System.out.println(p.getPremiumAmt());
	        System.out.println(p.getStartDate());
	        System.out.println(p.getUserId());
	        System.out.println("     ");
	        
	        Claim c = new Claim(
	        	    "C001",
	        	    "P001",
	        	    "Hospitalization",
	        	    25000,
	        	    "20-06-2026",
	        	    "Submitted"
	        	);
	        
	        System.out.println(c.getClaimId());
	        System.out.println(c.getClaimType());
	        System.out.println(c.getClaimStatus());
	        System.out.println(c.getClaimAmount());
	        System.out.println(c.getClaimDate());
	        System.out.println(c.getPolicyId());
	    }
	}

