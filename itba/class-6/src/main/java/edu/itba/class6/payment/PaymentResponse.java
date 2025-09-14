package edu.itba.class6.payment;

public record PaymentResponse(boolean success, String transactionId, String message) {

}