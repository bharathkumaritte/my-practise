package exceptions;

public class BookNotFoundException extends Exception {

    BookNotFoundException(String s) {
        super(s);
    }
}
