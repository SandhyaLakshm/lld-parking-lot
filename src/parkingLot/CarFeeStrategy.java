package parkingLot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class CarFeeStrategy implements FeeCalculationStrategy {

	private static final int CAR_RATE = 20;

	@Override
	public long calculateFee(LocalDateTime entryTime, LocalDateTime exitTime) {
		long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
		long hours = (minutes + 59) / 60;

		return hours * CAR_RATE;
	}

}
