package org.skypro.skyshop;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import search.Article;
import search.BestResultNotFound;
import search.SearchEngine;
import search.Searchable;

import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("\nЧАСТЬ 1 - из предыдущего задания");

        ///!критерий - в main работает без изменений для стандартных методов!
        ProductBasket myBasket = new ProductBasket();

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
        System.out.println();

        /// !лимита больше нет, продукт успешно добавится - "Невозможно добавить" удалено"
        myBasket.addProduct(keyboard);
        System.out.println("Продукты успешно отправлены на склад корзины.");

        System.out.println("\n2. Печать содержимого корзины с несколькими товарами");
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n3. Получение общей стоимости корзины");
        System.out.println("Текущая стоимость корзины: " + myBasket.getTotalPrice());
        System.out.println();

        /// !СЦЕНАРИЙ - удаление по имени
        System.out.println("\n----Проверка удаления элементов");

        /// удалить существующий продукт из корзины + вывести удаленные продукты на экран
        String targetForRemove = "Наушники";
        System.out.println("Попытка удалить из корзины продукт: '" + targetForRemove + "'");
        List<Product> removed = myBasket.removeProductByName(targetForRemove);
        System.out.println("Удаленные продукты: " + removed);

        /// вывести содержимое корзины с помощью метода printBasket
        System.out.println("\nСодержимое корзины после удаления '" + targetForRemove + "':");
        myBasket.printBasket();

        /// удалить несуществующий продукт
        String fakeTarget = "Холодильник";
        System.out.println("\nПопытка удалить из корзины продукт: '" + fakeTarget + "'");
        List<Product> emptyRemovedList = myBasket.removeProductByName(fakeTarget);

        /// !критерий - проверка, что список удаленных продуктов пустой и вывести сообщение “Список пуст”
        if (emptyRemovedList.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            System.out.println("Удаленные продукты: " + emptyRemovedList);
        }

        /// !СЦЕНАРИЙ - вывести содержимое корзины на экран
        System.out.println("\nСодержимое корзины после второй попытки удаления:");
        myBasket.printBasket();
        System.out.println("---------------------------------------\n");


        System.out.println("\n4. Поиск товара, который ЕСТЬ в корзину");
        String searchTarget1 = "Наушники";
        System.out.println("Есть ли '" + searchTarget1 + "' в корзине? - " + myBasket.hasProduct(searchTarget1));
        System.out.println();

        System.out.println("\n5. Поиск товара, которого НЕТ в корзине");
        String searchTarget2 = "Клавиатура"; // удаляли, она на месте
        System.out.println("Есть ли '" + searchTarget2 + "' в корзине? -- " + myBasket.hasProduct(searchTarget2));
        System.out.println();

        System.out.println("\n6. Очистка корзины");
        myBasket.clearBasket();
        System.out.println("Все ссылки массива переведены в состояние null.");
        System.out.println();

        System.out.println("\n7. Печать содержимого пустой корзины");
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n8. Получение стоимости пустой корзины");
        System.out.println("Стоимость пустой корзины: " + myBasket.getTotalPrice());
        System.out.println();

        System.out.println("\n9. Поиск товара по имени в пустой корзине");
        System.out.println("Поиск '" + searchTarget1 + "' в пустой корзине -- " + myBasket.hasProduct(searchTarget1));

        // ЧАСТЬ 2 - тестирование
        System.out.println("\nЧАСТЬ 2 - тестирование");

        SearchEngine engine = new SearchEngine(15); //создаём объект типа SearchEngine с запасом мест
        engine.add(phone); //добавляем товары - add в class Product implements Searchable
        engine.add(laptop);
        engine.add(headphones);
        engine.add(watch);
        engine.add(mouse);
        engine.add(keyboard);

        //создаем несколько объектов типа Article(статья) и добавляем их в SearchEngine
        Article article1 = new Article(
                "Как выбрать Смартфон в 2026 году",
                "При выборе смартфона обращайте внимание на процессор и автономность устройства."
        );
        Article article2 = new Article(
                "Обзор игрового Ноутбука",
                "Этот мощный ноутбук тянет все современные игры на ультра-настройках, но игровая мышь вам все равно понадобится."
        );
        Article article3 = new Article(
                "Гид по беспроводным Наушникам",
                "Хорошие Наушники стали неотъемлемой частью нашей жизни. Качество звука решает всё."
        );

        //добавляем статьи в тот же самый поисковый движок, они укладываются в тот же массив сразу после товаров
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        /// !критерий - вызов поиска в методе main адаптирован к новому типу результата List<Searchable>
        System.out.println("\nПоиск по строке: 'Смартфон'");
        printEngineResults(engine.search("Смартфон"));

        System.out.println("\nПоиск по строке: 'Ноутбук'");
        printEngineResults(engine.search("Ноутбук"));

        System.out.println("\nПоиск по строке: 'мышь' (теперь выведет ВСЕ результаты)");
        printEngineResults(engine.search("мышь"));

        System.out.println("\nПоиск по строке: 'наушники' (регистрозависимый поиск)");
        printEngineResults(engine.search("наушники"));

        System.out.println("\nПоиск по строке: 'о' (выведет ВСЕ совпадения, ограничение в 5 элементов убрано)");
        printEngineResults(engine.search("о"));

        // --- ВЫЗОВЫ СТАНДАРТНОГО ПОИСКА ИЗ ВАШЕГО ЗАПРОСА ---
        //вызываем метода search с демонстрацией через Arrays.toString() поиск по разным строкам?
