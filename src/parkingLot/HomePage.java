package parkingLot;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HomePage {

	public static void main(String[] args) {
		ParkingManager manager = new ParkingManager();

		List<ParkingFloor> floors = new ArrayList<>();
		floors.add(new ParkingFloor(1, 1, 1, 1));
		floors.add(new ParkingFloor(2, 1, 1, 2));
//		floors.add(new ParkingFloor(3, 1, 2, 1));
//		floors.add(new ParkingFloor(4, 1, 1, 1));

		manager.setParkingLot(ParkingLot.getInstance(floors));
		System.out.println("Parking Lot: " + manager.getParkingLot());
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("1-Book ticket\n2-Unpark\n3-Show Available Slots\n4-Exit");
			System.out.println("Enter your choice: ");
			int choice = scanner.nextInt();
			switch (choice) {
			case 1: {

				System.out.println("Vehicle No: ");
				int vehicleNo = scanner.nextInt();
				scanner.nextLine();
				System.out.println("Vehicle Type: ");
				String vehicleType = scanner.nextLine();
				VehicleType type = VehicleType.valueOf(vehicleType);
				Ticket ticket = manager.generateTicket(new Vehicle(type, vehicleNo));
				System.out.println(ticket);
				break;
			}
			case 2: {
				System.out.println("Ticket No: ");
				int ticketNo = scanner.nextInt();
				long fee = manager.unPark(ticketNo);
				System.out.println("Total Fee after unparking: " + fee);
				break;
			}
			case 3: {
				manager.showAvailableSlots();
				break;
			}
			case 4: {
				scanner.close();
				System.out.println("Exiting....");
				break;
			}
			}
			System.out.println("-------------------------------------");
		}
	}
}
