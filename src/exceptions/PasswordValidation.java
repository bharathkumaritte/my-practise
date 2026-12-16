package exceptions;

/*1. Password Length Validation
Scenario:
A user is creating an account. The password must contain at least 8 characters. If the password is shorter, throw a custom exception.
*/
public class PasswordValidation {

    public static void Checkpass(String s) throws InvalidPasswordException {
        if (s.length() < 8) {
            new InvalidPasswordException("pass word less than 8 try agin");
        }
        System.out.println("the password is strong");
    }

    public static void main(String[] args) {
        try {
            Checkpass("bharath");
        } catch (InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}
