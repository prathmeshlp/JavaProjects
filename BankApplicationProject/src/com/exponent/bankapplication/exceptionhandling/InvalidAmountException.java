package com.exponent.bankapplication.exceptionhandling;

public class InvalidAmountException extends RuntimeException {

	public InvalidAmountException(String message) {
		super(message);
	}
}
