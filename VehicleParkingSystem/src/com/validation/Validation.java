package com.validation;

public class Validation {

	public static boolean validateVehicleNumber(String vehicleNumber) {
		return vehicleNumber != null && vehicleNumber.toUpperCase().matches("^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{4}$");
	}

	public static String validateOwnerName(String ownerName) {
		while (true) {
			String nameRegex = "[a-zA-Z]";
			if (ownerName.matches(nameRegex)) {
				return ownerName;
			}
			System.out.println("Invalid OwnerName...Pls Try Again!");
		}
	}
}
