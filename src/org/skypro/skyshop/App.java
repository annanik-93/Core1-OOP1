package org.skypro.skyshop;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        //инициализация объекта корзины в классе App
        ProductBasket myBasket = new ProductBasket();

        //создание тестовых объектов продуктов (6-ой лишний)
        Product phone = new Product("Смартфон", 45000);
        Product laptop = new Product("Ноутбук", 95000);
        Product headphones = new Product("Наушники", 12000);
        Product watch = new Product("Умные часы", 18000);
        Product mouse = new Product("Мышь", 3500);
        Product keyboard = new Product("Клавиатура", 6000); // 6-й лишний продукт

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
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n4. Получение общей стоимости корзины");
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
