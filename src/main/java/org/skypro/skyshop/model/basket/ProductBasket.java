package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;
@Component
@SessionScope
public class ProductBasket {
    private final Map<UUID, Integer> basket;
    public ProductBasket(){
        this.basket = new HashMap<>();
    }
    public void  addProduct(UUID id){
        basket.put(id, basket.getOrDefault(id, 0) + 1);
    }
    public Map<UUID, Integer> AllProducts() {
        return Collections.unmodifiableMap(basket);
    }
}
