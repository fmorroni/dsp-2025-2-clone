package edu.itba.class7.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
	//
	// @Test
	// @DisplayName("Should calculate US tax for item below luxury threshold")
	// void calculateFinalPrice_withUSStrategy_belowLuxuryThreshold() {
	// // Arrange: Define the full US strategy logic.
	// TaxCalculationStrategy usStrategy = basePrice -> {
	// double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
	// if (basePrice < 1000) return priceWithSalesTax;
	// if (basePrice < 10000) return priceWithSalesTax + US_LUXURY_FEE;
	// return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
	// };
	// calculator.setStrategy(usStrategy);
	// double basePrice = 500.00; // Well below $1000
	// double expectedPrice = 500.00 * 1.08; // 540.00
	//
	// // Act
	// double actualPrice = calculator.calculateFinalPrice(basePrice);
	//
	// // Assert
	// assertEquals(expectedPrice, actualPrice, 0.001);
	// }
	//
	// @Test
	// @DisplayName("Should calculate US tax for item in mid-tier luxury bracket")
	// void calculateFinalPrice_withUSStrategy_midLuxuryBracket() {
	// // Arrange
	// TaxCalculationStrategy usStrategy = basePrice -> {
	// double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
	// if (basePrice < 1000) return priceWithSalesTax;
	// if (basePrice < 10000) return priceWithSalesTax + US_LUXURY_FEE;
	// return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
	// };
	// calculator.setStrategy(usStrategy);
	// double basePrice = 4500.00; // Between $1k and $10k
	// double expectedPrice = (4500.00 * 1.08) + 250.00; // 4860.00 + 250.00 =
	// 5110.00
	//
	// // Act
	// double actualPrice = calculator.calculateFinalPrice(basePrice);
	//
	// // Assert
	// assertEquals(expectedPrice, actualPrice, 0.001);
	// }
	//
	// @Test
	// @DisplayName("Should calculate US tax for item in top-tier luxury bracket")
	// void calculateFinalPrice_withUSStrategy_topLuxuryBracket() {
	// // Arrange
	// TaxCalculationStrategy usStrategy = basePrice -> {
	// double priceWithSalesTax = basePrice * (1 + US_SALES_TAX);
	// if (basePrice < 1000) return priceWithSalesTax;
	// if (basePrice < 10000) return priceWithSalesTax + US_LUXURY_FEE;
	// return priceWithSalesTax + (US_LUXURY_FEE * 2.5);
	// };
	// calculator.setStrategy(usStrategy);
	// double basePrice = 12000.00; // Above $10k
	// double expectedPrice = (12000.00 * 1.08) + (250.00 * 2.5); // 12960.00 +
	// 625.00 = 13585.00
	//
	// // Act
	// double actualPrice = calculator.calculateFinalPrice(basePrice);
	//
	// // Assert
	// assertEquals(expectedPrice, actualPrice, 0.001);
	// }
	// }
}
