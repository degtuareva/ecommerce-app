package org.example.ecommerce.controller;

import org.example.ecommerce.model.Item;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201 для успешного создания
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> request) {
        String userId = (String) request.get("userId");
        List<Map<String, Object>> itemsData =
                (List<Map<String, Object>>) request.get("items");

        if (itemsData == null || itemsData.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        List<Item> items = itemsData.stream()
                .map(item -> new Item(
                        (String) item.get("name"),
                        (Integer) item.get("quantity")))
                .toList();

        User user = new User(userId);
        Order order = user.createOrder(items);

        return Map.of(
                "orderId", "12345",
                "status", order.getStatus(), // "Created"
                "items", itemsData,
                "itemsCount", items.size()
        );
    }

    @PostMapping("/{orderId}/cancel")
    public Map<String, String> cancelOrder(
            @PathVariable("orderId") String orderId) {  // ЯВНО указываем имя параметра
        User user = new User("test");
        Order order = new Order(List.of(new Item("Book", 1)));
        boolean cancelled = user.cancelOrder(order);

        if (cancelled) {
            return Map.of("status", "Cancelled", "message", "Order cancelled");
        }
        return Map.of("status", "Sent", "message", "Cannot cancel sent order");
    }

}
