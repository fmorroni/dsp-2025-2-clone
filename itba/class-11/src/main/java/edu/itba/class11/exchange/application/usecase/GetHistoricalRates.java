package edu.itba.class11.exchange.application.usecase;

import edu.itba.class11.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class11.exchange.domain.exchangerate.HistoricalExchangeRateRequest;
import edu.itba.class11.exchange.domain.exchangerate.HistoricalRate;
import edu.itba.class11.exchange.domain.money.Currency;
import edu.itba.class11.exchange.domain.money.MoneyAmount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetHistoricalRates {

  private final ExchangeRateProvider exchangeRateProvider;

  public HistoricalRate getHistoricalRate(final MoneyAmount moneyAmount, final List<Currency> targetCurrencies,
      final LocalDate date) {
    if (targetCurrencies.isEmpty()) {
      return HistoricalRate.empty();
    }

    final var historicalExchangeRateResponse = this.exchangeRateProvider
        .getHistoricalExchangeRate(HistoricalExchangeRateRequest.builder().baseCurrency(moneyAmount.currency())
            .targetCurrencies(targetCurrencies).date(date).build());

    return historicalExchangeRateResponse.toHistoricalRate();
  }
}
