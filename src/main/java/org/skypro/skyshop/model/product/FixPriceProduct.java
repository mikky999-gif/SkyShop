package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {

    private final UUID id;
    private static final int FIX_PRICE_PRODUCT = 50;
    private static int fixPriceProduct = FIX_PRICE_PRODUCT;

    public FixPriceProduct(String productName) {
        super(productName);
        this.id = UUID.randomUUID();
    }

    @Override
    public int getPrice() {
        return FIX_PRICE_PRODUCT;
    }
    @Override
    public String toString() {
        return "<" + productName + " c фиксированной ценой>: Фиксированная цена <" + FIX_PRICE_PRODUCT + ">";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}