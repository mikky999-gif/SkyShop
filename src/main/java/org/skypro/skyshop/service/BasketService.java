package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.UserBasket;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BasketService {

    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProductToBasket(UUID id) {
        Optional<Product> product = storageService.getProductById(id);
        if (product.isEmpty()) {
            throw new NoSuchProductException("Продукт с ID " + id + " не найден");
        }
        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> productsInBasket = productBasket.getProducts();
        return UserBasket.fromBasketItems(
                productsInBasket.entrySet().stream()
                        .map(entry -> {
                            UUID productId = entry.getKey();
                            int quantity = entry.getValue();
                            Optional<Product> product = storageService.getProductById(productId);
                            if (product.isEmpty()) {
                                throw new NoSuchProductException("Продукт с ID " + productId + " не найден в корзине");
                            }
                            return new BasketItem(product.get(), quantity);
                        })
                        .collect(Collectors.toList())
        );
    }
}