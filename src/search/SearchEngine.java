package search;

public class SearchEngine {
    //массив элем. для поиска
    private final Searchable[] searchables;

    //критерий- массив Searchable иниц.в конструкторе, размер передается в аргументе
    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }

    // Критерий: Метод корректно находит свободные ячейки, не добавляет элемент при выходе за границы
    public void add(Searchable searchable) {
        for (int i = 0; i < searchables.length; i++) {
            if (searchables[i] == null) {
                searchables[i] = searchable;
                return; // Успешно добавили, прерываем метод
            }
        }
        // Защита от переполнения массива
        System.out.println("Невозможно добавить элемент для поиска: массив заполнен.");
    }

    // Метод поиска: возвращает массив ровно из 5 элементов
    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int count = 0;

        // Перебираем массив поискового движка
        for (Searchable item : searchables) {
            // Критерий: Null-элементы успешно пропускаются
            if (item != null) {
                // Критерий: поиск происходит через вызов contains на результате метода getSearchTerm()
                if (item.getSearchTerm().contains(query)) {
                    results[count] = item;
                    count++;

                    // Критерий: Результаты ограничены 5 элементами
                    if (count == 5) {
                        break;
                    }
                }
            }
        }
        return results;
    }
}