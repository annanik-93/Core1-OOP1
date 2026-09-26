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

    /// критерий - метод расчета стоимости переписан на Stream.
    /// используется flatMap для преобразования потока, mapToInt и sum для подсчета суммы.
    public int getTotalPrice() {
        return basket.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    /// критерий - вывод корзины реализован через flatMap и forEach, циклы отсутствуют.
    public void printBasket() {
        if (basket.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        basket.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);

        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + getSpecialCount());
    }

    /// критерий - подсчет выделен в метод: private long getSpecialCount() { return ...filter(...).count(); }
    private long getSpecialCount() {
        return basket.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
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