package search;

//критерий - объявление класса и наследование от Exception
public class BestResultNotFound extends Exception{
    //критерий - сообщение включает переданный search
    public BestResultNotFound(String search) {
        super("Для поискового запроса '" + search + "' не нашлось подходящего результата.");
    }
}
