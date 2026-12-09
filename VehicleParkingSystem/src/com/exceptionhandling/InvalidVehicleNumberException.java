package com.exceptionhandling;

public class InvalidVehicleNumberException extends RuntimeException {
	public InvalidVehicleNumberException(String message) {
		super(message);
	}
}
