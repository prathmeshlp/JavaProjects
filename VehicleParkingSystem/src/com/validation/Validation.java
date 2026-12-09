package com.validation;

import com.exceptionhandling.InvalidOwnerNameException;
import com.exceptionhandling.InvalidVehicleNumberException;
import com.exceptionhandling.InvalidVehicleTypeException;

public class Validation {

	private static final String[] VEHICLE_TYPES = { "Car", "Bike", "Bus", "Truck", "Auto" };
	
	

	public static boolean validateVehicleNumber(String vehicleNumber) {

		if (vehicleNumber == null || !vehicleNumber.toUpperCase().matches("^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{4}$")) {

			throw new InvalidVehicleNumberException("Invalid vehicle number. Expected format like MH12AB1234");
		}

		return true;
	}

	public static String validateOwnerName(String ownerName) {

		if (ownerName == null || !ownerName.matches("[a-zA-Z ]{3,50}")) {

			throw new InvalidOwnerNameException("Owner name must contain 3 to 50 letters and spaces.");
		}

		return ownerName;
	}

	public static void displayVehicleTypes() {

		System.out.println("Select Vehicle Type:");

		for (int i = 0; i < VEHICLE_TYPES.length; i++) {
			System.out.println((i + 1) + ". " + VEHICLE_TYPES[i]);
		}
	}

	public static String validateVehicleType(String input) {

		int choice;

		try {
			choice = Integer.parseInt(input);
		} catch (NumberFormatException e) {
			throw new InvalidVehicleTypeException("Invalid input. Please enter a number between 1 and 5.");
		}

		if (choice < 1 || choice > VEHICLE_TYPES.length) {
			throw new InvalidVehicleTypeException("Invalid choice. Please select between 1 and 5.");
		}

		return VEHICLE_TYPES[choice - 1];
	}
}
