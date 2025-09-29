package SRPTWO;
import java.util.Date;
import java.util.List;
//Order.java - Only holds order data
public class Order {
private String orderId;
private List<Item> items;
private Customer customer;
private Date orderDate;

public Order(String orderId, Customer customer, List<Item> items) {
this.orderId = orderId;
this.customer = customer;
this.items = items;
this.orderDate = new Date();
}

//Only getters - no business logic
public String getOrderId() { return orderId; }
public Customer getCustomer() { return customer; }
public List<Item> getItems() { return items; }
public Date getOrderDate() { return orderDate; }
}