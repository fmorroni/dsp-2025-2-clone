package edu.itba.class7.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatePriceTest {

	private PriceCalculator calculator;

	@BeforeEach
	void setUp() {
		this.calculator = new PriceCalculator();
	}

	@Test
	@DisplayName("Should throw IllegalStateException if no strategy is set")
	void calculateFinalPrice_whenNoStrategySet_thenThrowsException() {
		final var exception = assertThrows(IllegalArgumentException.class, () -> {
			this.calculator.calculateFinalPrice(100.0, "NO_REGION");
		});

		assertEquals("Unsupported region: NO_REGION", exception.getMessage());
	}

	@Test
	@DisplayName("Should calculate price correctly with EU Compounded Tax Strategy")
	void calculateFinalPrice_withEUStrategy() {
		// Arrange
		final var basePrice = 4500.00;
		final var expectedPrice = BigDecimal.valueOf(5717.25).setScale(2, RoundingMode.HALF_UP);

		// Act
		final var actualPrice = this.calculator.calculateFinalPrice(basePrice, "EU");

		// Assert
		assertEquals(expectedPrice, actualPrice);
	}

	@Test
	@DisplayName("Should calculate price correctly with Free Trade Strategy")
	void calculateFinalPrice_withFreeTradeStrategy() {
		// Arrange
		final var basePrice = 4500.00;
		final var expectedPrice = bigDecimalPrice(4515.50);

		// Act
		final var actualPrice = this.calculator.calculateFinalPrice(basePrice, "FREE_TRADE_ZONE");

		// Assert
		assertEquals(expectedPrice, actualPrice);
	}

	private static BigDecimal bigDecimalPrice(final double price) {
		return BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);
	}

	@ParameterizedTest(name = "Base Price: {0}, Expected Final Price: {1}")
	@CsvSource({"500.00, 540.00", "999.99, 1079.99", "1000.00, 1330.00", "4500.00, 5110.00", "12000.00, 13585.00"})
	void calculateFinalPrice_withUSStrategy_belowLuxuryThreshold(final double basePrice, final double expectedPrice) {
		// Act
		final BigDecimal actualPrice = this.calculator.calculateFinalPrice(basePrice, "US");

		// Assert
		final BigDecimal expectedPriceBD = bigDecimalPrice(expectedPrice);
		assertEquals(expectedPriceBD, actualPrice);
	}

}
