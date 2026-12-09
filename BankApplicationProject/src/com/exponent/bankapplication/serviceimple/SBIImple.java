
package com.exponent.bankapplication.serviceimple;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

import com.exponent.bankapplication.exceptionhandling.AccountLimitExceededException;
import com.exponent.bankapplication.exceptionhandling.AccountNotFoundException;
import com.exponent.bankapplication.exceptionhandling.AccountPersistenceException;
import com.exponent.bankapplication.exceptionhandling.DuplicateAccountException;
import com.exponent.bankapplication.exceptionhandling.InsufficientBalanceException;
import com.exponent.bankapplication.exceptionhandling.InvalidAmountException;
import com.exponent.bankapplication.exceptionhandling.InvalidMenuChoiceException;
import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.model.Constant;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.util.Util;
import com.exponent.bankapplication.validation.Validation;

public class SBIImple implements RBI {

	public SBIImple(Scanner scanner) {
		this.scanner = scanner;
		Validation.setScanner(scanner);
		readAccountsFromFile();
	}

	private Scanner scanner = new Scanner(System.in);

	private Account[] arrayOfAccounts = new Account[Constant.MAXSIZE];

	private int count = 0;

	private Account findAccount(long accountNumber) {

		for (int i = 0; i < count; i++) {
			if (arrayOfAccounts[i].getAccountNumber() == accountNumber) {
				return arrayOfAccounts[i];
			}
		}

		return null;
	}

	private Account selectAccount() {

		if (count == 0) {
			throw new AccountNotFoundException("No accounts exist. Please create an account first.");
		}

		System.out.println("Enter Account Number:");

		String input = scanner.nextLine().trim();

		if (!input.matches("[0-9]{11}")) {
			throw new AccountNotFoundException("Invalid account number. Enter 11 digits.");
		}

		long accountNumber = Long.parseLong(input);

		Account account = findAccount(accountNumber);

		if (account == null) {
			throw new AccountNotFoundException("Account number " + accountNumber + " not found.");
		}

		return account;
	}

	private void saveAccountsToFile() {

		File file = new File("Accounts_Info.txt");

		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {

			for (int i = 0; i < count; i++) {
				oos.writeObject(arrayOfAccounts[i]);
			}

		} catch (IOException e) {

			throw new AccountPersistenceException("Unable to save account information.", e);
		}
	}

	@Override
	public void createAccount() {

		if (count >= Constant.MAXSIZE) {
			throw new AccountLimitExceededException("Maximum " + Constant.MAXSIZE + " accounts allowed.");
		}

		Account account = new Account();

		long accountNumber;

		do {
			accountNumber = Util.getAccountNumber();
		} while (findAccount(accountNumber) != null);

		if (findAccount(accountNumber) != null) {
			throw new DuplicateAccountException("Account number already exists.");
		}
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

		count++;

		System.out.println("Account Created Successfully!");
	}

	private void readAccountsFromFile() {

		File file = new File("Accounts_Info.txt");

		if (!file.exists() || file.length() == 0) {
			System.out.println("No saved accounts found.");
			return;
		}

		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {

			while (true) {

				Account account = (Account) ois.readObject();

				if (findAccount(account.getAccountNumber()) != null) {
					continue;
				}

				if (count >= Constant.MAXSIZE) {
					System.out.println("Maximum account capacity reached.");
					break;
				}

				arrayOfAccounts[count++] = account;
			}

		} catch (EOFException e) {
			e.getMessage();
		} catch (IOException | ClassNotFoundException e) {

			throw new AccountPersistenceException("Unable to read saved account information.", e);
		}
	}

	public void showAccountDetails() {

		if (count == 0) {
			System.out.println("No account found.");
			return;
		}

		System.out.println("\n========== SBI ACCOUNT DETAILS ==========");

		for (int i = 0; i < count; i++) {

			Account account = arrayOfAccounts[i];

			if (account == null) {
				continue;
			}

			System.out.println("------------------------------------------");
			System.out.println("Account Number : " + account.getAccountNumber());
			System.out.println("Name           : " + account.getName());

			// Mask Aadhaar number safely
			String aadhaar = account.getAdharCardNumber();

			if (aadhaar != null && aadhaar.length() == 12) {
				System.out.println("Aadhaar Number : XXXX-XXXX-" + aadhaar.substring(8));
			} else {
				System.out.println("Aadhaar Number : Invalid / Not Available");
			}

			System.out.println("PAN Number     : " + account.getPanCardNumber());
			System.out.println("Contact        : " + account.getContact());
			System.out.println("Email          : " + account.getEmail());
			System.out.println("Balance        : Rs. " + account.getAccountBalance());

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

		double amount = Validation.getAmount("Enter withdrawal amount (Minimum Rs.500):");

		if (amount < 500) {
			throw new InvalidAmountException("Minimum withdrawal amount is Rs.500.");
		}

		double balance = account.getAccountBalance();

		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient balance for this withdrawal.");
		}

		account.setAccountBalance(balance - amount);

		saveAccountsToFile();

		System.out.println("Withdrawal Successful!");
		System.out.println("Remaining Balance: Rs." + account.getAccountBalance());
	}

	@Override
	public void depositMoney() {

		Account account = selectAccount();

		double amount = Validation.getAmount("Enter deposit amount:");

		double balance = account.getAccountBalance();

		if (amount > Double.MAX_VALUE - balance) {
			throw new InvalidAmountException("Deposit exceeds maximum permitted balance.");
		}

		account.setAccountBalance(balance + amount);

		saveAccountsToFile();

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
					saveAccountsToFile();
					System.out.println("Name Updated Successfully!");
				}

				break;

			case 2:

				String newEmail = Validation.getEmail();

				if (newEmail.equalsIgnoreCase(account.getEmail())) {
					System.out.println("Email matches existing email.");
				} else {
					account.setEmail(newEmail);
					saveAccountsToFile();
					System.out.println("Email Updated Successfully!");
				}

				break;

			case 3:

				long newContact = Validation.getContactNumber();

				if (newContact == account.getContact()) {
					System.out.println("Contact number is unchanged.");
				} else {
					account.setContact(newContact);
					saveAccountsToFile();
					System.out.println("Contact Updated Successfully!");
				}

				break;

			case 4:

				flag = false;
				System.out.println("Update menu closed.");
				break;

			default:
				throw new InvalidMenuChoiceException("Choose a valid update option between 1 and 4.");
			}
		}
	}
}
