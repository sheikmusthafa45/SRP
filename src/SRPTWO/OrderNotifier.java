package SRPTWO;

public class OrderNotifier {
public void sendConfirmation(Order order) {
OrderCalculator calculator = new OrderCalculator();
double total = calculator.calculateTotal(order);

String message = "Thank you for your order #" + order.getOrderId() +

"\nTotal: $" + total;

EmailService.sendEmail(order.getCustomer().getEmail(),
"Order Confirmation", message);

}
}