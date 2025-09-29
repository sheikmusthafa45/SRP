package SRPTWO;

//Main class with example usage
import java .util.*;

public class Main {

 public static void main(String[] args) {

     try {

         // Create customer

         Customer customer = new Customer("musyshei@amazon.com");

        

         // Create items

         List<Item> items = new ArrayList<>();

         items.add(new Item("Product 1", 2, 10.00));

         items.add(new Item("Product 2", 1, 20.00));

        

         // Create order

         Order order = new Order("ORDER001", customer, items);

        

         // Calculate total

         OrderCalculator calculator = new OrderCalculator();

         System.out.println("Order Total: $" + calculator.calculateTotal(order));

        

         // Process payment

         Payment payment = new CreditCardPayment("[CREDIT_DEBIT_CARD_NUMBER]", "12/25");

         PaymentProcessor paymentProcessor = new PaymentProcessor();

         paymentProcessor.processPayment(order, payment);

        

         // Save order

         OrderRepository repository = new OrderRepository();

         repository.saveOrder(order);

        

         // Send notification

         OrderNotifier notifier = new OrderNotifier();

         notifier.sendConfirmation(order);

        

     } catch (Exception e) {

         System.out.println("Error: " + e.getMessage());

     }

 }
}
