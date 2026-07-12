package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    private int price;
    public SimpleProduct(String nameProduct, int price, UUID id) {
        super(nameProduct, id);
        if (price < 1) {
            throw new IllegalArgumentException(nameProduct + "Цена ниже 1");
        }
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return getNameProduct() + " : " + price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

}
