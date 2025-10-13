package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {

    private final UUID id;
    private int price;

    public SimpleProduct(UUID orangeUuid, String productName, int price) {
        super(productName);
        this.id = UUID.randomUUID();
        if (price <= 0) {
            throw new IllegalArgumentException("Цена продукта не может быть равна 0.");
        }
        this.price = price;
    }
    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean isSpecial() {
        return false;
    }
}