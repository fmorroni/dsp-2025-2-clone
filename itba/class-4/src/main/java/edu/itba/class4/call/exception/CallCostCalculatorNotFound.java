package edu.itba.class4.call.exception;

import edu.itba.class4.call.model.Call;

import java.io.Serial;

public class CallCostCalculatorNotFound extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 6094165459338732667L;

	public CallCostCalculatorNotFound(final Call call) {
		super(call.toString());
	}
}
