package com.exceptionhandling;

public class DuplicateVehicleException extends RuntimeException {

	public DuplicateVehicleException(String message) {
		super(message);
	}
}
