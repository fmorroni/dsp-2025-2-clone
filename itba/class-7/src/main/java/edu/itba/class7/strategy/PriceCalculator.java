package edu.itba.class7.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

class PriceCalculator {

	private TaxCalculationStrategy strategy;

	public void setStrategy(TaxCalculationStrategy calculationStrategy) {
		this.strategy = calculationStrategy;
	}

	public BigDecimal calculateFinalPrice(double basePrice) {
		final var price = this.strategy.calculateTax(basePrice);
		return BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);
	}

}