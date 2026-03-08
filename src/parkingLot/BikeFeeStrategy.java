package parkingLot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class BikeFeeStrategy implements FeeCalculationStrategy {

	private static final int BIKE_RATE = 10;

	@Override
	public long calculateFee(LocalDateTime entryTime, LocalDateTime exitTime) {
		long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
		long hours = (minutes + 59) / 60;

		return hours * BIKE_RATE;
	}
}
