package search;

import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
    /// критерий- LinkedList для хранения элементов
    private final List<Searchable> searchables = new LinkedList<>();

    /// конструктор принимает size для совместимости, но размер списка теперь динамический
    public SearchEngine(int size) {
    }

    public void add(Searchable searchable) { //метод находит свободные ячейки, не добавляет элемент при выходе за границы
        if (searchable != null) {
            searchables.add(searchable);
        }
    }

    ///критерий - метод search() возвращает все результаты
    public List<Searchable> search(String query) {
        List<Searchable> results = new LinkedList<>();

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                results.add(item); //добавляем все совпадения без ограничений в 5 штук
            }
        }
        return results;
    }

    //// критерий - алгоритм поиска наиболее подходящего элемента пункт3
    public Searchable searchBestMatch(String search) throws BestResultNotFound {
        Searchable bestMatch = null;
        int maxMatches = 0;

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(search)) {
                int currentMatches = countMatches(item.getSearchTerm(), search);

                if (currentMatches > maxMatches) {
                    maxMatches = currentMatches;
                    bestMatch = item;
                }
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }

    //метод для подсчета вхождений строки по алгоритму
    private int countMatches(String str, String substring) {
        if (substring == null || substring.isBlank() || str == null) {
            return 0;
        }

        int count = 0;
        int index = 0;
        int substringIndex = str.indexOf(substring, index);

        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = str.indexOf(substring, index);
        }
        return count;
    }
}
/* В этом классе прописана сама логика укладывания статьи в коробку.

item — мы берем тот самый конкретный объект, который цикл достал из массива на текущем шаге.

.getSearchTerm() — мы вызываем метод у этого объекта. Этот метод (он объявлен в интерфейсе/классе Searchable)
заходит внутрь объекта и достает из него текст, по которому разрешено делать поиск. Например, если наш объект
— это книга, метод вернет строку с ее названием: "Философия Java".

.contains(query) — это стандартный метод для работы со строками в Java. Он проверяет:
«Содержится ли строка query (наш поисковый запрос) внутри текста, который мы только что достали?»

Как это вычисляется в голове у компьютера (на примере):
Допустим, пользователь ищет слово "Java" (значит, query = "Java").Цикл дошел до книги «Философия Java».

Компьютер видит: if (item.getSearchTerm().contains(query))
Выполняет item.getSearchTerm()--- получает строку "Философия Java".
Строка подставляется в код, и получается: if ("Философия Java".contains("Java"))
Метод contains смотрит, есть ли кусочек "Java" внутри "Философия Java".
Ответ: Да, есть (true).Условие if выполнилось, компьютер заходит внутрь и сохраняет эту книгу в результаты.
 */