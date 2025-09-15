package edu.itba.class6;

public interface OrderService {
	void processOrder(Order order);
	void sendNotification(Order order);
	void validateOrder(Order order);
}
