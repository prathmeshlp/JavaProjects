package com.exponent.bankapplication.serviceimple;

import java.util.Scanner;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.util.Util;
import com.exponent.bankapplication.validation.Validation;

public class SBIImple implements RBI {

	boolean isAccountCreated = false;
	Account account = new Account();
	Scanner scanner = new Scanner(System.in);

	@Override
	public void createAccount() {
//		System.out.println("Enter your acc number:");
//		long accNumber = scanner.nextLong();
		long accNumber = Util.getAccountNumber();
		account.setAccountNumber(accNumber);

		System.out.println("Enter your name");
		String name = scanner.next();
		account.setName(name);
		System.out.println("Enter your Addhar Card Number");
		String adharNumber = scanner.next();
		account.setAdharCardNumber(adharNumber);
		System.out.println("Enter your Pan Card Number");
		String panNumber = scanner.next();
		account.setPanCardNumber(panNumber);
		System.out.println("Enter your email");
		String emailId = scanner.next();
		account.setEmail(emailId);
		System.out.println("Enter your contact Number");
		long contactNumber = Validation.getContactNumber();
		account.setContact(contactNumber);
		System.out.println("Enter openeing amount");
		account.setAccountbalance(scanner.nextDouble());
		isAccountCreated = true;
		System.out.println("Account Created Successfully");

	}

	@Override
	public void showAccountDetails() {

		if (isAccountCreated) {
//			if (account.getAccountNumber() == 0) {
//				System.out.println("No account has been created yet.");
//				return;
//			}
//
//			System.out.println("Enter your account number:");
//			long accNo = scanner.nextLong();

//			if (accNo != account.getAccountNumber()) {
//				System.out.println("Account does not exist.");
//				return;
//			}

			System.out.println("\n==============================================");
			System.out.println("           SBI BANK - ACCOUNT DETAILS");
			System.out.println("==============================================");

			System.out.println("Account Number : " + account.getAccountNumber());
			System.out.println("Account Holder : " + account.getName());
			System.out.println("Aadhaar        : " + account.getAdharCardNumber());
			System.out.println("PAN            : " + account.getPanCardNumber());
			System.out.println("Contact        : " + account.getContact());
			System.out.println("Email          : " + account.getEmail());

			System.out.println("----------------------------------------------");

			System.out.println("Balance        :" + account.getAccountbalance());

			System.out.println("==============================================");
		} else {
			System.out.println("Account is not created,please create one");
//			createAccount();

		}
	}

	@Override
	public void showAccountBalance() {
		if (isAccountCreated) {
//			System.out.println("Enter your account Number");
//			long accNo = scanner.nextLong();
//			if (accNo == account.getAccountNumber()) {
			System.out.println(account.getAccountbalance());
//			} else {
//				System.out.println("Account doesnt exist");
//			}
		} else {
			System.out.println("Account is not created,please create one");
//			createAccount();
		}
	}

	@Override
	public void withdrawMoney() {

		if (isAccountCreated) {
			System.out.println("Enter withdraw amount:");
			double amount = scanner.nextDouble();

			double balance = account.getAccountbalance();

			if (amount <= 0) {
				System.out.println("Withdrawal amount must be greater than 0");
				return;
			}

			if (amount < 500) {
				System.out.println("Minimum withdrawal amount is 500");
				return;
			}

			if (amount > balance) {
				System.out.println("Insufficient balance");
				return;
			}

			account.setAccountbalance(balance - amount);

			System.out.println("Money withdrawn successfully");
			System.out.println("Remaining balance: " + account.getAccountbalance());
		} else {
			System.out.println("Account is not created,please create one");
//			createAccount();
		}
	}

	@Override
	public void depositMoney() {

		if (isAccountCreated) {
			System.out.println("Enter amount to be deposited:");
			double depositAmount = scanner.nextDouble();

			if (depositAmount <= 0) {
				System.out.println("Deposit amount must be greater than 0");
				return;
			}

			double balance = account.getAccountbalance();

			account.setAccountbalance(balance + depositAmount);

			System.out.println("Amount deposited successfully");
			System.out.println("Updated balance: " + account.getAccountbalance());
		} else {
			System.out.println("Account is not created,please create one");
//			createAccount();
		}
	}

	@Override
	public void updateAccountDetails() {

		if (isAccountCreated) {
			Boolean flag = true;
			while (flag) {

				System.out.println("Enter your choice to update the details");
				System.out.println("1:Name");
				System.out.println("2:Email");
				System.out.println("3:Contact Number");
				System.out.println("4:Exit");
				int choice = scanner.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter you new name:");
					String oldName = scanner.next();
					String userName = account.getName();
					if (oldName.length() == 0) {
						System.out.println("Name should not be empty");
					} else if (oldName.equals(userName)) {
						System.out.println("New Name is matches with old name");
					}
					account.setName(oldName);
					System.out.println("Name updated successfully");
					break;
				case 2:
					System.out.println("Enter you new email:");
					String newEmail = scanner.next();
					String oldEmail = account.getEmail();
					if (newEmail.length() == 0) {
						System.out.println("Email should not be empty");
					} else if (newEmail == oldEmail) {
						System.out.println("New Email is matches with old name");
					}
					account.setEmail(newEmail);
					System.out.println("Email updated successfully");
					break;
				case 3:
					System.out.println("Enter you new contact Number");
					long newContactNumber = scanner.nextLong();
					long oldContactNumber = account.getContact();
					// if (newContactNumber == 0) {
					// System.out.println("Email should not be empty");
					// } else
					if (newContactNumber == oldContactNumber) {
						System.out.println("New Contact Number is matches with old Number");
					}
					account.setContact(newContactNumber);
					System.out.println("Contact Number updated successfully");
					break;
				case 4:
					flag = false;
					break;
				default:
					System.out.println("You have entered wrong input please try again letter");
					flag = false;
				}

			}
		} else {
			System.out.println("Account is not created,Please create one");
//			createAccount();
		}

	}

}
