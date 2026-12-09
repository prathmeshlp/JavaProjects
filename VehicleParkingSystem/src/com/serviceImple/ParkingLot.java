
package com.serviceImple;

import java.util.Scanner;

import com.model.Vehicle;
import com.service.Parking;
import com.validation.Validation;
import com.exceptionhandling.DuplicateVehicleException;
import com.exceptionhandling.InvalidOwnerNameException;
import com.exceptionhandling.InvalidVehicleNumberException;
import com.exceptionhandling.InvalidVehicleTypeException;
import com.exceptionhandling.ParkingFullException;
import com.exceptionhandling.VehicleNotFoundException;

public class ParkingLot implements Parking {

	private Vehicle[] arrayOfVehicles = new Vehicle[5];
	private int count = 0;

	private Scanner sc;

	public ParkingLot(Scanner sc) {
		this.sc = sc;
	}

	private boolean isVehicleExists(String vehicleNumber) {

		for (int i = 0; i < count; i++) {

			if (arrayOfVehicles[i].getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {

				return true;
			}
		}

		return false;
	}

	private String getValidVehicleType() {

		while (true) {

			Validation.displayVehicleTypes();

			System.out.println("Enter Vehicle Type Choice (1-5):");

			String input = sc.nextLine().trim();

			try {
				return Validation.validateVehicleType(input);
			} catch (InvalidVehicleTypeException e) {
				System.out.println(e.getMessage());
				
			}
		}
	}

	@Override
	public void addVehicle() {

		if (count >= arrayOfVehicles.length) {
			throw new ParkingFullException("Parking lot is full. Maximum 5 vehicles allowed.");
		}

		Vehicle vehicle = new Vehicle();

		// Vehicle Number Validation
		String vehicleNumber;

		while (true) {

			try {

				System.out.println("Enter Vehicle Number:");

				vehicleNumber = sc.nextLine().trim().toUpperCase();

				Validation.validateVehicleNumber(vehicleNumber);

				if (isVehicleExists(vehicleNumber)) {
					throw new DuplicateVehicleException("Vehicle number " + vehicleNumber + " is already registered.");
				}

				break;

			} catch (InvalidVehicleNumberException e) {

				System.out.println(e.getMessage());

			} catch (DuplicateVehicleException e) {

				System.out.println(e.getMessage());

			}
		}

		vehicle.setVehicleNumber(vehicleNumber);

		// Owner Name Validation
		String ownerName;

		while (true) {

			try {

				System.out.println("Enter Owner Name:");

				ownerName = sc.nextLine().trim();

				Validation.validateOwnerName(ownerName);

				break;

			} catch (InvalidOwnerNameException e) {

				System.out.println(e.getMessage());

			}
		}

		vehicle.setOwnerName(ownerName);
		String vehicleType = getValidVehicleType();
		vehicle.setVehicleType(vehicleType);

		arrayOfVehicles[count] = vehicle;
		count++;

		System.out.println("Vehicle added successfully.");
	}

	@Override
	public void displayVehicles() {

		if (count == 0) {
			System.out.println("No parked vehicles.");
			return;
		}

		for (int i = 0; i < count; i++) {

			Vehicle v = arrayOfVehicles[i];

			System.out.println(v.getVehicleNumber() + " | " + v.getOwnerName() + " | " + v.getVehicleType());
		}
	}

	@Override
	public void searchVehicles() {

		if (count == 0) {
			System.out.println("No vehicles parked.");
			return;
		}

		System.out.println("Enter Vehicle Number:");
		String vehicleNumber = sc.nextLine().trim().toUpperCase();

		for (int i = 0; i < count; i++) {

			Vehicle v = arrayOfVehicles[i];

			if (vehicleNumber.equalsIgnoreCase(v.getVehicleNumber())) {

				System.out.println(v.getOwnerName() + " | " + v.getVehicleNumber() + " | " + v.getVehicleType());

				return;
			}
		}

		throw new VehicleNotFoundException("Vehicle " + vehicleNumber + " not found.");
	}

	@Override
	public void countVehiclesByType() {

		if (count == 0) {
			System.out.println("No parked vehicles.");
			return;
		}

		String vehicleType = getValidVehicleType();
		int total = 0;

		for (int i = 0; i < count; i++) {

			if (arrayOfVehicles[i].getVehicleType().equalsIgnoreCase(vehicleType)) {
				total++;
			}
		}

		System.out.println("Total Vehicles of Type " + vehicleType + ": " + total);
	}
}
