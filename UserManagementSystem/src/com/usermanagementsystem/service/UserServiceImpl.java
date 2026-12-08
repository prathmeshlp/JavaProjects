package com.usermanagementsystem.service;

import java.util.Scanner;
import java.util.UUID;

import com.usermanagementsystem.model.User;
import com.usermanagementsystem.util.Constant;
import com.usermanagementsystem.util.Validators;

public class UserServiceImpl implements UserService {
	private User[] users = new User[Constant.MAX_USERS];
	private int count = 0;

	private Scanner sc;

	public UserServiceImpl(Scanner sc) {
		this.sc = sc;
	}

	// Find user by UID
	private int findUserIndex(String uid) {

		for (int i = 0; i < count; i++) {
			if (users[i] != null && users[i].getUid().equalsIgnoreCase(uid.trim())) {
				return i;
			}
		}
		return -1;
	}

//	// Read positive integer
//	private int readUID(String message) {
//
//		while (true) {
//			System.out.print(message);
//
//			try {
//				int uid = Integer.parseInt(sc.nextLine());
//
//				if (uid > 0) {
//					return uid;
//				}
//
//				System.out.println("UID must be positive.");
//
//			} catch (NumberFormatException e) {
//				System.out.println("Please enter a valid integer.");
//			}
//		}
//	}

	private String generateUID() {
		return UUID.randomUUID().toString();
	}

	// Read validated name
	private String readName() {

		while (true) {
			System.out.print("Enter Name: ");
			String name = sc.nextLine().trim();

			if (Validators.validateName(name)) {
				return name;
			}

			System.out.println("Invalid name. Use letters and spaces only.");
		}
	}

	// Read validated address
	private String readAddress() {

		while (true) {
			System.out.print("Enter Address: ");
			String address = sc.nextLine().trim();

			if (Validators.validateAddress(address)) {
				return address;
			}

			System.out.println("Address cannot be empty.");
		}
	}

	// Read validated mobile number
	private String readMobile() {

		while (true) {
			System.out.print("Enter Mobile Number: ");
			String mobile = sc.nextLine().trim();

			if (Validators.validateMobile(mobile)) {
				return mobile;
			}

			System.out.println("Invalid mobile. Enter 10 digits starting with 6-9.");
		}
	}

	// Read validated Aadhaar
	private String readAadhaar() {

		while (true) {
			System.out.print("Enter Aadhaar Number: ");
			String aadhaar = sc.nextLine().trim();

			if (Validators.validateAadhaar(aadhaar)) {
				return aadhaar;
			}

			System.out.println("Invalid Aadhaar. Enter exactly 12 digits.");
		}
	}

	// Read validated PAN
	private String readPAN() {

		while (true) {
			System.out.print("Enter PAN Number: ");
			String pan = sc.nextLine().trim().toUpperCase();

			if (Validators.validatePAN(pan)) {
				return pan;
			}

			System.out.println("Invalid PAN. Format: ABCDE1234F");
		}
	}

	// Read validated email
	private String readEmail() {

		while (true) {
			System.out.print("Enter Email: ");
			String email = sc.nextLine().trim();

			if (Validators.validateEmail(email)) {
				return email;
			}

			System.out.println("Invalid email address.");
		}
	}

	// CREATE USER
	@Override
	public void createUser() {

		if (count == Constant.MAX_USERS) {
			System.out.println("Storage full, cannot add more users");
			return;
		}

		String uid = generateUID();

		if (findUserIndex(uid) != -1) {
			System.out.println("UID already exists.");
			return;
		}

		String name = readName();
		String address = readAddress();
		String mobile = readMobile();
		String aadhaar = readAadhaar();
		String pan = readPAN();
		String email = readEmail();

		User user = new User(uid, name, address, mobile, aadhaar, pan, email);

		users[count] = user;
		count++;

		System.out.println("User created successfully.");
	}

	// DISPLAY USERS
	@Override
	public void displayUserInfo() {

		if (count == 0) {
			System.out.println("No users found");
			return;
		}

		System.out.println("\n===== USER LIST =====");

		for (int i = 0; i < count; i++) {
			System.out.println(users[i]);
			System.out.println("-------------------------");
		}
	}

	// UPDATE USER
	@Override
	public void updateUserInfo() {

		if (count == 0) {
			System.out.println("No users found");
			return;
		}
		System.out.println("Enter users UUID for update  ");
		String uid = sc.next();

		int index = findUserIndex(uid);

		if (index == -1) {
			System.out.println("User not found.");
			return;
		}

		User user = users[index];

		System.out.println("Enter new details for UID: " + uid);

		user.setUname(readName());
		user.setAddress(readAddress());
		user.setMobileno(readMobile());
//		user.setAddharcard(readAadhaar());
//		user.setPancard(readPAN());
		user.setEmail(readEmail());

		System.out.println("User updated successfully.");
	}

	// DELETE USER
	@Override
	public void deleteUserInfo() {

		if (count == 0) {
			System.out.println("No users found");
			return;
		}

		System.out.println("Enter users UUID for delete....");
		String uid = sc.next();

		int index = findUserIndex(uid);

		if (index == -1) {
			System.out.println("User not found.");
			return;
		}

		// Shift remaining users to the left
		for (int i = index; i < count - 1; i++) {
			users[i] = users[i + 1];
		}

		// Remove duplicate reference at last position
		users[count - 1] = null;

		count--;

		System.out.println("User deleted successfully.");
	}
}