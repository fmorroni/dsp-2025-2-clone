package edu.itba.class4.call.model.cost;

import edu.itba.class4.call.model.Call;

public interface CallCostCalculator {
	boolean appliesTo(Call call);

	double calculateCost(Call call);
}
