package search;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final List<Searchable> searchables = new LinkedList<>();

    public SearchEngine(int size) {
    }

    public void add(Searchable searchable) {
        if (searchable != null) {
            searchables.add(searchable);
        }
    }

    // !критерий - метод возвращает TreeMap, где каждый ключ соответствует уникальному имени объекта
    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> results = new TreeMap<>();

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                results.put(item.getName(), item);
            }
        }
        return results;
    }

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