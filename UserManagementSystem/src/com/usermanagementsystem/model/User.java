package com.usermanagementsystem.model;

public class User {

	private String uid;
	private String uname;
	private String address;
	private String mobileno;
	private String addharcard;
	private String pancard;
	private String email;

	public User() {
	}

	public User(String uid, String uname, String address, String mobileno, String addharcard, String pancard,
			String email) {

		this.uid = uid;
		this.uname = uname;
		this.address = address;
		this.mobileno = mobileno;
		this.addharcard = addharcard;
		this.pancard = pancard;
		this.email = email;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobileno() {
		return mobileno;
	}

	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}

	public String getAddharcard() {
		return addharcard;
	}

	public void setAddharcard(String addharcard) {
		this.addharcard = addharcard;
	}

	public String getPancard() {
		return pancard;
	}

	public void setPancard(String pancard) {
		this.pancard = pancard;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "\nUser Details" + "\nUID        : " + uid + "\nName       : " + uname + "\nAddress    : " + address
				+ "\nMobile     : " + mobileno + "\nAadhaar    : " + addharcard + "\nPAN        : " + pancard
				+ "\nEmail      : " + email;
	}
}
