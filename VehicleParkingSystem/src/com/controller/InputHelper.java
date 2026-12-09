
package com.controller;

import java.util.Scanner;

import com.service.Parking;
import com.serviceImple.ParkingLot;
import com.exceptionhandling.InvalidMenuChoiceException;
import com.exceptionhandling.GlobalExceptionHandler;

public class InputHelper {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Parking parking = new ParkingLot(sc);

		int choice = 0;

		while (choice != 5) {

			System.out.println("\n--- Parking Lot Management System ---");
			System.out.println("1. Add Vehicle");
			System.out.println("2. Display All Vehicles");
			System.out.println("3. Search Vehicle by Number");
			System.out.println("4. Count Vehicles by Type");
			System.out.println("5. Exit");

			System.out.println("Enter your choice:");

			try {

				choice = Integer.parseInt(sc.nextLine());

				switch (choice) {

				case 1:
					parking.addVehicle();
					break;

				case 2:
					parking.displayVehicles();
					break;

				case 3:
					parking.searchVehicles();
					break;

				case 4:
					parking.countVehiclesByType();
					break;

				case 5:
					System.out.println("Exiting Parking Lot Management System...");
					break;

				default:
					throw new InvalidMenuChoiceException("Please enter a choice between 1 and 5.");
				}

			} catch (NumberFormatException e) {

				System.out.println("Invalid input. Please enter a numeric choice.");

			} catch (Exception e) {

				GlobalExceptionHandler.handleException(e);
			}
		}

		sc.close();
	}
}
