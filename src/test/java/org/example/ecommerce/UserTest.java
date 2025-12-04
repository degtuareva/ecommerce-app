package org.example.ecommerce;

import org.example.ecommerce.model.Item;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.model.User;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    //ћодульные тесты-JUnit-провер€ют отдельные методы в изол€ции
    @Test
    void createOrderShouldFailOnEmptyItems() {
        User user = new User("Ivan");
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> user.createOrder(List.of()));
        assertEquals(exception.getMessage(), "Order must contain at least one item");
    }

    @Test
    void cancelOrderShouldReturnFalseIfSent() {
        User user = new User("Ivan");
        Order order = user.createOrder(List.of(new Item("Book", 1)));
        order.setStatus("Sent");
        assertFalse(user.cancelOrder(order));
    }
}