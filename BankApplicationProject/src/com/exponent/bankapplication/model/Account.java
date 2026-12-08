package com.exponent.bankapplication.model;

import java.io.Serializable;

public class Account implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long accountNumber;
	private String name;
	private String adharCardNumber;
	private String panCardNumber;
	private long contact;
	private String email;
	private double accountBalance;

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accNumber) {
		this.accountNumber = accNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAdharCardNumber() {
		return adharCardNumber;
	}

	public void setAdharCardNumber(String adharCardNumber) {
		this.adharCardNumber = adharCardNumber;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contactNumber) {
		this.contact = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}

	public String getPanCardNumber() {
		return panCardNumber;
	}

	public void setPanCardNumber(String panCardNumber) {
		this.panCardNumber = panCardNumber;
	}

	@Override
	public String toString() {

		return "Account [accountNumber=" + accountNumber + ", name=" + name + ", adharCardNumber=" + adharCardNumber
				+ ", contact=" + contact + ", email=" + email + ", accountbalance=" + accountBalance + "]";
	}

}