//        System.out.println("\nПоиск по строке: 'Смартфон'");
//        printEngineResults(engine.search("Смартфон"));
//
//        System.out.println("\nПоиск по строке: 'Ноутбук'");
//        printEngineResults(engine.search("Ноутбук"));
//
//        System.out.println("\nПоиск по строке: 'мышь' (проверка поиска внутри текста статьи)");
//        printEngineResults(engine.search("мышь"));
//
//        System.out.println("\nПоиск по строке: 'наушники' (с маленькой буквы — ничего не найдет, так как поиск регистрозависим)");
//        printEngineResults(engine.search("наушники"));
//
//        System.out.println("\nПоиск по строке: 'о' (проверка ограничения результатов максимум в 5 элементов)");
//        printEngineResults(engine.search("о"));


        // ИСКЛЮЧЕНИЯ ДАННЫХ
        System.out.println("\n Исключения данных");

        try {
            System.out.println("Попытка создать продукт с пробелами вместо названия:");
            Product badProduct1 = new SimpleProduct("   ", 1500);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        try {
            System.out.println("\nПопытка создать SimpleProduct с ценой 0:");
            Product badProduct2 = new SimpleProduct("Игровая мышь", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

//        try {
//            System.out.println("\nПопытка создать DiscountedProduct с ценой -500:");
//            Product badProduct3 = new DiscountedProduct("Коврик", -500, 20);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Перехвачено исключение: " + e.getMessage());
//        }

        try {
            System.out.println("\nПопытка создать DiscountedProduct со скидкой 125%:");
            Product badProduct4 = new DiscountedProduct("Монитор", 25000, 125);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }


        // ТЕСТИРОВАНИЕ наиболее подходящего элемента
        System.out.println("\n Тестирование наиболее подходящего элемента");

        // Вариант 1 - Успешный поиск самого подходящего элемента
        try {
            String query1 = "Ноутбук";
            System.out.println("Ищем лучшее совпадение по запросу '" + query1 + "':");
            Searchable bestMatch = engine.searchBestMatch(query1);
            System.out.println("Найдено лучшее совпадение: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }

        // Вариант 2 - Обработка ситуации, когда подходящий элемент не найден
        System.out.println();
        try {
            String query2 = "Холодильник";
            System.out.println("Ищем лучшее совпадение по запросу '" + query2 + "':");
            Searchable bestMatch = engine.searchBestMatch(query2);
            System.out.println("Найдено лучшее совпадение: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Перехвачено проверяемое исключение: " + e.getMessage());
        }
    }

    /// !критерий - метод адаптирован к новому типу результата List<Searchable>
    private static void printEngineResults(List<Searchable> searchResults) {
        System.out.println("Сырой вывод списка результатов: " + searchResults);
        System.out.println("Результаты:");
        if (searchResults.isEmpty()) {
            System.out.println("  [Ничего не найдено]");
            return;
        }
        for (Searchable item : searchResults) {
            System.out.println("  " + item.getStringRepresentation());
        }
    }
}

/*
строка 88 engine.add(phone);
Пошаговая логика: что происходит в памяти?
-В классе App вы создали объект статьи: Article article1 = new Article("...", "...");. В Куче выделилось место под данные статьи.
-Вы пишете: engine.add(article1);.
-Компьютер смотрит в класс SearchEngine, находит там метод add и передает адрес вашей статьи в параметр searchable.
-Метод add бежит по своему внутреннему массиву Searchable[] и ищет пустую ячейку (где лежит null).
-Допустим, ячейки с 0 по 5 уже заняты товарами. Компьютер находит свободную ячейку под индексом
-Строка searchables[i] = searchable; копирует адрес статьи в ячейку №6 вашего поискового движка.

Итог: Теперь объект статьи лежит в одном общем массиве вместе с товарами.
Поисковый движок не знает деталей устройства статьи, но он точно знает, что у элемента в ячейке
№6 можно будет позже вызвать метод .getSearchTerm() для поиска ключевых слов.
 */

