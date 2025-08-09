package edu.itba.class1.exchange;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;

class CurrencyConverterTest {

	@Test
	void testConvert() {
		// Given
		final var converter = new CurrencyConverter();

		// When
		final var result = converter.convert("EUR", "USD", 100);

		// Then
		assertThat(result, closeTo(105, 0.01));
	}
}