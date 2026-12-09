package com.exponent.bankapplication.exceptionhandling;

public class InvalidInputException extends RuntimeException {

	public InvalidInputException(String message) {
		super(message);
	}
}
