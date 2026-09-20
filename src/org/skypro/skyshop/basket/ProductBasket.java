package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;
import java.util.*;

public class ProductBasket {
    private final Map<String, List<Product>> basket = new HashMap<>();

    public void addProduct(Product product) {
        if (product != null) {
            basket.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);
        }
    }

    public int getTotalPrice() {
        int total = 0;
        for (List<Product> products : basket.values()) {
            for (Product product : products) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public void printBasket() {
        if (basket.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        int specialProductCount = 0;
        for (List<Product> products : basket.values()) {
            for (Product product : products) {
                System.out.println(product);
                if (product.isSpecial()) {
                    specialProductCount++;
                }
            }
        }

        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + specialProductCount);
    }

    public boolean hasProduct(String name) {
        return basket.containsKey(name);
    }

    public void clearBasket() {
        basket.clear();
    }

    public List<Product> removeProductByName(String name) {
        List<Product> removed = basket.remove(name);
        if (removed == null) {
            return new LinkedList<>();
        }
        return removed;
    }
}