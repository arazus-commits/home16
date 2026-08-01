package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;


import java.util.Collection;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {
    @Mock
    private StorageService storageService;
    @InjectMocks
    private SearchService searchService;

    @Test
    public void shouldReturnEmptyCollectionWhenStorageIsEmpty () {

        when(storageService.getAllSearchable()).thenReturn(List.of());

        Collection<SearchResult> results = searchService.search("ЛюбоеСлово");

        assertThat(results).isEmpty();


    }

    @Test
    public void shouldReturnEmptyCollectionWhenNoMatchesFound() {
 Product product = new SimpleProduct("Яблоко", 150, java.util.UUID.randomUUID());
        when(storageService.getAllSearchable()).thenReturn(List.of(product));
        Collection<SearchResult> results = searchService.search("Груша");
        assertThat(results).isEmpty();
    }

    @Test
    public void shouldReturnProductWhenMatchesExist() {
        Product product = new SimpleProduct("TestProduct", 150, java.util.UUID.randomUUID());
        when(storageService.getAllSearchable()).thenReturn(List.of(product));
        Collection<SearchResult> results = searchService.search("Test");
        assertThat(results).hasSize(1);
    }

}
