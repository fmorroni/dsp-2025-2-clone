package edu.itba.class6.payment;

import java.math.BigDecimal;

public class CreditCardPayment {
	public PaymentResponse process(PaymentRequest request) {
		System.out.println("Processing credit card payment for order " + request.orderId() + "...");
		// Dummy validation logic to simulate a failure.
		if (request.amount().compareTo(BigDecimal.valueOf(1000.00)) > 0) {
			return new PaymentResponse(false, null, "Error: Credit limit exceeded for this amount.");
		}
		final var transactionId = "CC-" + System.currentTimeMillis();
		return new PaymentResponse(true, transactionId, "Successful payment.");
	}
}