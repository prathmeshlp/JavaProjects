package com.exponent.bankapplication.controller;

import java.util.Scanner;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.serviceimple.SBIImple;

public class AdminController {

	public static void main(String[] args) {

		System.out.println("========================================");
		System.out.println("           WELCOME TO SBI BANK          ");
		System.out.println("========================================");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;

		RBI rbi = new SBIImple();

		while (flag) {

			System.out.println("\n========================================");
			System.out.println("               SBI MENU                ");
			System.out.println("========================================");
			System.out.println("  1. Create Account");
			System.out.println("  2. Show Account Details");
			System.out.println("  3. Show Account Balance");
			System.out.println("  4. Deposit Money");
			System.out.println("  5. Withdraw Money");
			System.out.println("  6. Update Account Details");
			System.out.println("  7. Exit");
			System.out.println("========================================");
			System.out.println("Enter your choice in between 1 to 7");
			int choice = 0;
			try {
				choice = sc.nextInt();
			} catch (Exception e) {
				e.printStackTrace();
			}
			sc.nextLine();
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
				break;
			default:
				System.out.println("Invalid choice. Please select 1-7.");
				break;
			}
		}
		System.out.println("Thank you for banking,please visit again!!");
		sc.close();

	}

}
