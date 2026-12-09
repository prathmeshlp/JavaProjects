package com.exceptionhandling;

public class GlobalExceptionHandler {

	public static void handleException(Exception e) {

		if (e instanceof ParkingFullException) {

			System.out.println("Parking Error: " + e.getMessage());

		} else if (e instanceof VehicleNotFoundException) {

			System.out.println("Search Error: " + e.getMessage());

		} else if (e instanceof InvalidVehicleNumberException) {

			System.out.println("Vehicle Error: " + e.getMessage());

		} else if (e instanceof InvalidOwnerNameException) {

			System.out.println("Owner Error: " + e.getMessage());

		} else if (e instanceof InvalidMenuChoiceException) {

			System.out.println("Menu Error: " + e.getMessage());

		} else if (e instanceof DuplicateVehicleException) {

			System.out.println("Duplicate Error: " + e.getMessage());

		} else {

			System.out.println("Unexpected Error: " + e.getMessage());
			System.out.println("Please contact administrator.");
		}
	}
}
