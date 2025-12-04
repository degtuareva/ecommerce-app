package org.example.ecommerce.model;

import java.util.List;

public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
    }

    //createOrder(List<Item> items): Order — создаёт заказ с товарами.
    public Order createOrder(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        return new Order(items);


    }

    //cancelOrder(Order order): boolean — отменяет заказ, если возможно.
    public boolean cancelOrder(Order order) {
        if (order.isCancelable()) {
            order.setStatus("Cancelled");
            return true;
        }
        return false;
    }
}
