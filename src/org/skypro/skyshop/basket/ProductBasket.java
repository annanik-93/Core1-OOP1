package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private final Product[] basket = new Product[5];

    public void addProduct(Product product) {
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] == null) {
                basket[i] = product; //записываем адрес объекта в Кучу
                return; //мгновенный выход (LIFO фрейм удаляется)
            }
        }
        System.out.println("Невозможно добавить продукт");//если цикл завершился и свободных мест (null) нет
    }

    public int getTotalPrice() {//общая стоимость: возвращает итоговое целое число в Стек
        int total = 0;
        for (Product product : basket) {
            if (product != null) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public void printBasket() {//печать содержимого корзины
        int activeProductCount = 0;
        int specialProductCount = 0;

        for (Product product : basket) {
            if (product != null) {
                System.out.println(product);//вывод всех товаров
                activeProductCount++;

                if (product.isSpecial()) {//подсчёт
                    specialProductCount++;
                }
            }
        }

        if (activeProductCount == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + getTotalPrice());
            System.out.println("Специальных товаров: " + specialProductCount);//кол-во спец. товаров
        }
    }

    public boolean hasProduct(String name) {//проверка наличия продукта по совпадению строк имени (boolean)
        for (Product product : basket) {
            if (product != null && product.getName().equals(name)) {
                return true; //нашли совпадение в Куче — возвращаем true
            }
        }
        return false;
    }

    public void clearBasket() {//очистка корзины, обнуление всех ссылок массива в null
        for (int i = 0; i < basket.length; i++) {
            basket[i] = null;
        }
    }
}
