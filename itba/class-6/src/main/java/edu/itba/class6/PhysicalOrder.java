package edu.itba.class6;

import java.math.BigDecimal;
import java.util.Currency;

public class PhysicalOrder extends Order {
	public PhysicalOrder(String orderId, String customerName, String customerEmail, String phoneNumber,
			BigDecimal amount, Currency currency, String paymentMethod, String notificationMethod) {
		super(orderId, customerName, customerEmail, phoneNumber, amount, currency, paymentMethod, notificationMethod);
	}

	@Override
	public BigDecimal calculateShipping() {
		System.out.println("Delivering to physical address, shipping cost applied.");
		return BigDecimal.valueOf(800);
	}
}