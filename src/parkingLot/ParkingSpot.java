package parkingLot;

import java.util.concurrent.atomic.AtomicInteger;

public class ParkingSpot {

	private int spotId;
	private Vehicle vehicle;
	private VehicleType type;
	private boolean isFree;

	@Override
	public String toString() {
		return "ParkingSpot [spotId=" + spotId + ", vehicle=" + vehicle + ", type=" + type + ", isFree=" + isFree + "]";
	}

	public ParkingSpot(VehicleType type,int spotId) {
		super();
		this.type = type;
		this.spotId=spotId;
		this.isFree=true;
	}

	public int getSpotId() {
		return spotId;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public VehicleType getType() {
		return type;
	}

	public void setType(VehicleType type) {
		this.type = type;
	}

	public boolean isFree() {
		return isFree;
	}

	public void setFree(boolean isFree) {
		this.isFree = isFree;
	}
}
