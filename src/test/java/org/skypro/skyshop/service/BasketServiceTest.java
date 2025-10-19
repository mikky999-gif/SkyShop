package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BasketServiceTest {

    @InjectMocks
    private BasketService basketService;

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addingNonExistentProductShouldThrowException() {
        UUID invalidProductId = UUID.randomUUID();
        when(storageService.getProductById(invalidProductId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> basketService.addProductToBasket(invalidProductId))
                .isInstanceOf(NoSuchProductException.class)
                .hasMessageContaining("не найден");
    }

    @Test
    void existingProductIsAddedToBasket() {
        UUID validProductId = UUID.randomUUID();
        Product validProduct = new SimpleProduct(validProductId, "Яблоко", 100);
        when(storageService.getProductById(validProductId)).thenReturn(Optional.of(validProduct));

        basketService.addProductToBasket(validProductId);

        verify(productBasket).addProduct(validProductId);
    }

    @Test
    void emptyBasketReturnsEmptyUserBasket() {
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());

        UserBasket userBasket = basketService.getUserBasket();
        assertThat(userBasket.getItems()).isEmpty();
    }

    @Test
    void filledBasketContainsExpectedItems() {
        UUID appleId = UUID.randomUUID();
        Product appleProduct = new SimpleProduct(appleId, "Яблоко", 100);
        when(storageService.getProductById(appleId)).thenReturn(Optional.of(appleProduct));

        UUID bananaId = UUID.randomUUID();
        Product bananaProduct = new SimpleProduct(bananaId, "Банан", 150);
        when(storageService.getProductById(bananaId)).thenReturn(Optional.of(bananaProduct));

        Map<UUID, Integer> basketContents = new HashMap<>();
        basketContents.put(appleId, 2);
        basketContents.put(bananaId, 1);
        when(productBasket.getProducts()).thenReturn(basketContents);

        UserBasket userBasket = basketService.getUserBasket();
        assertThat(userBasket.getItems()).hasSize(2);
        assertThat(userBasket.getItems()).contains(
                new BasketItem(appleProduct, 2),
                new BasketItem(bananaProduct, 1)
        );
    }

    @Test
    void missingProductInBasketCausesException() {
        UUID missingProductId = UUID.randomUUID();
        when(productBasket.getProducts()).thenReturn(Map.of(missingProductId, 1));
        when(storageService.getProductById(missingProductId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> basketService.getUserBasket())
                .isInstanceOf(NoSuchProductException.class)
                .hasMessageContaining("не найден в корзине");
    }
}