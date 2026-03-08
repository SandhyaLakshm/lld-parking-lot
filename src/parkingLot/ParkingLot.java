package parkingLot;

import java.util.List;

public class ParkingLot {

	private static ParkingLot instance;
	private List<ParkingFloor> parkingFloors;

	@Override
	public String toString() {
		return "ParkingLot [parkingFloors=" + parkingFloors + "]";
	}

	private ParkingLot(List<ParkingFloor> parkingFloors) {
		super();
		this.parkingFloors = parkingFloors;
	}

	public static synchronized ParkingLot getInstance(List<ParkingFloor> parkingFloors) {
		if (instance == null) {
			instance = new ParkingLot(parkingFloors);
		}
		return instance;
	}

	public List<ParkingFloor> getParkingFloors() {
		return parkingFloors;
	}

	public void setParkingFloors(List<ParkingFloor> parkingFloors) {
		this.parkingFloors = parkingFloors;
	}
}
