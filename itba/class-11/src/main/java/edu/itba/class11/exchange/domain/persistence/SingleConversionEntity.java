package edu.itba.class11.exchange.domain.persistence;

import edu.itba.class11.exchange.domain.money.MoneyAmount;

import java.time.LocalDate;

public record SingleConversionEntity(LocalDate date, MoneyAmount from, MoneyAmount to) {
}
