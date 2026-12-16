package exceptions;

public class InvalidAgeException extends Exception {

    InvalidAgeException(String s) {
        super(s); // msg will not print if there is no super here
    }
    //super();
}
