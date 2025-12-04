package org.example.ecommerce;

import org.example.ecommerce.model.Item;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.model.User;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserOrderIntegrationTest {

    //»нтеграционные тесты-провер€ют взаимодействие User и Order
    @Test
    void createOrderAndCanselSuccess() {
        User user = new User("Ivan");
        List<Item> items = List.of(new Item("Book", 1),
                new Item("Pen", 2));
        Order order = user.createOrder(items);
        ;

        assertNotNull(order);
        assertEquals("Created", order.getStatus());
        assertEquals(2, order.getItemCount());

        boolean canceled = user.cancelOrder(order);
        assertTrue(canceled);
        assertEquals("Cancelled", order.getStatus());
    }
}
