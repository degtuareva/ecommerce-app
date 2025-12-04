package org.example.ecommerce.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items = new ArrayList<>();
    private String status = "Created";

    public Order(List<Item> items) {
        this.items.addAll(items);
    }

    //getStatus(): String — возвращает статус заказа (например, "Created", "Sent", "Cancelled").
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    //addItem(Item item): void — добавляет товар в заказ.
    public void addItem(Item item) {
        items.add(item);
    }

    //возвращает размер заказа
    public int getItemCount() {
        return items.size();
    }

    //isCancelable(): boolean — проверяет, можно ли отменить заказ.
    public boolean isCancelable() {
        return !"Sent".equals(status);
    }
}
