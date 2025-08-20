package edu.itba.class3.call;

public class NationalCall extends Call {
	public NationalCall(int originCountryCode, int originAreaCode, int originPhoneNumber, int destinationCountryCode,
			int destinationAreCode, int destinationPhoneNumber) {
		super(originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
				destinationPhoneNumber);
	}

	@Override
	public double calculateCost() {
		return 0.5;
	}

	@Override
	public boolean isNational() {
		return true;
	}

	@Override
	public boolean isLocal() {
		return false;
	}

	@Override
	public boolean isInternational() {
		return false;
	}
}
