package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

import java.util.List;
import java.util.stream.Collectors;

public class UserBasket {

    private final List<BasketItem> items;
    private final double total;

    private UserBasket(List<BasketItem> items, double total) {
        this.items = items;
        this.total = total;
    }

    public static UserBasket fromBasketItems(List<BasketItem> items) {
        double total = items.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
        return new UserBasket(items, total);
    }

    public List<BasketItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }
}