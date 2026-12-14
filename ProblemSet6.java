package edu.monmouth.problemset6;

import java.time.LocalDate;
import edu.monmouth.campusvehicle.*;

// q7: verify constructors, checkOut methods, and invalid inputs with try and catch
public class ProblemSet6 {

	public static void main(String[] args) {
		CampusVehicle golfCart1 = null, golfCart2 = null, golfCart3 = null, maintenanceTruck1 = null,
				maintenanceTruck2 = null, maintenanceTruck3 = null, bicycle = null;

		// instantiate valid vehicles, print them, check them out, and print isAvailable()
		try {
			golfCart1 = new ElectricGolfCart(90, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
			golfCart2 = new ElectricGolfCart(80, "muGolf Cart 2", "Library", true, Color.GREEN);
			golfCart3 = new ElectricGolfCart(85, "muGolf Cart 3", "Library", true, Color.GREEN);
			maintenanceTruck1 = new MaintenanceTruck(LocalDate.now(), "muTruck 1", "Laurel Hall", true, Color.WHITE);
			maintenanceTruck2 = new MaintenanceTruck(LocalDate.of(2026, 12, 7), "muTruck 2", "Laurel Hall", true, Color.WHITE);
			maintenanceTruck3 = new MaintenanceTruck(LocalDate.of(2026, 12, 7), "muTruck 3", "Laurel Hall", true, Color.WHITE);
			bicycle = new CampusVehicle("muVehicle 1", "University Bluffs", true, Color.GREEN);

			System.out.println(golfCart1);
			System.out.println(golfCart2);
			System.out.println(golfCart3);
			System.out.println(maintenanceTruck1);
			System.out.println(maintenanceTruck2);
			System.out.println(maintenanceTruck3);
			System.out.println(bicycle);

			golfCart1.checkOut();
			System.out.println(golfCart1.isAvailable());
			golfCart2.checkOut();
			System.out.println(golfCart2.isAvailable());
			golfCart3.checkOut();
			System.out.println(golfCart3.isAvailable());
			maintenanceTruck1.checkOut();
			System.out.println(maintenanceTruck1.isAvailable());
			maintenanceTruck2.checkOut();
			System.out.println(maintenanceTruck2.isAvailable());
			maintenanceTruck3.checkOut();
			System.out.println(maintenanceTruck3.isAvailable());
			bicycle.checkOut();
			System.out.println(bicycle.isAvailable());
		} catch (CampusVehicleException e) {
			System.err.println("Cannot create a Campus Vehicle " + e.getMessage());
		}

		// attempt to check out each vehicle again in its own try/catch block
		try {
			golfCart1.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			golfCart2.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			golfCart3.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			maintenanceTruck1.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			maintenanceTruck2.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			maintenanceTruck3.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}
		try {
			bicycle.checkOut();
		} catch (CampusVehicleException e) {
			System.err.println("Cannot check out " + e.getMessage());
		}

		// test invalid values with try/catch
		CampusVehicle failureUseCase = null;
		try {
			failureUseCase = new CampusVehicle(null, "Campus Police", true, Color.GREEN);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("", "Campus Police", true, Color.GREEN);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("vehicle", null, true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("muVehicle", "", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new ElectricGolfCart(101, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new ElectricGolfCart(-9, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new ElectricGolfCart(90, "Golf Cart 1", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new ElectricGolfCart(90, "", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new MaintenanceTruck(null, "muTruck", "Laurel Hall", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new MaintenanceTruck(LocalDate.of(2027, 1, 1), "muTruck", "Laurel Hall", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
	}
}
