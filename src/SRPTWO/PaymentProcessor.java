package SRPTWO;

public class PaymentProcessor {
	public void processPayment(Order order, Payment payment) {
		if (!payment.isValid()) {
			throw new IllegalArgumentException("Invalid payment");
		}

		OrderCalculator calculator = new OrderCalculator();
		double total = calculator.calculateTotal(order);

		System.out.println("Processing payment of $" + total +
				" for order " + order.getOrderId());

		payment.process();
	}
}