package edu.itba.class6;

import java.math.BigDecimal;
import java.util.Currency;

public class Main {
	public static void main(String[] args) {
		final var orderProcessor = new OrderProcessor();
		final var physicalOrder = new PhysicalOrder("123", "John Doe", "john.doe@gmail.com", "+5491123456789",
				BigDecimal.valueOf(1000), Currency.getInstance("ARS"), "credit_card", "sms");
		orderProcessor.processOrder(physicalOrder);

		final var digitalOrder = new DigitalOrder("987", "John Doe", "john.doe@gmail.com", "+5491123456789",
				BigDecimal.valueOf(2000), Currency.getInstance("ARS"), "paypal", "email");
		orderProcessor.processOrder(digitalOrder);
	}
}
