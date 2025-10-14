package edu.itba.class8.exchange.domain.exchangerate;

public interface ExchangeRateProvider {

	ExchangeRateResponse getExchangeRate(LatestExchangeRateRequest request);

	HistoricalExchangeRateResponse getHistoricalExchangeRate(HistoricalExchangeRateRequest request);
}
