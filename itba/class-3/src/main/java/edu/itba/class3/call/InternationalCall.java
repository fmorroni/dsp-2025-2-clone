package edu.itba.class3.call;

public class InternationalCall extends Call {
	public InternationalCall(int originCountryCode, int originAreaCode, int originPhoneNumber,
			int destinationCountryCode, int destinationAreCode, int destinationPhoneNumber) {
		super(originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
				destinationPhoneNumber);
	}

	@Override
	public double calculateCost() {
		return 1.0;
	}

	@Override
	public boolean isNational() {
		return false;
	}

	@Override
	public boolean isLocal() {
		return false;
	}

	@Override
	public boolean isInternational() {
		return true;
	}
}
