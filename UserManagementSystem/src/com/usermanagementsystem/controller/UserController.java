package com.usermanagementsystem.controller;

import java.util.Scanner;

import com.usermanagementsystem.exceptionhandling.GlobalExceptionHandler;
import com.usermanagementsystem.exceptionhandling.InvalidMenuChoiceException;
import com.usermanagementsystem.service.UserService;
import com.usermanagementsystem.service.UserServiceImpl;

public class UserController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		UserService service = new UserServiceImpl(sc);

		int choice = 0;

		do {

			System.out.println("\n===== USER MANAGEMENT SYSTEM =====");
			System.out.println("1. Create User");
			System.out.println("2. Display User");
			System.out.println("3. Update User");
			System.out.println("4. Delete User");
			System.out.println("5. Exit");

			System.out.print("Enter your choice: ");

			try {

				choice = Integer.parseInt(sc.nextLine());

				switch (choice) {

				case 1:
					service.createUser();
					break;

				case 2:
					service.displayUserInfo();
					break;

				case 3:
					service.updateUserInfo();
					break;

				case 4:
					service.deleteUserInfo();
					break;

				case 5:
					System.out.println("Exiting application...");
					break;

				default:
					throw new InvalidMenuChoiceException("Please select a valid option between 1 and 5.");
				}

			} catch (NumberFormatException e) {

				System.out.println("Invalid input. Please enter a number.");

			} catch (Exception e) {

				GlobalExceptionHandler.handleException(e);
			}

		} while (choice != 5);

		sc.close();
	}
}