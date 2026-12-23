package com.kodewala.ecommerce.model;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private int orderId;
    private int customerId;
    private List<CartItem> items;
    private double totalAmount;
    private OrderStatus orderStatus;
    private LocalDate orderDate;

    public Order(int orderId, int customerId, List<CartItem> items, double totalAmount, OrderStatus orderStatus, LocalDate orderDate) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
    }

    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public List<CartItem> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public LocalDate getOrderDate() { return orderDate; }

    @Override
    public String toString() {
        return String.format("Order ID: %d | Customer ID: %d | Date: %s | Amount: ₹%.2f | Status: %s",
                orderId, customerId, orderDate, totalAmount, orderStatus);
    }
}