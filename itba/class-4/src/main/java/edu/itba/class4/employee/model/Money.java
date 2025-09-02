package edu.itba.class4.employee.model;

import java.math.BigDecimal;
import java.util.Objects;

public record Money(BigDecimal amount) {

	public static Money from(double amount) {
		return new Money(BigDecimal.valueOf(amount));
	}

	public Money {
		Objects.requireNonNull(amount, "Amount cannot be null");
		if (amount.compareTo(BigDecimal.ZERO) < 0) {
			throw new NegativeMoneyValue();
		}
	}

	public Money add(final Money other) {
		return new Money(this.amount.add(other.amount));
	}

	public Money by(final double value) {
		return new Money(this.amount.multiply(BigDecimal.valueOf(value)));
	}

	public Money times(final int times) {
		return new Money(this.amount.multiply(BigDecimal.valueOf(times)));
	}

}
