
package com.exponent.bankapplication.serviceimple;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.model.Constant;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.util.Util;
import com.exponent.bankapplication.validation.Validation;

public class SBIImple implements RBI {

	private boolean isAccountCreated = false;

	private Scanner scanner = new Scanner(System.in);

	private Account[] arrayOfAccounts = new Account[Constant.MAXSIZE];

	private int count = 0;

	public SBIImple() {
		readAccountsFromFile();
	}

	private Account findAccount(long accountNumber) {

		for (int i = 0; i < count; i++) {
			if (arrayOfAccounts[i].getAccountNumber() == accountNumber) {
				return arrayOfAccounts[i];
			}
		}

		return null;
	}

	private Account selectAccount() {

		if (!isAccountCreated) {
			System.out.println("No account exists. Please create an account.");
			return null;
		}

		while (true) {

			System.out.println("Enter Account Number:");

			String input = scanner.nextLine().trim();

			if (!input.matches("[0-9]{11}")) {
				System.out.println("Invalid account number.");
				continue;
			}

			long accountNumber = Long.parseLong(input);

			Account account = findAccount(accountNumber);

			if (account != null) {
				return account;
			}

			System.out.println("Account not found. Please try again.");
		}
	}

	private static void createFile(Account acc) {

		try {
			File file = new File("Accounts_Info.txt");

			FileOutputStream fos = new FileOutputStream(file, true);
			ObjectOutputStream oos;

			if (file.length() == 0) {
				oos = new ObjectOutputStream(fos);
			} else {
				oos = new ObjectOutputStream(fos) {
					@Override
					protected void writeStreamHeader() throws IOException {
						reset();
					}
				};
			}

			oos.writeObject(acc);
			oos.close();

			System.out.println("Account successfully added in file....");

		} catch (Exception e) {
			System.out.println("File Exception Catch Block");
			e.printStackTrace();
		}
	}

	@Override
	public void createAccount() {

		if (count >= Constant.MAXSIZE) {
			System.out.println("Cannot create more than " + Constant.MAXSIZE + " accounts.");
			return;
		}

		Account account = new Account();

		long accountNumber;

		do {
			accountNumber = Util.getAccountNumber();
		} while (findAccount(accountNumber) != null);

		account.setAccountNumber(accountNumber);

		System.out.println("Account Number: " + accountNumber);

		account.setName(Validation.getName());

		account.setAdharCardNumber(Validation.getAadharNumber());

		account.setPanCardNumber(Validation.getPanNumber());

		account.setContact(Validation.getContactNumber());

		account.setEmail(Validation.getEmail());

		double openingBalance;

		while (true) {

			openingBalance = Validation.getAmount("Enter opening balance (Minimum Rs.500):");

			if (openingBalance >= 500) {
				break;
			}

			System.out.println("Minimum opening balance is Rs.500.");
		}

		account.setAccountBalance(openingBalance);

		arrayOfAccounts[count] = account;
		createFile(account);
		count++;

		isAccountCreated = true;

		System.out.println("Account Created Successfully!");
	}

	private void readAccountsFromFile() {

		File file = new File("Accounts_Info.txt");

		if (!file.exists() || file.length() == 0) {
			System.out.println("No saved accounts found.");
			return;
		}

		try (FileInputStream fis = new FileInputStream(file); ObjectInputStream ois = new ObjectInputStream(fis)) {

			while (true) {

				Account account = (Account) ois.readObject();

				// Avoid duplicate account numbers
				if (findAccount(account.getAccountNumber()) == null) {

					if (count >= Constant.MAXSIZE) {
						System.out.println("Maximum account capacity reached.");
						break;
					}

					arrayOfAccounts[count] = account;
					count++;
				}
			}

		} catch (EOFException e) {
			// End of file reached normally
			System.out.println("Accounts loaded successfully.");

		} catch (Exception e) {
			System.out.println("Error reading account file.");
			e.printStackTrace();
		}

		isAccountCreated = count > 0;
	}

