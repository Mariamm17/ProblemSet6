package edu.monmouth.campusvehicle;

//q1: checked exception class extending exception with default and string constructors
public class CampusVehicleException extends Exception {
	public CampusVehicleException() {
		super();
	}

	public CampusVehicleException(String message) {
		super(message);
	}

}
