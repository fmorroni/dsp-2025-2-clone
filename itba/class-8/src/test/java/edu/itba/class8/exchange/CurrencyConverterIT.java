package edu.itba.class8.exchange;

import edu.itba.class8.exchange.application.exchangerate.HttpExchangeRateProvider;
import edu.itba.class8.exchange.application.exchangerate.UniRestHttpClient;
import edu.itba.class8.exchange.application.usecase.CurrencyConverter;
import edu.itba.class8.exchange.domain.money.Currency;
import edu.itba.class8.exchange.domain.money.MoneyAmount;
import okhttp3.mockwebserver.MockResponse;
import org.junit.jupiter.api.Test;

import static edu.itba.class8.exchange.mock.JsonFileReader.readJsonFile;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class CurrencyConverterIT extends IntegrationTest {

	@Test
	void givenTheRequestFailsThenTheConversionShouldBeZero() {
		final var exchangeRateProvider = new HttpExchangeRateProvider(new UniRestHttpClient(), this.exchangeApiConfig);
		final var currencyConverter = new CurrencyConverter(exchangeRateProvider);
		this.mockWebServer.enqueue(new MockResponse().setResponseCode(200).setHeader("Content-Type", "application/json")
				.setBody(readJsonFile("one_currency_response.json")));

		final var moneyAmount = MoneyAmount.create(Currency.EUR, 100);
		final var result = currencyConverter.convert(moneyAmount, Currency.USD);
		assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));
	}
}
