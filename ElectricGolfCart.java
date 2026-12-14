package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle{
	
	private int batteryLevel;

	// q5: constructor declares throws CampusVehicleException and lets exceptions pass through
	public ElectricGolfCart(int batteryLevel, String id, String location, boolean available, Color color)
			throws CampusVehicleException {
		super(id, location, available, color);
		setBatteryLevel(batteryLevel);
	}

	public int getBatteryLevel() {
		return batteryLevel;
	}

	// q3: setBatteryLevel throws CampusVehicleException if batteryLevel is less than 0 or greater than 100
	public void setBatteryLevel(int batteryLevel) throws CampusVehicleException {
		if (batteryLevel < 0 || batteryLevel > 100) {
			throw new CampusVehicleException("invalid battery level: must be between 0 and 100");
		}
		this.batteryLevel = batteryLevel;
	}

	// q6: checkOut throws CampusVehicleException with a message if checkout fails
	@Override
	public void checkOut() throws CampusVehicleException {
		if (!isAvailable()) {
			throw new CampusVehicleException("cannot check out " + getId() + ": already checked out");
		}
		if (batteryLevel <= 20) {
			throw new CampusVehicleException("cannot check out " + getId() + ": battery level too low");
		}
		super.checkOut();
	}

	@Override
	public String toString() {
		return super.toString() + " ElectricGolfCart [batteryLevel=" + batteryLevel + "]";
	}

}
