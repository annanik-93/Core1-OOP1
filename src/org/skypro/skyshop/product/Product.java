package org.skypro.skyshop.product;

import search.Searchable;

public abstract class Product implements Searchable {
    private final String name;

    public Product(String name) {
        //// критерий - условие name == null || name.isBlank()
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
}

