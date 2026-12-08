package com.usermanagementsystem.util;

import java.util.regex.Pattern;

public class Validators {

	// Name: letters and spaces only
	public static boolean validateName(String name) {
		return name != null && name.trim().matches("[A-Za-z ]{3,50}");
	}

	// Mobile: exactly 10 digits, starts with 6, 7, 8 or 9
	public static boolean validateMobile(String mobile) {
		return mobile != null && mobile.matches("[6-9][0-9]{9}");
	}

	// Aadhaar: exactly 12 digits
	public static boolean validateAadhaar(String aadhaar) {
		return aadhaar != null && aadhaar.matches("[2-9][0-9]{11}");
	}

	// PAN: 5 letters, 4 digits, 1 letter
	public static boolean validatePAN(String pan) {
		return pan != null && pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
	}

	// Email: contains @ and a dot after @
	public static boolean validateEmail(String email) {

		if (email == null || email.trim().isEmpty()) {
			return false;
		}

		return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email);
	}

	// Address must not be empty
	public static boolean validateAddress(String address) {
		return address != null && !address.trim().isEmpty();
	}
}
