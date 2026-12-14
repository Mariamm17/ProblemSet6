package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {
	
	private LocalDate lastCheckUp;

	// q5: constructor declares throws CampusVehicleException and lets exceptions pass through
	public MaintenanceTruck(LocalDate lastCheckUp, String id, String location, boolean available, Color color)
			throws CampusVehicleException {
		super(id, location, available, color);
		setLastCheckUp(lastCheckUp);
	}

	public LocalDate getLastCheckUp() {
		return lastCheckUp;
	}

	// q4: setLastCheckUp throws CampusVehicleException if lastCheckUp is null or in the future
	public void setLastCheckUp(LocalDate lastCheckUp) throws CampusVehicleException {
		if (lastCheckUp == null) {
			throw new CampusVehicleException("invalid lastCheckUp: cannot be null");
		}
		if (lastCheckUp.isAfter(LocalDate.now())) {
			throw new CampusVehicleException("invalid lastCheckUp: cannot be in the future");
		}
		this.lastCheckUp = lastCheckUp;
	}

	// q6: checkOut throws CampusVehicleException with a message if checkout fails
	@Override
	public void checkOut() throws CampusVehicleException {
		if (!isAvailable()) {
			throw new CampusVehicleException("cannot check out " + getId() + ": already checked out");
		}
		if (lastCheckUp.isBefore(LocalDate.now().minusDays(10))) {
			throw new CampusVehicleException("cannot check out " + getId() + ": lastCheckUp is too old");
		}
		super.checkOut();
	}

	@Override
	public String toString() {
		return super.toString() + " MaintenanceTruck [lastCheckUp=" + lastCheckUp + "]";
	}
}
