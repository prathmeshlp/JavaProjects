package com.usermanagementsystem.exceptionhandling;

public class UserStorageFullException extends RuntimeException {
	public UserStorageFullException(String message) {
		super(message);
	}
}
