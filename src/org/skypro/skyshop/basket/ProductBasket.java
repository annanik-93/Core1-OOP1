package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;

public class ProductBasket {
    //инициализируем массив - корзину продуктов, прямой доступ к массиву невозможен
    private final Product[] basket = new Product[5];

    //метод: принимает продукт, ничего не возвращает (void)
    public void addProduct(Product product) {
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] == null) {
                basket[i] = product; //записываем адрес объекта в Кучу
                return; //мгновенный выход (LIFO фрейм удаляется)
            }
        }
        //если цикл завершился и свободных мест (null) нет
        System.out.println("Невозможно добавить продукт");
    }

    //общая стоимость: возвращает итоговое целое число в Стек
    public int getTotalPrice() {
        int total = 0;
        for (Product product : basket) {
            if (product != null) {
                total += product.getPrice();
            }
        }
        return total;
    }

    //печать содержимого корзины
    public void printBasket() {
        int activeProductCount = 0;
        int specialProductCount = 0;

        for (Product product : basket) {
            if (product != null) {
                // !критерий! вывод всех товаров через toString()
                System.out.println(product);
                activeProductCount++;

                // !критерий! подсчет через метод isSpecial
                if (product.isSpecial()) {
                    specialProductCount++;
                }
            }
        }

        if (activeProductCount == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + getTotalPrice());
            // !критерий! вывод: «Специальных товаров: <Количество>»
            System.out.println("Специальных товаров: " + specialProductCount);
        }
    }

    //проверка наличия продукта по совпадению строк имени (boolean)
    public boolean hasProduct(String name) {
        for (Product product : basket) {
            if (product != null && product.getName().equals(name)) {
                return true; //нашли совпадение в Куче — возвращаем true
            }
        }
        return false;
    }

    // Очистка корзины: обнуление всех ссылок массива в null
    public void clearBasket() {
        for (int i = 0; i < basket.length; i++) {
            basket[i] = null;
        }
    }
}
