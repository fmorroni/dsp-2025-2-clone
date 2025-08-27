package edu.itba.class4.call.boot;

import edu.itba.class4.call.model.Call;
import edu.itba.class4.call.model.PhoneNumber;
import edu.itba.class4.call.model.cost.CallCostCalculator;
import edu.itba.class4.call.model.cost.CallCostCalculatorService;

import java.util.List;

public class Main {
	public static void main(String[] args) {
		final var localCallCostV2 = new CallCostCalculator() {
			@Override
			public boolean appliesTo(edu.itba.class4.call.model.Call call) {
				return call.isLocal();
			}

			@Override
			public double calculateCost(edu.itba.class4.call.model.Call call) {
				return 1000;
			}
		};

		final var calculatorService = new CallCostCalculatorService(List.of(localCallCostV2));
		final var newCall = Call.builder().destination(PhoneNumber.builder().build())
				.callCostCalculatorService(calculatorService);
		System.out.println(newCall.build().calculateCost());
	}

}
