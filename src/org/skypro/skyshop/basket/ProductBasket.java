package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    //private final Product[] basket = new Product[5];
    /// критерий - LinkedList, размер условно-нефиксированный
    private final List <Product> basket=new LinkedList<>();

    /// критерий - код вывода «Невозможно добавить продукт» - удален
    public void addProduct(Product product) {
        if (product != null) {
            basket.add(product);
        }
    }

    public int getTotalPrice() {//общая стоимость: возвращает итоговое целое число в Стек
        int total = 0;
        for (Product product : basket) {
            total += product.getPrice();
        }
        return total;
    }

    public void printBasket() {//печать содержимого корзины
        if (basket.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        int specialProductCount = 0;
        for (Product product : basket) {
            System.out.println(product);
            if (product.isSpecial()) {
                specialProductCount++;
            }
        }

        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + specialProductCount);
    }

    public boolean hasProduct(String name) {//проверка наличия продукта по совпадению строк имени (boolean)
        for (Product product : basket) {
            if (product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public void clearBasket() {//очистка корзины, обнуление всех ссылок массива в null
        basket.clear();
    }
    /// критерий - применение Iterator для удаления элементов списка
    /// критерий - возвращение списка всех удаленных продуктов + дубликаты
    /// критерий - при отсутствии продукта возвращается пустой список
    public List<Product> removeProductByName(String name) {
        List<Product> removedProducts = new LinkedList<>();
        Iterator<Product> iterator = basket.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name)) {
                removedProducts.add(product);//добавляем в возвращаемый список +дубликаты)
                iterator.remove();//удаляем через итератор
            }
        }
        return removedProducts; //возвращает пустой список, если совпадений нет
    }
}
