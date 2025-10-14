package edu.itba.class8.exchange.domain.exchangerate;

import edu.itba.class8.exchange.domain.money.Currency;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record HistoricalExchangeRateRequest(LocalDate date, Currency baseCurrency, List<Currency> targetCurrencies) {
}
