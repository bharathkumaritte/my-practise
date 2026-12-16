package exceptions;

public class BookNotAvailableException extends Exception {

    BookNotAvailableException(String s) {
        super(s);
    }
}
