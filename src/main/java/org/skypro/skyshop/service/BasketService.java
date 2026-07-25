package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BasketService {
    private final ProductBasket component;
    private  final StorageService storageService;
    public BasketService(ProductBasket component, StorageService storageService){
        this.component = component;
        this.storageService = storageService;
    }
    public void  addProduct(UUID id){
        Optional<Product> productOptional = storageService.getProductById(id);
        if (productOptional.isEmpty()) {
            throw new NoSuchProductException();
        }
            else {
                component.addProduct(id);
            }
        }
        public UserBasket getUserBasket (){
            List<BasketItem> items = component.AllProducts().entrySet().stream()
                    .map(entry -> {
                        Product product = storageService.getProductById(entry.getKey())
                                .orElseThrow(NoSuchProductException::new);
                        return new BasketItem(product, entry.getValue());
                    })
                    .collect(java.util.stream.Collectors.toList());

            return new UserBasket(items);
        }
    }


