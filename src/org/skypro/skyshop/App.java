package org.skypro.skyshop;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        //инициализация объекта корзины в классе App
        ProductBasket myBasket = new ProductBasket();

        // !критерий!созданы товары специальных типов вместо SimpleProduct для проверки
        Product phone = new SimpleProduct("Смартфон", 45000);
        Product laptop = new DiscountedProduct("Ноутбук", 100000, 20); //спеццена 80 000
        Product headphones = new FixPriceProduct("Наушники"); //спеццена 2 000
        Product watch = new DiscountedProduct("Умные часы", 20000, 10); //спеццена 18 000
        Product mouse = new SimpleProduct("Мышь", 3500);
        Product keyboard = new SimpleProduct("Клавиатура", 6000);

        System.out.println("\n1. Добавление продуктов в корзину");
        myBasket.addProduct(phone);
        myBasket.addProduct(laptop);
        myBasket.addProduct(headphones);
        myBasket.addProduct(watch);
        myBasket.addProduct(mouse);
        System.out.println("Продукты успешно отправлены на склад корзины.");
        System.out.println();

        System.out.println("\n2. Добавление в заполненную корзину (Превышение лимита в 5 мест)");
        //НО ожидаем вывод сообщения: "Невозможно добавить продукт"
        myBasket.addProduct(keyboard);
        System.out.println();

        System.out.println("\n3. Печать содержимого корзины с несколькими товарами");
        // Проверяем правильность вывода строк и счетчика (Специальных товаров должно быть: 3)
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n4. Получение общей стоимости корзины");
        // Ожидаем: 45000 + 80000 + 2000 + 18000 + 3500 = 148500
        System.out.println("Текущая стоимость корзины: " + myBasket.getTotalPrice());
        System.out.println();

        System.out.println("\n5. Поиск товара, который ЕСТЬ в корзину");
        String searchTarget1 = "Наушники";
        System.out.println("Есть ли '" + searchTarget1 + "' в корзине? - " + myBasket.hasProduct(searchTarget1));
        System.out.println();

        System.out.println("\n6. Поиск товара, которого НЕТ в корзине");
        String searchTarget2 = "Клавиатура";
        System.out.println("Есть ли '" + searchTarget2 + "' в корзине? -- " + myBasket.hasProduct(searchTarget2));
        System.out.println();

        System.out.println("\n7. Очистка корзины");
        myBasket.clearBasket();
        System.out.println("Все ссылки массива переведены в состояние null.");
        System.out.println();

        System.out.println("\n8. Печать содержимого пустой корзины");
        //вывод сообщения: "в корзине пусто"
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n9. Получение стоимости пустой корзины");
        //смотрим, не падает ли программа — ожидаем вывод 0
        System.out.println("Стоимость пустой корзины: " + myBasket.getTotalPrice());
        System.out.println();

        System.out.println("\n10. Поиск товара по имени в пустой корзине");
        //тест корзины: поиск в массиве, где все элементы равны null
        System.out.println("Поиск '" + searchTarget1 + "' в пустой корзине -- " + myBasket.hasProduct(searchTarget1));

    }
}
