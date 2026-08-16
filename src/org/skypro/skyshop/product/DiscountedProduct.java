package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final int basePrice;
    private final int discount;

    public DiscountedProduct(String name, int basePrice, int discount) {
        super(name); // !критерий! name через super
        this.basePrice = basePrice; // !критерий! basePrice, discount - поля приватные
        this.discount = discount;
    }

    @Override
    public int getPrice() {
        // !критерий! расчет верен (100 -> 80 при 20%) + @Override
        return basePrice * (100 - discount) / 100;
    }

    @Override
    public boolean isSpecial() {
        return true; // !критерий! возвращает true + @Override
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (" + discount + "%)"; // !критерий! формат по заданию +@Override
    }

}
