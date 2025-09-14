package edu.itba.class6;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Currency;

@Data
@AllArgsConstructor
public abstract class Order {
	private String orderId;
	private String customerName;
	private String customerEmail;
	private String phoneNumber;
	private BigDecimal amount;
	private Currency currency;
	private String paymentMethod;
	private String notificationMethod;

	public abstract BigDecimal calculateShipping();
}
