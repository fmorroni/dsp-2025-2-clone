package edu.itba.class1.boot;

import edu.itba.class1.exchange.CurrencyConverter;
import edu.itba.class1.exchange.httpclient.UnirestHttpClient;

public class Main {
	public static void main(String[] args) {
		final var httpClient = new UnirestHttpClient();
		final var converter = new CurrencyConverter(httpClient);
		System.out.println(converter.convert("EUR", "USD", 100));
	}
}
