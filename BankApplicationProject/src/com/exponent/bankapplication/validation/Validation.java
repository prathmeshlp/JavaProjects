package com.exponent.bankapplication.validation;

import java.util.Scanner;

public class Validation {

	static Scanner sc = new Scanner(System.in);

	public static long getContactNumber() {
		System.out.println("Enter your 10 Digit Contact Number");
		long contactNumber = sc.nextLong();
		if (contactNumber > 6000000000l && contactNumber < 9000000000l) {
			return contactNumber;
		} else {
			System.out.println("Invalid Number");
			return getContactNumber();
		}
	}

}
