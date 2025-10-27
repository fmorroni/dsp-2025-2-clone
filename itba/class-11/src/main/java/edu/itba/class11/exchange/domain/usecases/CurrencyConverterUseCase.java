package edu.itba.class11.exchange.domain.usecases;

import edu.itba.class11.exchange.domain.money.Currency;
import edu.itba.class11.exchange.domain.money.MoneyAmount;

import java.util.List;

public interface CurrencyConverterUseCase {

  MoneyAmount convert(final MoneyAmount moneyAmount, final Currency toCurrency);

  List<MoneyAmount> convert(final MoneyAmount moneyAmount, final List<Currency> targetCurrencies);
}
