package org.skypro.skyshop.product;

import search.Searchable;

import java.util.Objects;

public abstract class Product implements Searchable {
    private final String name;

    public Product(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым, null или состоять только из пробелов.");
        }
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSearchTerm() {
        return name;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //проверка на равенство ссылок
        if (o == null || getClass() != o.getClass()) return false; //проверка на null и класс
        Product product = (Product) o;
        return Objects.equals(name, product.name); //сравнение по имени
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
