package parkingLot;

import java.time.LocalDateTime;

public class Ticket {

	@Override
	public String toString() {
		return "Ticket [ticketId=" + ticketId + ", vehicle=" + vehicle + ", entryTime=" + entryTime + ", spot=" + spot
				+ ", floorNo=" + floorNo + "]";
	}

	private int ticketId;
	private Vehicle vehicle;
	private LocalDateTime entryTime;
	private ParkingSpot spot;
	private int floorNo;
//	private int spotId;

	public Ticket(int ticketId, Vehicle vehicle, LocalDateTime entryTime, ParkingSpot spot, int floorNo) {
		super();
		this.ticketId = ticketId;
		this.vehicle = vehicle;
		this.entryTime = entryTime;
		this.spot = spot;
		this.floorNo = floorNo;
	}

	public int getFloorNo() {
		return floorNo;
	}

	public void setFloorNo(int floorNo) {
		this.floorNo = floorNo;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public int getTicketId() {
		return ticketId;
	}

	public LocalDateTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalDateTime entryTime) {
		this.entryTime = entryTime;
	}

	public ParkingSpot getSpot() {
		return spot;
	}

	public void setSpot(ParkingSpot spot) {
		this.spot = spot;
	}

}
