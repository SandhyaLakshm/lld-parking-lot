package parkingLot;

public class Vehicle {

	private VehicleType type;
	private int vehicleNo;

	@Override
	public String toString() {
		return "Vehicle [type=" + type + ", vehicleNo=" + vehicleNo + "]";
	}

	public Vehicle(VehicleType type, int vehicleNo) {
		super();
		this.type = type;
		this.vehicleNo = vehicleNo;
	}

	public VehicleType getType() {
		return type;
	}

	public void setType(VehicleType type) {
		this.type = type;
	}

	public int getVehicleNo() {
		return vehicleNo;
	}

	public void setVehicleNo(int vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

}
