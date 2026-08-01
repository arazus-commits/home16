package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {
    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;
@Test
public void shouldThrowExceptionWhenProductNotFound() {
    java.util.UUID invalidId = java.util.UUID.randomUUID();
    when(storageService.getProductById(invalidId)).thenReturn(java.util.Optional.empty());
    assertThrows(
            NoSuchProductException.class,
            () -> basketService.addProduct(invalidId));
}
@Test
public void shouldAddProductToBasketWhenProductExists(){
    java.util.UUID validId = java.util.UUID.randomUUID();
    Product product = new SimpleProduct("Яблоко", 100,validId);
    when(storageService.getProductById(validId)).thenReturn(java.util.Optional.of(product));
    basketService.addProduct(validId);
    verify(productBasket, times(1)).addProduct(validId);
}
@Test
public void shouldReturnEmptyBasketWhenComponentIsEmpty() {
    when(productBasket.AllProducts()).thenReturn(java.util.Collections.emptyMap());
    UserBasket userBasket = basketService.getUserBasket();
    assertThat(userBasket.getItems()).isEmpty();
    assertThat(userBasket.getTotal()).isZero();
}
@Test
public void shouldReturnCorrectBasketWhenItemsExist() {
    java.util.UUID productId = java.util.UUID.randomUUID();
    Product product = new SimpleProduct("Тестовый товар", 150, productId);
    when(productBasket.AllProducts()).thenReturn(java.util.Map.of(productId, 2));
    when(storageService.getProductById(productId)).thenReturn(java.util.Optional.of(product));
    UserBasket userBasket = basketService.getUserBasket();
    assertThat(userBasket.getItems()).hasSize(1);
    assertThat(userBasket.getTotal()).isEqualTo(300);
}
}
