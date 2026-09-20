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
import java.util.Set;

public class App {
    public static void main(String[] args) {
        System.out.println("\n=== ЧАСТЬ 1 - Тестирование Корзины ===");
        /// критерий - программа работает без изменений в функциональности корзины
        ProductBasket myBasket = new ProductBasket();

        Product phone = new SimpleProduct("Смартфон", 45000);
        Product laptop = new DiscountedProduct("Ноутбук", 100000, 20);
        Product headphones = new FixPriceProduct("Наушники");
        Product watch = new SimpleProduct("Часы", 20000);
        Product mouse = new SimpleProduct("Мышь", 3500);
        Product keyboard = new SimpleProduct("Клавиатура", 6000);

        myBasket.addProduct(phone);
        myBasket.addProduct(laptop);
        myBasket.addProduct(headphones);
        myBasket.addProduct(watch);
        myBasket.addProduct(mouse);
        myBasket.addProduct(keyboard);

        System.out.println("Печать корзины:");
        myBasket.printBasket();

        System.out.println("\n=== ЧАСТЬ 2 - Тестирование Поискового движка ===");
        SearchEngine engine = new SearchEngine(15);

        engine.add(phone);
        engine.add(laptop);
        engine.add(headphones);
        engine.add(watch);
        engine.add(mouse);
        engine.add(keyboard);

        /// проверка Задания 1 - Попытка добавить дубликат (HashSet отфильтрует его)
        Product duplicatePhone = new SimpleProduct("Смартфон", 99999);
        engine.add(duplicatePhone);

        Article article1 = new Article(
                "Как выбрать Смартфон в 2026 году",
                "При выборе смартфона обращайте внимание на процессор."
        );
        Article article2 = new Article(
                "Обзор игрового Ноутбука",
                "Этот мощный ноутбук тянет все современные игры на ультра-настройках."
        );

        engine.add(article1);
        engine.add(article2);

        /// проверка Задания 2 - Вывод результатов по нашему компаратору
        System.out.println("\nПоиск по строке: 'о' (результаты отсортированы компаратором):");
        printEngineResults(engine.search("о"));

        System.out.println("\nПоиск несуществующего слова:");
        printEngineResults(engine.search("Холодильник"));
    }

    /// критерий - Вывод результатов поиска адаптирован к типу Set<Searchable>
    private static void printEngineResults(Set<Searchable> searchResults) {
        System.out.println("Сырой вывод множества результатов: " + searchResults);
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


