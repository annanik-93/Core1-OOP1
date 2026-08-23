package org.skypro.skyshop;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import search.Article;
import search.SearchEngine;
import search.Searchable;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        System.out.println("\nЧАСТЬ 1 - из предыдущего задания");

        //инициализация объекта корзины в классе App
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

        // ЧАСТЬ 2 - тестирование
        System.out.println("\nЧАСТЬ 2 - тестирование");

        //создаём объект типа SearchEngine с запасом мест
        SearchEngine engine = new SearchEngine(15);

        //добавляем товары - add в class Product implements Searchable
        engine.add(phone);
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
        ///прописуем в SearchEngine, Article,Searchable
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        //вызываем метода search с демонстрацией через Arrays.toString() поиск по разным строкам?
        System.out.println("\nПоиск по строке: 'Смартфон'");
        printEngineResults(engine.search("Смартфон"));

        System.out.println("\nПоиск по строке: 'Ноутбук'");
        printEngineResults(engine.search("Ноутбук"));

        System.out.println("\nПоиск по строке: 'мышь' (проверка поиска внутри текста статьи)");
        printEngineResults(engine.search("мышь"));

        System.out.println("\nПоиск по строке: 'наушники' (с маленькой буквы — ничего не найдет, так как поиск регистрозависим)");
        printEngineResults(engine.search("наушники"));

        System.out.println("\nПоиск по строке: 'о' (проверка ограничения результатов максимум в 5 элементов)");
        printEngineResults(engine.search("о"));
    }

    //метод-помощник для демонстрации результатов поиска,который возвращает нам массив результатов (Searchable[])
    private static void printEngineResults(Searchable[] searchResults) {
        //вывод - сырой массив через Arrays.toString по заданию
        System.out.println("Сырой вывод массива: " + Arrays.toString(searchResults));

        //выводим правильно (getStringRepresentation)
        System.out.println("Результаты:");
        boolean empty = true;
        for (Searchable item : searchResults) {
            if (item != null) {
                System.out.println("  " + item.getStringRepresentation());
                empty = false;
            }
        }
        if (empty) {
            System.out.println("  [Ничего не найдено]");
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

