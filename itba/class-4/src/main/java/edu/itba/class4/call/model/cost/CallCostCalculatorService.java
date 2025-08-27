package edu.itba.class4.call.model.cost;

import edu.itba.class4.call.exception.CallCostCalculatorNotFound;
import edu.itba.class4.call.model.Call;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CallCostCalculatorService {
	private final List<CallCostCalculator> callCostCalculatorServices;

	public double calculateCost(final Call call) {
		return this.callCostCalculatorServices.stream()
				.filter(callCostCalculatorService -> callCostCalculatorService.appliesTo(call)).findFirst()
				.orElseThrow(() -> new CallCostCalculatorNotFound(call)).calculateCost(call);
	}
}
