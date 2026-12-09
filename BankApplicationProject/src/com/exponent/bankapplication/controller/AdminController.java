package com.exponent.bankapplication.controller;

import java.util.Scanner;

import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.serviceimple.SBIImple;
import com.exponent.bankapplication.exceptionhandling.GlobalExceptionHandler;
import com.exponent.bankapplication.exceptionhandling.InvalidMenuChoiceException;

public class AdminController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		RBI rbi = new SBIImple(sc);

		boolean flag = true;

		System.out.println("========================================");
		System.out.println("           WELCOME TO SBI BANK          ");
		System.out.println("========================================");

		while (flag) {

			System.out.println("\n============= SBI MENU =============");
			System.out.println("1. Create Account");
			System.out.println("2. Show Account Details");
			System.out.println("3. Show Account Balance");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Update Account Details");
			System.out.println("7. Exit");
			System.out.println("===================================");
			System.out.print("Enter your choice (1-7): ");

			try {

				int choice = Integer.parseInt(sc.nextLine().trim());

				switch (choice) {

				case 1:
					rbi.createAccount();
					break;

				case 2:
					rbi.showAccountDetails();
					break;

				case 3:
					rbi.showAccountBalance();
					break;

				case 4:
					rbi.depositMoney();
					break;

				case 5:
					rbi.withdrawMoney();
					break;

				case 6:
					rbi.updateAccountDetails();
					break;

				case 7:
					flag = false;
					System.out.println("Exiting SBI Application...");
					break;

				default:
					throw new InvalidMenuChoiceException("Please select a menu option from 1 to 7.");
				}

			} catch (NumberFormatException e) {

				System.out.println("Invalid input. Enter numeric choice.");

			}
			catch (Exception e) {

				GlobalExceptionHandler.handleException(e);
			}
		}

		System.out.println("Thank you for banking. Please visit again!");

		sc.close();
	}
}