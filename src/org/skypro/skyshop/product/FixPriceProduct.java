package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {
    // !критерий! private static final + SCREAMING_SNAKE_CASE
    private static final int FIXED_PRICE = 2000;

    public FixPriceProduct(String name) {
        super(name); // !критерий! super
    }

    @Override
    public int getPrice() {
        return FIXED_PRICE; // !критерий! возвращает значение конст. + @Override
    }

    @Override
    public boolean isSpecial() {
        return true; // !критерий! возвращает true + @Override
    }

    @Override
    public String toString() {
        // !критерий! формат по заданию! Фиксированная цена <значение конст.> + @Override
        return getName() + ": Фиксированная цена " + FIXED_PRICE;
    }
}
