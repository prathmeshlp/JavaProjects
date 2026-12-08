
package com.exponent.bankapplication.validation;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Validation {

	static Scanner sc = new Scanner(System.in);

	public static String getName() {
		while (true) {
			System.out.println("Enter your full name:");
			String name = sc.nextLine().trim();

			if (name.matches("[A-Za-z ]{3,50}")) {
				return name;
			}

			System.out.println("Invalid name. Use alphabets only (3-50 characters).");
		}
	}

	public static String getAadharNumber() {
		while (true) {
			System.out.println("Enter your 12-digit Aadhaar Number:");
			String aadhaar = sc.nextLine().trim();

			if (aadhaar.matches("[2-9][0-9]{11}")) {
				return aadhaar;
			}

			System.out.println("Invalid Aadhaar number.");
		}
	}

	public static String getPanNumber() {
		while (true) {
			System.out.println("Enter your PAN Number:");
			String pan = sc.nextLine().trim().toUpperCase();

			if (pan.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
				return pan;
			}

			System.out.println("Invalid PAN. Example: ABCDE1234F");
		}
	}

	public static long getContactNumber() {
		while (true) {
			System.out.println("Enter your 10-digit Contact Number:");
			String contact = sc.nextLine().trim();

			if (contact.matches("[6-9][0-9]{9}")) {
				return Long.parseLong(contact);
			}

			System.out.println("Invalid Indian mobile number.");
		}
	}

	public static String getEmail() {
		while (true) {
			System.out.println("Enter your Email:");
			String email = sc.nextLine().trim();

			if (Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email)) {
				return email;
			}

			System.out.println("Invalid email address.");
		}
	}

	public static double getAmount(String message) {
		while (true) {
			System.out.println(message);

			String input = sc.nextLine().trim();

			if (input.matches("[0-9]+(\\.[0-9]{1,2})?")) {
				double amount = Double.parseDouble(input);

//				Accepted amount
//				123
//				0
//				5
//				12.3
//				12.34
//				999.99
//				1000.5

				if (Double.isFinite(amount) && amount > 0) {
					return amount;
				}
			}

			System.out.println("Invalid amount. Enter a positive amount.");
		}
	}

	public static int getInteger(String message) {
		while (true) {
			System.out.println(message);
			String input = sc.nextLine().trim();

			if (input.matches("[0-9]+")) {
				return Integer.parseInt(input);
			}

			System.out.println("Please enter a valid number.");
		}
	}
}
