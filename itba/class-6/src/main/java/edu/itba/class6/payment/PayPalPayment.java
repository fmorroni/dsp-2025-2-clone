package edu.itba.class6.payment;

public class PayPalPayment {
	public PaymentResponse process(PaymentRequest request) {
		System.out.println("Processing PayPal payment for order " + request.orderId() + "...");
		// Simulate a random failure (e.g. connection error with PayPal API).
		if (Math.random() < 0.2) { // 20% chance of failure
			return new PaymentResponse(false, null, "Error: PayPal payment failed. Please try again.");
		}
		final String transactionId = "PP-" + System.currentTimeMillis();
		System.out.println("PayPal payment successful. Transaction ID: " + transactionId);
		return new PaymentResponse(true, transactionId, "Payment successful.");
	}
}