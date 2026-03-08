package parkingLot;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingManager {

	private ParkingLot parkingLot;
	private Map<Integer, Ticket> tickets;
	private final AtomicInteger ticketId = new AtomicInteger(0);

	public ParkingLot getParkingLot() {
		return parkingLot;
	}

	public void setParkingLot(ParkingLot parkingLot) {
		this.parkingLot = parkingLot;
		this.tickets = new ConcurrentHashMap<>();
	}

	public Ticket generateTicket(Vehicle vehicle) {

		Optional<ParkingFloor> floorOpt = parkingLot.getParkingFloors().stream()
				.filter(flr -> flr.hasSpace(vehicle.getType())).findFirst();
		if (floorOpt.isPresent()) {
			ParkingFloor floor = floorOpt.get();
			ParkingSpot spot = floor.bookSpot(vehicle);
			if (spot != null) {
				Ticket ticket = new Ticket(ticketId.incrementAndGet(), vehicle, LocalDateTime.now(), spot,
						floor.getFloorNo());
				tickets.put(ticket.getTicketId(), ticket);
				return ticket;
			}
		}

		System.out.println("No Free Space...");
		return null;
	}

	private long calculateFee(VehicleType type, LocalDateTime startTime) {
		FeeCalculationStrategy strategy = FeeStrategyFactory.getStrategy(type);
		return strategy.calculateFee(startTime, LocalDateTime.now());
	}

	public long unPark(int ticketId) {

		Ticket ticket = tickets.get(ticketId);
		ParkingFloor floor = parkingLot.getParkingFloors().stream()
				.filter(flr -> flr.getFloorNo() == ticket.getFloorNo()).findFirst().get();
		ParkingSpot spot = floor.getParkingSpots().stream()
				.filter(spt -> spt.getSpotId() == ticket.getSpot().getSpotId()).findFirst().get();
		floor.freeSpot(spot);
		return calculateFee(ticket.getVehicle().getType(), ticket.getEntryTime());
	}

	public void showAvailableSlots() {
		parkingLot.getParkingFloors().stream().forEach(flr -> {
			int floorNo = flr.getFloorNo();
			for (ParkingSpot spot : flr.getParkingSpots()) {
				if (spot.isFree()) {
					System.out.println("Floor No: " + floorNo + " ParkingSpot :" + spot);
				}
				System.out.println("-------------------------------------");
			}
		});
	}
}
