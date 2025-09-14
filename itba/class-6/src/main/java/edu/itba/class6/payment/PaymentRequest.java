package edu.itba.class6.payment;

import java.math.BigDecimal;
import java.util.Currency;

public record PaymentRequest(BigDecimal amount, Currency currency, String orderId) {

}
