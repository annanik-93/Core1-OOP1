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

    //критерий - возвращает ARTICLE, + Override
    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    //критерий- формат из Параметра качества,+ Override
    @Override
    public String toString() {
        return title + "\n" + text;
    }
}