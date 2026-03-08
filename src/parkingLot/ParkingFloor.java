package parkingLot;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingFloor {

	private int floorNo;
	private AtomicInteger spotId = new AtomicInteger(0);
	private List<ParkingSpot> parkingSpots;
	private int bikeSpots;
	private int carSpots;
	private int truckSpots;
	private boolean isBikeFull;
	private boolean isCarFull;
	private boolean isTruckFull;
	private ReentrantLock lock = new ReentrantLock();

	@Override
	public String toString() {
		return "ParkingFloor [floorNo=" + floorNo + ", parkingSpots=" + parkingSpots + ", bikeSpots=" + bikeSpots
				+ ", carSpots=" + carSpots + ", truckSpots=" + truckSpots + ", isBikeFull=" + isBikeFull
				+ ", isCarFull=" + isCarFull + ", isTruckFull=" + isTruckFull + "]";
	}

	public ParkingFloor(int floorNo, int bikeSpots, int carSpots, int truckSpots) {
		super();
		this.floorNo = floorNo;
		this.bikeSpots = bikeSpots;
		this.carSpots = carSpots;
		this.truckSpots = truckSpots;
		this.parkingSpots = new ArrayList<>();
		createSpots();
	}

	public boolean isBikeFull() {
		return isBikeFull;
	}

	public void setBikeFull(boolean isBikeFull) {
		this.isBikeFull = isBikeFull;
	}

	public boolean isCarFull() {
		return isCarFull;
	}

	public void setCarFull(boolean isCarFull) {
		this.isCarFull = isCarFull;
	}

	public boolean isTruckFull() {
		return isTruckFull;
	}

	public void setTruckFull(boolean isTruckFull) {
		this.isTruckFull = isTruckFull;
	}

	public void setParkingSpots(List<ParkingSpot> parkingSpots) {
		this.parkingSpots = parkingSpots;
	}

	public int getBikeSpots() {
		return bikeSpots;
	}

	public void setBikeSpots(int bikeSpots) {
		this.bikeSpots = bikeSpots;
	}

	public int getCarSpots() {
		return carSpots;
	}

	public void setCarSpots(int carSpots) {
		this.carSpots = carSpots;
	}

	public int getTruckSpots() {
		return truckSpots;
	}

	public void setTruckSpots(int truckSpots) {
		this.truckSpots = truckSpots;
	}

	public int getFloorNo() {
		return floorNo;
	}

	public void setFloorNo(int floorNo) {
		this.floorNo = floorNo;
	}

	public List<ParkingSpot> getParkingSpots() {
		return parkingSpots;
	}

	public boolean hasSpace(VehicleType type) {
		switch (type) {
		case BIKE:
			return !isBikeFull();
		case CAR:
			return !isCarFull();
		case TRUCK:
			return !isTruckFull();
		default:
			return false;
		}
	}

	public ParkingSpot bookSpot(Vehicle vehicle) {
		Optional<ParkingSpot> spotOpt = this.parkingSpots.stream()
				.filter(spt -> ((spt.getType().equals(vehicle.getType())) && (spt.isFree()))).findFirst();
		if (spotOpt.isPresent()) {
			lock.lock();
			try {
				switch (vehicle.getType()) {
				case BIKE: {
					if (this.bikeSpots > 0) {
						this.bikeSpots--;
					} else {
						return null;
					}
					if (this.bikeSpots == 0) {
						this.isBikeFull = true;
					}
					System.out.println(this.bikeSpots);
					break;
				}
				case CAR: {
					if (this.carSpots > 0) {
						this.carSpots--;
					} else {
						return null;
					}
					if (this.carSpots == 0) {
						this.isCarFull = true;
					}
					System.out.println(this.carSpots);
					break;
				}
				case TRUCK: {
					if (this.truckSpots > 0) {
						this.truckSpots--;
					} else {
						return null;
					}
					if (this.truckSpots == 0) {
						this.isTruckFull = true;
					}
					System.out.println(this.truckSpots);
					break;
				}
				}
				ParkingSpot spot = spotOpt.get();
				spot.setVehicle(vehicle);
				spot.setFree(false);
				return spot;
			} finally {
				lock.unlock();
			}
		}
		System.out.println("No Spot is available....");
		return null;
	}

	private void createSpots() {
		for (int i = 0; i < this.bikeSpots; i++) {
			ParkingSpot spot = new ParkingSpot(VehicleType.BIKE, spotId.incrementAndGet());
			parkingSpots.add(spot);
		}
		for (int i = 0; i < this.carSpots; i++) {
			ParkingSpot spot = new ParkingSpot(VehicleType.CAR, spotId.incrementAndGet());
			parkingSpots.add(spot);
		}
		for (int i = 0; i < this.truckSpots; i++) {
			ParkingSpot spot = new ParkingSpot(VehicleType.TRUCK, spotId.incrementAndGet());
			parkingSpots.add(spot);
		}
	}

	public void freeSpot(ParkingSpot spot) {
		lock.lock();
		try {
			switch (spot.getType()) {
			case BIKE: {
				this.bikeSpots++;
				isBikeFull = false;
				System.out.println(this.bikeSpots);
				break;
			}
			case CAR: {
				this.carSpots++;
				isCarFull = false;
				System.out.println(this.carSpots);
				break;
			}
			case TRUCK: {
				this.truckSpots++;
				isTruckFull = false;
				System.out.println(this.truckSpots);
				break;
			}
			}
			spot.setFree(true);
			spot.setVehicle(null);
		} finally {
			lock.unlock();
		}
	}

}
