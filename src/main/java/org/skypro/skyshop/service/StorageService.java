package org.skypro.skyshop.service;
import java.util.*;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;
import org.skypro.skyshop.model.product.*;
@Service
public class StorageService {
private final Map<UUID, Product> products;
private final Map<UUID,Article> article;

    public StorageService() {

        this.products = new HashMap<>();
        this.article = new HashMap<>();
        this.addTestingData();

    }
    public Collection<Product> getAllProducts() {
        return products.values();
    }
    public Collection<Article> getAllArticle() {
        return article.values();
    }
    private void addTestingData() {
       UUID id1 =  UUID.randomUUID();
        Product apple = new SimpleProduct("Яблоко", 150, id1);
        products.put(id1, apple);
        UUID id2 =  UUID.randomUUID();
        Product two = new SimpleProduct("Груша", 130, id2);
        products.put(id2, two);
        UUID id3 =  UUID.randomUUID();
        Article fri = new Article("Груша2", "sdd", id3);
        article.put(id3, fri);
    }
    public Collection<Searchable> getAllSearchable() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(article.values());
        return all;
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}
