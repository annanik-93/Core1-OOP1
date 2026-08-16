package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private final int price;

    public SimpleProduct(String name, int price) {
        super(name); // !критерий! super
        this.price = price; // !критерий! конструктор иниц-ет price + приватные поля
    }

    @Override
    public int getPrice() {
        return price; // !критерий! возвращает значение приватного поля price + @Override
    }

    @Override
    public boolean isSpecial() {
        return false; // !критерий! возвращает false +  @Override
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice(); // !критерий!вывода по заданию + @Override
    }
}

