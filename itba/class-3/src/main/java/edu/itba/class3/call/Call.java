package edu.itba.class3.call;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class Call {
	private int originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
			destinationPhoneNumber;

	public abstract double calculateCost();

	public abstract boolean isNational();

	public abstract boolean isLocal();

	public abstract boolean isInternational();
}
