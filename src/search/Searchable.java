    package search;

    public interface Searchable {

        String getSearchTerm();//получение термина поиска
        String getContentType();//получение типа контента (PRODUCT или ARTICLE)
        String getName(); //получение имени Searchable-объекта

        default String getStringRepresentation() {
            return getName() + " — " + getContentType();
        }
    }
