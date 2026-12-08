package com.usermanagementsystem.exceptionhandling;

public class GlobalExceptionHandler {
	public static void handleException(Exception e) {

		if (e instanceof UserNotFoundException) {
			System.out.println("User Error: " + e.getMessage());

		} else if (e instanceof UserStorageFullException) {
			System.out.println("Storage Error: " + e.getMessage());

		} else if (e instanceof InvalidMenuChoiceException) {
			System.out.println("Input Error: " + e.getMessage());

		} else {
			System.out.println("Unexpected Error: " + e.getMessage());
			System.out.println("Please contact administrator.");
		}
	}
}
