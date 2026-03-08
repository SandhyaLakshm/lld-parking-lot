package parkingLot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class TruckFeeStrategy implements FeeCalculationStrategy {

	private static final int TRUCK_RATE = 40;

	@Override
	public long calculateFee(LocalDateTime entryTime, LocalDateTime exitTime) {
		long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
		long hours = (minutes + 59) / 60;

		return hours * TRUCK_RATE;
	}
}
