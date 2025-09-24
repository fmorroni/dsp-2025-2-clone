package edu.itba.class7.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatePriceTestSolved {

	// Constants from the original demo, defined here for test consistency.
	private static final double EU_VAT = 0.21;
	private static final double EU_IMPORT_DUTY = 0.05;
	private static final double US_SALES_TAX = 0.08;
	private static final double US_LUXURY_FEE = 250.00;
	private PriceCalculator calculator;

	@BeforeEach
	void setUp() {
		// Arrange: Create a new PriceCalculator instance before each test.
		this.calculator = new PriceCalculator();
	}

	@Test
	@DisplayName("Should throw IllegalStateException if no strategy is set")
	void calculateFinalPrice_whenNoStrategySet_thenThrowsException() {
		final Exception exception = assertThrows(IllegalStateException.class, () -> {
			this.calculator.calculateFinalPrice(100.0);
		});

		// Optionally, assert the exception message.
		assertEquals("A tax calculation strategy must be set.", exception.getMessage());
	}

	@Test
	@DisplayName("Should calculate price correctly with EU Compounded Tax Strategy")
	void calculateFinalPrice_withEUStrategy() {

		final TaxCalculationStrategy euStrategy = basePrice -> (basePrice * (1 + EU_IMPORT_DUTY)) * (1 + EU_VAT);
		this.calculator.setStrategy(euStrategy);
		final double basePrice = 4500.00;
		final double expectedPrice = 5717.25;

		final var actualPrice = this.calculator.calculateFinalPrice(basePrice);

		// Assert: Check if the result is correct within a small tolerance (delta).
		assertEquals(expectedPrice, actualPrice);
	}

	@Test
	@DisplayName("Should calculate price correctly with Free Trade Strategy")
	void calculateFinalPrice_withFreeTradeStrategy() {
		// Arrange
		final TaxCalculationStrategy freeTradeStrategy = basePrice -> basePrice + 15.50;
		this.calculator.setStrategy(freeTradeStrategy);
		final double basePrice = 4500.00;
		final double expectedPrice = 4515.50;

		// Act
		final var actualPrice = this.calculator.calculateFinalPrice(basePrice);

		// Assert
		assertEquals(expectedPrice, actualPrice);
	}

	@Test
	@DisplayName("Should calculate US tax for item below luxury threshold")
	void calculateFinalPrice_withUSStrategy_belowLuxuryThreshold() {
		// Arrange: Define the full US strategy logic.
		final TaxCalculationStrategy usStrategy = basePrice -> {
			final double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
			if (basePrice < 1000)
				return priceWithSalesTax;
			if (basePrice < 10000)
				return priceWithSalesTax + US_LUXURY_FEE;
			return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
		};
		this.calculator.setStrategy(usStrategy);
		final double basePrice = 500.00; // Well below $1000
		final double expectedPrice = 500.00 * 1.08; // 540.00

		// Act
		final var actualPrice = this.calculator.calculateFinalPrice(basePrice);

		// Assert
		assertEquals(expectedPrice, actualPrice);
	}

	@Test
	@DisplayName("Should calculate US tax for item in mid-tier luxury bracket")
	void calculateFinalPrice_withUSStrategy_midLuxuryBracket() {
		// Arrange
		final TaxCalculationStrategy usStrategy = basePrice -> {
			final double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
			if (basePrice < 1000)
				return priceWithSalesTax;
			if (basePrice < 10000)
				return priceWithSalesTax + US_LUXURY_FEE;
			return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
		};
		this.calculator.setStrategy(usStrategy);
		final double basePrice = 4500.00; // Between $1k and $10k
		final double expectedPrice = (4500.00 * 1.08) + 250.00; // 4860.00 + 250.00 = 5110.00

		// Act
		final double actualPrice = this.calculator.calculateFinalPrice(basePrice);

		// Assert
		assertEquals(expectedPrice, actualPrice, 0.001);
	}

	@Test
	@DisplayName("Should calculate US tax for item in top-tier luxury bracket")
	void calculateFinalPrice_withUSStrategy_topLuxuryBracket() {
		// Arrange
		final TaxCalculationStrategy usStrategy = basePrice -> {
			final double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
			if (basePrice < 1000)
				return priceWithSalesTax;
			if (basePrice < 10000)
				return priceWithSalesTax + US_LUXURY_FEE;
			return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
		};
		this.calculator.setStrategy(usStrategy);
		final double basePrice = 12000.00; // Above $10k
		final double expectedPrice = (12000.00 * 1.08) + (250.00 * 2.5); // 12960.00 + 625.00 = 13585.00

		// Act
		final var actualPrice = this.calculator.calculateFinalPrice(basePrice);

		// Assert
		assertEquals(expectedPrice, actualPrice);
	}
}
