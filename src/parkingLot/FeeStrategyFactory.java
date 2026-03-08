package parkingLot;

public class FeeStrategyFactory {

	public static FeeCalculationStrategy getStrategy(VehicleType type) {
		switch (type) {
		case BIKE:
			return new BikeFeeStrategy();
		case CAR:
			return new CarFeeStrategy();
		case TRUCK:
			return new TruckFeeStrategy();
		}
		throw new IllegalArgumentException("Invalid type");
	}
}
