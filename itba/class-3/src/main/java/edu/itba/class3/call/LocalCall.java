package edu.itba.class3.call;

public class LocalCall extends Call {
	private static final double COST = 0.2;

	public LocalCall(int originCountryCode, int originAreaCode, int originPhoneNumber, int destinationCountryCode,
			int destinationAreaCode, int destinationPhoneNumber) {
		super(originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreaCode,
				destinationPhoneNumber);
	}

	@Override
	public double calculateCost() {
		return COST;
	}

	@Override
	public boolean isNational() {
		return false;
	}

	@Override
	public boolean isLocal() {
		return true;
	}

	@Override
	public boolean isInternational() {
		return false;
	}

}
