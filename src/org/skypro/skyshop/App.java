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
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        System.out.println("\n=== ЧАСТЬ 1 - Корзина на HashMap ===");

        /// !критерий - main для корзины работает без изменений для стандартных методов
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
        myBasket.addProduct(keyboard);
        System.out.println("Продукты успешно отправлены на склад корзины.");

        System.out.println("\n2. Печать содержимого корзины");
        myBasket.printBasket();
        System.out.println();

        System.out.println("\n3. Получение общей стоимости корзины");
        System.out.println("Текущая стоимость корзины: " + myBasket.getTotalPrice());
        System.out.println();

        // !СЦЕНАРИЙ - удаление по имени
        System.out.println("\n----Проверка удаления элементов");
        String targetForRemove = "Наушники";
        System.out.println("Попытка удалить из корзины продукт: '" + targetForRemove + "'");

        List<Product> removed = myBasket.removeProductByName(targetForRemove);
        System.out.print("Удаленные продукты: ");
        /// !критерий - перебор списка, полученного по имени продукта, происходит через foreach
        for (Product p : removed) {
            System.out.print(p + " ");
        }
        System.out.println();


        System.out.println("\nСодержимое корзины после удаления '" + targetForRemove + "':");
        myBasket.printBasket();

        // удалить несуществующий продукт
        String fakeTarget = "Холодильник";
        System.out.println("\nПопытка удалить из корзины продукт: '" + fakeTarget + "'");
        List<Product> emptyRemovedList = myBasket.removeProductByName(fakeTarget);

        /// !критерий - проверка, что список удаленных продуктов пустой и вывести сообщение “Список пуст”
        if (emptyRemovedList.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            System.out.println("Удаленные продукты: " + emptyRemovedList);
        }

        // СЦЕНАРИЙ - вывести содержимое корзины на экран
        System.out.println("\nСодержимое корзины после второй попытки удаления:");
        myBasket.printBasket();
        System.out.println("---------------------------------------\n");


        System.out.println("\n4. Поиск товара, который ЕСТЬ в корзине");
        System.out.println("Есть ли 'Смартфон' в корзине? - " + myBasket.hasProduct("Смартфон"));
        System.out.println();

        System.out.println("\n5. Поиск товара, которого НЕТ в корзине");
        System.out.println("Есть ли 'Наушники' в корзине? -- " + myBasket.hasProduct("Наушники"));

        System.out.println("\n6. Очистка корзины");
        myBasket.clearBasket();

        System.out.println("\n7. Печать содержимого пустой корзины");
        myBasket.printBasket();


        System.out.println("\n=== ЧАСТЬ 2 - Поисковый движок на TreeMap ===");

        SearchEngine engine = new SearchEngine(15);
        engine.add(phone);
        engine.add(laptop);
        engine.add(headphones);
        engine.add(watch);
        engine.add(mouse);
        engine.add(keyboard);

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

        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        System.out.println("\nПоиск по строке: 'Смартфон'");
        printEngineResults(engine.search("Смартфон"));

        System.out.println("\nПоиск по строке: 'Ноутбук'");
        printEngineResults(engine.search("Ноутбук"));

        System.out.println("\nПоиск по строке: 'мышь'");
        printEngineResults(engine.search("мышь"));

        System.out.println("\nПоиск по строке: 'о' (результаты будут отсортированы по алфавиту!)");
        printEngineResults(engine.search("о"));


        System.out.println("\n=== Исключения данных ===");
        try {
            Product badProduct1 = new SimpleProduct("   ", 1500);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        System.out.println("\n=== Тестирование наиболее подходящего элемента ===");
        try {
            String query1 = "Ноутбук";
            System.out.println("Ищем лучшее совпадение по запросу '" + query1 + "':");
            Searchable bestMatch = engine.searchBestMatch(query1);
            System.out.println("Найдено лучшее совпадение: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }
    }

    private static void printEngineResults(Map<String, Searchable> searchResults) {
        System.out.println("Сырой вывод мапы результатов: " + searchResults);
        System.out.println("Результаты (в алфавитном порядке):");
        if (searchResults.isEmpty()) {
            System.out.println("  [Ничего не найдено]");
            return;
        }
        /// критерий - все элементы выводятся в алфавитном порядке за счет вызова values() на результате метода поиска
        for (Searchable item : searchResults.values()) {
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

