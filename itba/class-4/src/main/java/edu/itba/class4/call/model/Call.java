package edu.itba.class4.call.model;

import edu.itba.class4.call.model.cost.CallCostCalculatorService;
import lombok.Builder;

import java.time.Duration;

@Builder
public class Call {
	private final PhoneNumber origin;
	private final PhoneNumber destination;
	private Duration duration;
	private final CallCostCalculatorService callCostCalculatorService;

	public double calculateCost() {
		return this.callCostCalculatorService.calculateCost(this);
	}

	public boolean isLocal() {
		return this.origin.isSameCountryAs(this.destination) && this.origin.isSameAreaAs(this.destination);
	}

	public boolean isNational() {
		return this.origin.isSameCountryAs(this.destination) && !this.origin.isSameAreaAs(this.destination);
	}

	public boolean isInternational() {
		return !this.isLocal() && !this.isNational();
	}

}
