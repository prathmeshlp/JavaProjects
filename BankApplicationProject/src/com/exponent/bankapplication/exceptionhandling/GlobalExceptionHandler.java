package com.exponent.bankapplication.exceptionhandling;

public class GlobalExceptionHandler {

	public static void handleException(Exception e) {

		if (e instanceof AccountNotFoundException) {
			System.out.println("Account Error: " + e.getMessage());

		} else if (e instanceof AccountLimitExceededException) {
			System.out.println("Limit Error: " + e.getMessage());

		} else if (e instanceof InsufficientBalanceException) {
			System.out.println("Transaction Error: " + e.getMessage());

		} else if (e instanceof InvalidAmountException) {
			System.out.println("Amount Error: " + e.getMessage());

		} else if (e instanceof InvalidMenuChoiceException) {
			System.out.println("Menu Error: " + e.getMessage());

		} else if (e instanceof DuplicateAccountException) {
			System.out.println("Duplicate Error: " + e.getMessage());

		} else if (e instanceof AccountPersistenceException) {
			System.out.println("File Error: " + e.getMessage());

		} else {
			System.out.println("Unexpected Error: " + e.getMessage());
			System.out.println("Please contact administrator.");
		}
	}
}