	@Override
	public void showAccountDetails() {

		if (!isAccountCreated) {
			System.out.println("No account found.");
			return;
		}

		System.out.println("\n========== SBI ACCOUNT DETAILS ==========");

		for (int i = 0; i < count; i++) {

			Account account = arrayOfAccounts[i];

			System.out.println("------------------------------------------");

			System.out.println("Account Number : " + account.getAccountNumber());

			System.out.println("Name           : " + account.getName());

			// Mask Aadhaar number for privacy
			String aadhaar = account.getAdharCardNumber();

			System.out.println("Aadhaar Number : " + "XXXX-XXXX-" + aadhaar.substring(8));

			System.out.println("PAN Number     : " + account.getPanCardNumber());

			System.out.println("Contact        : " + account.getContact());

			System.out.println("Email          : " + account.getEmail());

			System.out.println("Balance        : Rs." + account.getAccountBalance());

			System.out.println("------------------------------------------");
		}
	}

	@Override
	public void showAccountBalance() {

		Account account = selectAccount();

		if (account == null) {
			return;
		}

		System.out.println("Account Balance: Rs." + account.getAccountBalance());
	}

	@Override
	public void withdrawMoney() {

		Account account = selectAccount();

		if (account == null) {
			return;
		}

		double amount = Validation.getAmount("Enter withdrawal amount (Minimum Rs.500):");

		if (amount < 500) {
			System.out.println("Minimum withdrawal amount is Rs.500.");
			return;
		}

		double balance = account.getAccountBalance();

		if (amount > balance) {
			System.out.println("Insufficient balance.");
			return;
		}

		account.setAccountBalance(balance - amount);

		System.out.println("Withdrawal Successful!");

		System.out.println("Remaining Balance: Rs." + account.getAccountBalance());
	}

	@Override
	public void depositMoney() {

		Account account = selectAccount();

		if (account == null) {
			return;
		}

		double amount = Validation.getAmount("Enter deposit amount:");

		double balance = account.getAccountBalance();

		if (amount > Double.MAX_VALUE - balance) {
			System.out.println("Deposit amount exceeds allowed balance.");
			return;
		}

		account.setAccountBalance(balance + amount);

		System.out.println("Amount Deposited Successfully!");

		System.out.println("Updated Balance: Rs." + account.getAccountBalance());
	}

	@Override
	public void updateAccountDetails() {

		Account account = selectAccount();

		if (account == null) {
			return;
		}

		boolean flag = true;

		while (flag) {

			System.out.println("\n===== UPDATE ACCOUNT DETAILS =====");

			System.out.println("1. Update Name");
			System.out.println("2. Update Email");
			System.out.println("3. Update Contact Number");
			System.out.println("4. Exit");

			int choice = Validation.getInteger("Enter your choice:");

			switch (choice) {

			case 1:

				String newName = Validation.getName();

				if (newName.equalsIgnoreCase(account.getName())) {
					System.out.println("New name matches existing name.");
				} else {
					account.setName(newName);
					System.out.println("Name Updated Successfully!");
				}

				break;

			case 2:

				String newEmail = Validation.getEmail();

				if (newEmail.equalsIgnoreCase(account.getEmail())) {
					System.out.println("Email matches existing email.");
				} else {
					account.setEmail(newEmail);
					System.out.println("Email Updated Successfully!");
				}

				break;

			case 3:

				long newContact = Validation.getContactNumber();

				if (newContact == account.getContact()) {
					System.out.println("Contact number is unchanged.");
				} else {
					account.setContact(newContact);
					System.out.println("Contact Updated Successfully!");
				}

				break;

//			

			case 4:

				flag = false;

				System.out.println("Update menu closed.");

				break;

			default:

				System.out.println("Invalid choice. Please select 1-4.");
			}
		}
	}
}
