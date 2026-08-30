package search;

public class SearchEngine {
    private final Searchable[] searchables; //массив элем. для поиска

    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }

    public void add(Searchable searchable) { //метод находит свободные ячейки, не добавляет элемент при выходе за границы
        for (int i = 0; i < searchables.length; i++) {
            if (searchables[i] == null) {//пустая ли текущая ячейка массива
                searchables[i] = searchable;
                return; //успешно добавили, прерываем метод
            }
        }
        System.out.println("Невозможно добавить элемент для поиска: массив заполнен.");
    }

    //метод поиска - возвращает массив ровно из 5 элементов
    public Searchable[] search(String query) {//query—искомое слово, переменная внутри метода -«запрос»
        Searchable[] results = new Searchable[5];//поиск элементов по текстовому запросу.Каждый, кто вызывает метод search, обязан передать в круглых скобках строку текста. Внутри метода эта строка будет называться словом query
        int count = 0;

        for (Searchable item : searchables) {
            if (item != null) { //null-элементы успешно пропускаются
                if (item.getSearchTerm().contains(query)) { //поиск происходит через вызов contains на результате метода getSearchTerm()
                    results[count] = item;
                    count++;
                    if (count == 5) {
                        break;
                    }
                }
            }
        }
        return results;
    }
    //// критерий - алгоритм поиска наиболее подходящего элемента пункт3
    public Searchable searchBestMatch(String search) throws BestResultNotFound {
        Searchable bestMatch = null;
        int maxMatches = 0;

        for (Searchable item : searchables) {
            //// критерий - есть обработка null в массиве (проверка ячеек массива на заполненность)
            if (item != null) {
                //// критерий - поиск строго по критерию ТЗ — через вызов contains наgetSearchTerm()
                if (item.getSearchTerm().contains(search)) {
                    int currentMatches = countMatches(item.getSearchTerm(), search);

                    if (currentMatches > maxMatches) {
                        maxMatches = currentMatches;
                        bestMatch = item;
                    }
                }
            }
        }

        /// критерий! если объект не найден (bestMatch остался null), выбрасываем собственное исключение
        if (bestMatch == null) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }

    //// вспомогательный метод для подсчета вхождений строки по алгоритму из задания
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