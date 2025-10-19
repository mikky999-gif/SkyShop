package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.model.search.Searchable;
import org.skypro.skyshop.model.search.SearchResult;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;

class SearchServiceTest {

    @InjectMocks
    private SearchService searchService;

    @Mock
    private StorageService storageService;

    public static class SimpleSearchable implements Searchable {
        private final UUID id;
        private final String objectName;
        private final String contentType;

        public SimpleSearchable(UUID id, String objectName, String contentType) {
            this.id = id;
            this.objectName = objectName;
            this.contentType = contentType;
        }

        @Override
        public String searchTerm() {
            return objectName + " " + contentType;
        }

        @Override
        public String getContentType() {
            return contentType;
        }

        @Override
        public String getObjectName() {
            return objectName;
        }

        @Override
        public UUID getId() {
            return id;
        }
    }

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnEmptyCollectionWhenNoItemsPresent() {
        given(storageService.getAllSearchables())
                .willReturn(Collections.emptyList());

        var results = searchService.search("some-pattern");
        assertThat(results).isEmpty();
    }

    @Test
    void shouldReturnEmptyCollectionIfNoMatchingItemFound() {
        List<Searchable> items = Arrays.asList(
                new SimpleSearchable(UUID.randomUUID(), "Shoes", "application/json"),
                new SimpleSearchable(UUID.randomUUID(), "Hat", "image/png")
        );

        given(storageService.getAllSearchables())
                .willReturn(items);

        var results = searchService.search("Dress");
        assertThat(results).isEmpty();
    }

    @Test
    void shouldFindSingleMatchingItem() {
        List<Searchable> items = Arrays.asList(
                new SimpleSearchable(UUID.randomUUID(), "Shoes", "application/json"),
                new SimpleSearchable(UUID.randomUUID(), "T-Shirt", "text/plain"),
                new SimpleSearchable(UUID.randomUUID(), "Hoodie", "image/jpeg")
        );

        given(storageService.getAllSearchables())
                .willReturn(items);

        var results = searchService.search("Shoes");
        assertThat(results).hasSize(1);
        assertThat(results.iterator().next().getName()).isEqualTo("Shoes");
    }

    @Test
    void shouldHandleCaseInsensitivity() {
        List<Searchable> items = Arrays.asList(
                new SimpleSearchable(UUID.randomUUID(), "SHOES", "application/json"),
                new SimpleSearchable(UUID.randomUUID(), "HAT", "image/png")
        );

        given(storageService.getAllSearchables())
                .willReturn(items);

        var results = searchService.search("shoes");
        assertThat(results).hasSize(1);
        assertThat(results.iterator().next().getName()).isEqualTo("SHOES");
    }

    @Test
    void shouldFindExactMatches() {
        List<Searchable> items = Arrays.asList(
                new SimpleSearchable(UUID.randomUUID(), "Red Shoes", "application/json"),
                new SimpleSearchable(UUID.randomUUID(), "Blue Hat", "image/png")
        );

        given(storageService.getAllSearchables())
                .willReturn(items);

        var results = searchService.search("Red Shoes");
        assertThat(results).hasSize(1);
        assertThat(results.iterator().next().getName()).isEqualTo("Red Shoes");
    }

    @Test
    void shouldFindMultipleMatchingItems() {
        List<Searchable> items = Arrays.asList(
                new SimpleSearchable(UUID.randomUUID(), "Sneakers", "application/json"),
                new SimpleSearchable(UUID.randomUUID(), "Boots", "image/png"),
                new SimpleSearchable(UUID.randomUUID(), "High Heels", "text/html")
        );

        given(storageService.getAllSearchables())
                .willReturn(items);

        var results = searchService.search("Shoe");
        assertThat(results).hasSize(3);
    }
}