package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public abstract class Product implements Searchable {

    private final UUID id;
    protected String productName;

    public Product(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым.");
        }
        this.id = UUID.randomUUID();
        this.productName = productName;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public abstract int getPrice();

    public boolean isSpecial() {
        return false;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getObjectName() {
        return productName;
    }

    @Override
    public String toString() {
        return "<" + productName + ">: <" + getPrice() + ">";
    }

    @JsonIgnore
    public String searchTerm() {
        return "Название товара: " + productName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product other)) return false;
        return productName.equals(other.productName);
    }

    @Override
    public int hashCode() {
        return productName.hashCode();
    }

}