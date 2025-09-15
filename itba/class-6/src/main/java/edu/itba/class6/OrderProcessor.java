package edu.itba.class6;

import edu.itba.class6.notification.EmailNotification;
import edu.itba.class6.notification.SMSNotification;
import edu.itba.class6.payment.CreditCardPayment;
import edu.itba.class6.payment.PayPalPayment;
import edu.itba.class6.payment.PaymentRequest;
import edu.itba.class6.persistence.OrderRepository;

public class OrderProcessor implements OrderService {

	private final CreditCardPayment creditCardPayment;
	private final PayPalPayment payPalPayment;
	private final EmailNotification emailNotification;
	private final SMSNotification smsNotification;
	private final OrderRepository orderRepository;

	public OrderProcessor() {
		this.creditCardPayment = new CreditCardPayment();
		this.payPalPayment = new PayPalPayment();
		this.emailNotification = new EmailNotification();
		this.smsNotification = new SMSNotification();
		this.orderRepository = new OrderRepository();
	}

	public void processOrder(Order order) {
		final var request = new PaymentRequest(order.getAmount(), order.getCurrency(), order.getOrderId());

		// Payment logic
		if (order.getPaymentMethod().equals("credit_card")) {
			this.creditCardPayment.process(request);
		} else if (order.getPaymentMethod().equals("paypal")) {
			this.payPalPayment.process(request);
		}

		// Persistence logic
		this.orderRepository.save(order);
		System.out.println("Order saved in the database.");

		// Notification logic
		if (order.getNotificationMethod().equals("email")) {
			final var body = "Your order has been processed. Shipping cost is: " + order.calculateShipping();
			this.emailNotification.sendEmail(order.getCustomerEmail(), "Confirmation", body);
		} else if (order.getNotificationMethod().equals("sms")) {
			final var message = "Order confirmed. Shipping cost is: " + order.calculateShipping();
			this.smsNotification.sendSMS(order.getPhoneNumber(), message);
		}
	}

	@Override
	public void sendNotification(Order order) {
		throw new UnsupportedOperationException("Not implemented.");
	}

	@Override
	public void validateOrder(Order order) {
		throw new UnsupportedOperationException("Not implemented.");
	}
}
