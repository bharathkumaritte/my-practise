package strings;

public class CharacterCount {

    public static void main(String[] args) {
        String a = "javaEEdave";
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == 'e' || a.charAt(i) == 'E') {
                count++;
            }
        }
        System.out.println(" count is" + count);
    }
}
