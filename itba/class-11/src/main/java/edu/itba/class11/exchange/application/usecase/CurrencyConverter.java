package edu.itba.class11.exchange.application.usecase;

import edu.itba.class11.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class11.exchange.domain.exchangerate.LatestExchangeRateRequest;
import edu.itba.class11.exchange.domain.money.Currency;
import edu.itba.class11.exchange.domain.money.MoneyAmount;
import edu.itba.class11.exchange.domain.persistence.ConversionGateway;
import edu.itba.class11.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.class11.exchange.domain.usecases.CurrencyConverterUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurrencyConverter implements CurrencyConverterUseCase {
	private final ExchangeRateProvider exchangeRateProvider;

	private final ConversionGateway conversionGateway;

  @Override
	public MoneyAmount convert(final MoneyAmount moneyAmount, final Currency toCurrency) {
		final var toAmount = this.convert(moneyAmount, List.of(toCurrency)).getFirst();
		final var entity = new SingleConversionEntity(LocalDate.now(), moneyAmount, toAmount);
		this.conversionGateway.save(entity);
		return toAmount;
	}

  @Override
	public List<MoneyAmount> convert(final MoneyAmount moneyAmount, final List<Currency> targetCurrencies) {
		if (targetCurrencies.isEmpty()) {
			return Collections.emptyList();
		}

		final var exchangeRates = this.exchangeRateProvider.getExchangeRate(LatestExchangeRateRequest.builder()
				.baseCurrency(moneyAmount.currency()).targetCurrencies(targetCurrencies).build());
		return targetCurrencies.stream().map(toCurrency -> this.makeConversion(exchangeRates.getExchange(toCurrency),
				moneyAmount.amount(), toCurrency)).toList();
	}

  @Override
  public List<SingleConversionEntity> getHistory() {
    return this.conversionGateway.getHistory();
  }

	private MoneyAmount makeConversion(final double exchangeRate, final BigDecimal amount, final Currency toCurrency) {
		final var convertedAmount = amount.multiply(BigDecimal.valueOf(exchangeRate));
		return MoneyAmount.create(toCurrency, convertedAmount);
	}
}
