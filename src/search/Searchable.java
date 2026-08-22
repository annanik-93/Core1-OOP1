package search;

public interface Searchable {
    // метод получения термина поиска
    String getSearchTerm();

    // метод получения типа контента (PRODUCT или ARTICLE)
    String getContentType();

    // метод получения имени Searchable-объекта
    String getName();

    // критерий - метод объявлен как default и выводит заданный формат
    default String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }
}
