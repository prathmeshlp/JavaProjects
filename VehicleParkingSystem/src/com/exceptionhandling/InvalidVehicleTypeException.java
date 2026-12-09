package com.exceptionhandling;

public class InvalidVehicleTypeException extends RuntimeException {
	public InvalidVehicleTypeException(String message) {
		super(message);
	}
}
