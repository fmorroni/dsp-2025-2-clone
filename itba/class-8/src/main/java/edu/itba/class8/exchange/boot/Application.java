package edu.itba.class8.exchange.boot;

import edu.itba.class8.exchange.application.exchangerate.ExchangeApiConfig;
import edu.itba.class8.exchange.application.exchangerate.HttpExchangeRateProvider;
import edu.itba.class8.exchange.application.exchangerate.UniRestHttpClient;
import edu.itba.class8.exchange.application.usecase.CurrencyConverter;
import edu.itba.class8.exchange.domain.money.MoneyAmount;

import static edu.itba.class8.exchange.domain.money.Currency.EUR;
import static edu.itba.class8.exchange.domain.money.Currency.USD;

public class Application {

	public static void main(String[] args) {
		final var appConfig = new ExchangeApiConfig("https://api.freecurrencyapi.com/v1/latest",
				"fca_live_tMQ4oYRmk8T587mrTdOFbTREYXjqCLRkXwJUS4C6");
		final var exchangeRateProvider = new HttpExchangeRateProvider(new UniRestHttpClient(), appConfig);
		final var currencyConverter = new CurrencyConverter(exchangeRateProvider);
		final var convertedAmount = currencyConverter.convert(MoneyAmount.create(EUR, 100), USD);
		System.out.println("Converted amount: " + convertedAmount);
	}
}
