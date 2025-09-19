// package edu.itba.class7.strategy;
//
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
//
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertThrows;
//
// public class CalculatePriceTestSolved {
//
// private PriceCalculator calculator;
//
// // Constants from the original demo, defined here for test consistency.
// private static final double EU_VAT = 0.21;
// private static final double EU_IMPORT_DUTY = 0.05;
// private static final double US_SALES_TAX = 0.08;
// private static final double US_LUXURY_FEE = 250.00;
//
// @BeforeEach
// void setUp() {
// // Arrange: Create a new PriceCalculator instance before each test.
// calculator = new PriceCalculator();
// }
//
// @Test
// @DisplayName("Should throw IllegalStateException if no strategy is set")
// void calculateFinalPrice_whenNoStrategySet_thenThrowsException() {
// // Assert: Verify that the expected exception is thrown.
// // The Act part is the lambda expression passed to assertThrows.
// Exception exception = assertThrows(IllegalStateException.class, () -> {
// calculator.calculateFinalPrice(100.0);
// });
//
// // Optionally, assert the exception message.
// assertEquals("A tax calculation strategy must be set.",
// exception.getMessage());
// }
//
// @Test
// @DisplayName("Should calculate price correctly with EU Compounded Tax
// Strategy")
// void calculateFinalPrice_withEUStrategy() {
// // Arrange: Define the strategy and the inputs.
// TaxCalculationStrategy euStrategy = basePrice -> (basePrice * (1 +
// EU_IMPORT_DUTY)) * (1 + EU_VAT);
// calculator.setStrategy(euStrategy);
// double basePrice = 4500.00;
// double expectedPrice = 5717.25;
//
// // Act: Execute the calculation.
// double actualPrice = calculator.calculateFinalPrice(basePrice);
//
// // Assert: Check if the result is correct within a small tolerance (delta).
// assertEquals(expectedPrice, actualPrice, 0.001);
// }
//
// @Test
// @DisplayName("Should calculate price correctly with Free Trade Strategy")
// void calculateFinalPrice_withFreeTradeStrategy() {
// // Arrange
// TaxCalculationStrategy freeTradeStrategy = basePrice -> basePrice + 15.50;
// calculator.setStrategy(freeTradeStrategy);
// double basePrice = 4500.00;
// double expectedPrice = 4515.50;
//
// // Act
// double actualPrice = calculator.calculateFinalPrice(basePrice);
//
// // Assert
// assertEquals(expectedPrice, actualPrice, 0.001);
// }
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
// }
