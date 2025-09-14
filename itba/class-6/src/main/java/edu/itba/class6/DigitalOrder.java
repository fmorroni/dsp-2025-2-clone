package edu.itba.class6;

import java.math.BigDecimal;
import java.util.Currency;

public class DigitalOrder extends Order {
	public DigitalOrder(String orderId, String customerName, String customerEmail, String phoneNumber,
			BigDecimal amount, Currency currency, String paymentMethod, String notificationMethod) {
		super(orderId, customerName, customerEmail, phoneNumber, amount, currency, paymentMethod, notificationMethod);
	}

	@Override
	public BigDecimal calculateShipping() {
		throw new UnsupportedOperationException("Digital orders do not have shipping costs.");
	}
}
