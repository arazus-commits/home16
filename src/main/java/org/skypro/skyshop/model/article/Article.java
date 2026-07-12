package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private final String nameАrticle;
    private final String textАrticle;
    private final UUID id;
    @Override
    public UUID getId() {
        return id;
    }
    public Article(String nameАrticle, String textАrticle, UUID id) {
        this.nameАrticle = nameАrticle;
        this.textАrticle = textАrticle;
        this.id = id;
    }
    public String getNameАrticle() {
        return nameАrticle;
    }
    public String getTextАrticle() {
        return textАrticle;
    }

    @Override
    public String toString() {
        return getNameАrticle() +"\n" + getTextАrticle();
    }
    @Override
    @JsonIgnore
    public String getSearchTerm() {
        return getNameАrticle() + " - " + getTextАrticle();
    }
    @Override
    @JsonIgnore
    public String getСontent() {
        return "ARTICLE";
    }
    @Override
    public String getName() {
        return getNameАrticle();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(nameАrticle, article.nameАrticle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nameАrticle);
    }
}
