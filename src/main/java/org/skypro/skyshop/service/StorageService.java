package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class StorageService {

    private final Map<UUID, Product> productsById;
    private final Map<UUID, Article> articlesById;

    public StorageService() {
        this.productsById = new HashMap<>();
        this.articlesById = new HashMap<>();
        initializeTestData();
    }

    private void initializeTestData() {
        UUID orangeUuid = UUID.randomUUID();
        Product orangeProduct = new SimpleProduct(orangeUuid, "Апельсин", 80);
        productsById.put(orangeUuid, orangeProduct);

        UUID meatUuid = UUID.randomUUID();
        Product meatProduct = new DiscountedProduct("Мясо", meatUuid, 100, 10);
        productsById.put(meatUuid, meatProduct);

        UUID sausageUuid = UUID.randomUUID();
        Product sausageProduct = new SimpleProduct(sausageUuid, "Сосиски", 10);
        productsById.put(sausageUuid, sausageProduct);

        UUID candyUuid = UUID.randomUUID();
        Product candyProduct = new DiscountedProduct("Конфеты", candyUuid, 100, 10);
        productsById.put(candyUuid, candyProduct);

        UUID breadUuid = UUID.randomUUID();
        Product breadProduct = new SimpleProduct(breadUuid, "Хлеб", 30);
        productsById.put(breadUuid, breadProduct);

        UUID milkUuid = UUID.randomUUID();
        Product milkProduct = new DiscountedProduct("Молоко", milkUuid, 60, 10);
        productsById.put(milkUuid, milkProduct);

        UUID historyUuid = UUID.randomUUID();
        Article historyArticle = new Article(historyUuid, "История", "Изучение истории начинается в 7 классе");
        articlesById.put(historyUuid, historyArticle);

        UUID mathUuid = UUID.randomUUID();
        Article mathArticle = new Article(mathUuid, "Математика", "В 7 классе математика делится на алгебру, геометрию и ТВИС");
        articlesById.put(mathUuid, mathArticle);
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productsById.get(id));
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> allItems = new ArrayList<>(productsById.values());
        allItems.addAll(articlesById.values());
        return allItems;
    }

    public Collection<Product> getAllProducts() {
        return productsById.values();
    }

    public Collection<Article> getAllArticles() {
        return articlesById.values();
    }
}