package org.example.ecommerce;

import org.example.ecommerce.model.Item;
import org.example.ecommerce.model.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderTest {

    @Test
    void getStatus() {
    }

    @Test
    void setStatus() {
    }

    @Test
    void addItemShouldIncreaseItemCount() {
        Order order = new Order(List.of());
        order.addItem(new Item("Pen", 1));
        assertEquals(1, order.getItemCount());
    }

    @Test
    void getItemCount() {
    }

    @Test
    void isCancelableShouldReturnTrueIfNotSent() {
        Order order = new Order(List.of());
        order.setStatus("Created");
        assertTrue(order.isCancelable());
    }
}