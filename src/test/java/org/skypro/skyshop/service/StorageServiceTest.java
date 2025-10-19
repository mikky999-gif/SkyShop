package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

class StorageServiceTest {

    private StorageService service;

    @BeforeEach
    void setUp() {
        service = new StorageService();
    }

    @Test
    void shouldGetExistingProductById() {
        UUID productId = service.getAllProducts().iterator().next().getId();
        Optional<Product> foundProduct = service.getProductById(productId);
        assertThat(foundProduct.isPresent()).isTrue();
        assertThat(foundProduct.get().getId()).isEqualTo(productId);
    }

    @Test
    void shouldNotFindNonexistentProduct() {
        UUID nonExistentId = UUID.randomUUID();
        Optional<Product> foundProduct = service.getProductById(nonExistentId);
        assertThat(foundProduct.isPresent()).isFalse();
    }

    @Test
    void shouldReturnAllProducts() {
        Collection<Product> allProducts = service.getAllProducts();
        assertThat(allProducts.size()).isGreaterThanOrEqualTo(6); // Минимальное количество продуктов
    }

    @Test
    void shouldReturnAllArticles() {
        Collection<Article> allArticles = service.getAllArticles();
        assertThat(allArticles.size()).isGreaterThanOrEqualTo(2); // Минимальное количество статей
    }

    @Test
    void shouldProvideAllSearchableElements() {
        Collection<Searchable> allSearchables = service.getAllSearchables();
        int expectedCount = service.getAllProducts().size() + service.getAllArticles().size();
        assertThat(allSearchables.size()).isEqualTo(expectedCount);
    }

    @Test
    void shouldEnsureUniqueIds() {
        Set<UUID> uniqueIds = new HashSet<>();
        for (Product p : service.getAllProducts()) {
            uniqueIds.add(p.getId());
        }
        for (Article a : service.getAllArticles()) {
            uniqueIds.add(a.getId());
        }
        assertThat(uniqueIds.size()).isEqualTo(service.getAllProducts().size() + service.getAllArticles().size());
    }

    @Test
    void shouldFilterCorrectlyUsingSearchTerm() {
        Collection<Searchable> allSearchables = service.getAllSearchables();
        boolean hasOrange = false;
        for (Searchable s : allSearchables) {
            if (s.searchTerm().contains("Апельсин")) {
                hasOrange = true;
                break;
            }
        }
        assertThat(hasOrange).isTrue();
    }
}