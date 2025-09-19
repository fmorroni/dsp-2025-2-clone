package edu.itba.class7.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

class PriceCalculator {

	private static final double EU_VAT = 0.21; // 21% Value Added Tax
	private static final double EU_IMPORT_DUTY = 0.05; // 5% Import Duty
	private static final double US_SALES_TAX = 0.08; // 8% Average Sales Tax
	private static final double US_LUXURY_FEE = 250.00; // Fixed luxury fee for high-value items

	public BigDecimal calculateFinalPrice(double basePrice, String region) {
		final double price;
		switch (region) {
			case "EU" -> {
				final double priceAfterDuty = basePrice * (1 + EU_IMPORT_DUTY);
				price = priceAfterDuty * (1 + EU_VAT);
			}
			case "US" -> {
				final double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
				if (basePrice < 1000) {
					price = priceWithSalesTax;
				} else if (basePrice < 10000) {
					price = priceWithSalesTax + US_LUXURY_FEE;
				} else {
					price = priceWithSalesTax + (US_LUXURY_FEE * 2.5);
				}
			}
			case "FREE_TRADE_ZONE" -> price = basePrice + 15.50;
			default -> throw new IllegalArgumentException("Unsupported region: " + region);
		}

		return BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);
	}
}