package exceptions;

public class VotingAgeCheck {

    public static void checkage(int age) throws InvalidAgeException {
        if (age < 18 || age > 120) {
            throw new InvalidAgeException("not eligible");
        }
        System.out.println("eligible for vote");
    }

    public static void main(String[] args) {
        try {
            checkage(143);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("progradasbda");
    }
}
