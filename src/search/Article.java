package search;

public class Article implements Searchable {
    //критерий- поля объявлены как private final, нет сеттеров
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    //критерий - возвращает имя (title), есть Override
    @Override
    public String getName() {
        return title;
    }

    //критерий - возвр. данные toString,+ Override
    @Override
    public String getSearchTerm() {
        return toString();
    }

    // Критерий: возвращает ARTICLE, присутствует аннотация Override
    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    // Критерий: Строгое соответствие формату из Параметра качества, присутствует Override
    @Override
    public String toString() {
        return title + "\n" + text;
    }
}