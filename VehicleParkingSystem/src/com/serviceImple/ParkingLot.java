package com.serviceImple;

import java.util.Scanner;

import com.model.Vehicle;
import com.service.Parking;
import com.validation.Validation;

public class ParkingLot implements Parking {

	private Vehicle[] arrayOfVehicles = new Vehicle[5];
	private int count = 0;
	Scanner sc = new Scanner(System.in);

	@Override
	public void addVehicle() {
		if (count >= 5) {
			System.out.println("You cannot add more than 5 vehicles");
		} else {
			Vehicle vehicle = new Vehicle();
			System.out.println("Enter vehicle Number:");
			String vehicleNumber = sc.next();
			if (Validation.validateVehicleNumber(vehicleNumber)) {
				vehicle.setVehicleNumber(vehicleNumber);
			} else {
				System.out.println("Vehicle Number Is Not In Format As RTO GuideLines ");
				return;
			}
			System.out.println("Enter your Name:");
			String ownerName = sc.next();
			Validation.validateOwnerName(ownerName);
			vehicle.setOwnerName(ownerName);
			System.out.println("Enter vehicle type:");
			String vehicleType = sc.next();
			vehicle.setVehicleType(vehicleType);
			arrayOfVehicles[count] = vehicle;
			count++;
			System.out.println("vehicle added successfully");
		}
	}

	@Override
	public void displayVehicles() {

		if (count == 0) {
			System.out.println("No Parked Vehicles");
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
			System.out.println("No Vehicles Parked");
			return;
		}

		System.out.println("Enter Vehicle Number:");
		String vehicleNumber = sc.nextLine();

		boolean found = false;

		for (int i = 0; i < count; i++) {

			Vehicle v = arrayOfVehicles[i];

			if (vehicleNumber.equalsIgnoreCase(v.getVehicleNumber())) {

				System.out.println(v.getOwnerName() + " | " + v.getVehicleNumber() + " | " + v.getVehicleType());

				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Vehicle Not Found");
		}
	}

	@Override
	public void countVehiclesByType() {
		if (count == 0) {
			System.out.println("No Parked Vehicles");
			return;
		}

		System.out.println("Enter Vehicle Type");
		String vehicleType = sc.nextLine();

		int total = 0;

		for (int i = 0; i < count; i++) {

			if (arrayOfVehicles[i].getVehicleType().equalsIgnoreCase(vehicleType)) {
				total++;
			}
		}

		System.out.println("Total Vehicles of Type " + vehicleType + ": " + total);
	}

}
