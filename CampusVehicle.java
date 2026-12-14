package edu.monmouth.campusvehicle;

public class CampusVehicle {
	
	private String id;
	private String location;
	private boolean available;
	private Color color;
	
	// q5: constructor declares throws CampusVehicleException and lets setter exceptions pass through
	public CampusVehicle(String id, String location, boolean available, Color color) throws CampusVehicleException {
		setId(id);
		setLocation(location);
		this.available = available;
		this.color = color;
	}
	
	public String getId() {
		return id;
	}

	// q2: setId throws CampusVehicleException with a message when id is invalid
	public void setId(String id) throws CampusVehicleException {
		if (id == null || id.trim().isEmpty()) {
			throw new CampusVehicleException("invalid id: cannot be null or empty");
		}
		this.id = id;
	}

	public String getLocation() {
		return location;
	}

	// q2: setLocation throws CampusVehicleException with a message when location is invalid
	public void setLocation(String location) throws CampusVehicleException {
		if (location == null || location.trim().isEmpty()) {
			throw new CampusVehicleException("invalid location: cannot be null or empty");
		}
		this.location = location;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	// q6: checkOut throws CampusVehicleException with a message if checkout fails
	public void checkOut() throws CampusVehicleException {
		if (!available) {
			throw new CampusVehicleException("cannot check out " + id + ": already checked out");
		}
		available = false;
	}

	@Override
	public String toString() {
		return "CampusVehicle [id=" + id + ", location=" + location + ", available=" + available + ", color=" + color + "]";
	}

}
