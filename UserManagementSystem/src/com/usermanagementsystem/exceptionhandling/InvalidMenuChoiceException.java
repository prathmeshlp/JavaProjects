package com.usermanagementsystem.exceptionhandling;

public class InvalidMenuChoiceException extends RuntimeException {
	public InvalidMenuChoiceException(String message) {
		super(message);
	}
}
