package edu.itba.class11.exchange.api.mapper;

import edu.itba.class11.exchange.domain.money.Currency;
import edu.itba.class11.exchange.domain.money.MoneyAmount;
import edu.itba.class11.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.class11.exchange.dto.PersistedConversion;

public class ExchangeMapper {
  public MoneyAmount toDomainMoneyAmount(final edu.itba.class11.exchange.dto.MoneyAmount sourceAmount) {
    final var currency = this.toDomainCurrency(sourceAmount.getCurrency());
    return MoneyAmount.create(currency, sourceAmount.getAmount());
  }

  public Currency toDomainCurrency(String currency) {
    return Currency.valueOf(currency);
  }

  public PersistedConversion toPersistedConversion(SingleConversionEntity entity) {
    return new PersistedConversion()
        .date(entity.date().toString())
        .moneyAmountFrom(
            new edu.itba.class11.exchange.dto.MoneyAmount(entity.from().currency().toString(), entity.from().amount()))
        .moneyAmountTo(
            new edu.itba.class11.exchange.dto.MoneyAmount(entity.to().currency().toString(), entity.to().amount()));
  }
}
