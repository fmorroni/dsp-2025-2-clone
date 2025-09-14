package edu.itba.class6.payment;

public class CryptoPayment {
	public PaymentResponse process(PaymentRequest request) {
		System.out.println("Processing cryptocurrency payment for order " + request.orderId() + "...");
		// Simulate a constant failure (e.g. API under maintenance).
		return new PaymentResponse(false, null, "Error: Cryptocurrency service is not available.");
	}
}
