package com.validation;

public class Validation {

	public static boolean validateVehicleNumber(String vehicleNumber) {
		return vehicleNumber != null && vehicleNumber.toUpperCase().matches("^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{4}$");
	}
}
