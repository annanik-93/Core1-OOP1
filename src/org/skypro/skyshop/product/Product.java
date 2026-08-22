package org.skypro.skyshop.product;

import search.Searchable;

public abstract class  Product implements Searchable {//реализует интерфейс Searchable
    private final String name;

    public Product(String name) {
        this.name = name;
    }

    //критерий - метод возвр. имя товара, +Override
    @Override
    public String getName() {
        return name;
    }

    //критерий - метод возвр. имя товара как термин поиска,+ Override
    @Override
    public String getSearchTerm() {
        return name;
    }

    //критерий - метод возвр.PRODUCT,+Override
    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();
}

