package edu.itba.class11.exchange.api.mapper;

import edu.itba.class11.exchange.domain.money.Currency;
import edu.itba.class11.exchange.domain.money.MoneyAmount;

public class ExchangeMapper {
  public MoneyAmount toDomainMoneyAmount(final edu.itba.class11.exchange.dto.MoneyAmount sourceAmount) {
    final var currency = this.toDomainCurrency(sourceAmount.getCurrency());
    return MoneyAmount.create(currency, sourceAmount.getAmount());
  }

  public Currency toDomainCurrency(String currency) {
    return Currency.valueOf(currency);
  }


}
