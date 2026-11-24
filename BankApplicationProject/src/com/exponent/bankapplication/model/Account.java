package com.exponent.bankapplication.model;

public class Account {

	private long accountNumber;
	private String name;
	private String adharCardNumber;
	private String panCardNumber;
	private long contact;
	private String email;
	private double accountbalance;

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

	public double getAccountbalance() {
		return accountbalance;
	}

	public void setAccountbalance(double accountbalance) {
		this.accountbalance = accountbalance;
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
				+ ", contact=" + contact + ", email=" + email + ", accountbalance=" + accountbalance + "]";
	}

}
