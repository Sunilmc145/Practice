package Grooming;

public class AlternateCaseConverter {
    public static void main(String[] args) {
        String input = "hello world!";
        String output = "";
        boolean upper = true;

        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                output += (upper ? Character.toUpperCase(ch) : Character.toLowerCase(ch));
                upper = !upper;
            } else {
                output += ch;
                upper = true; 
            }
        }

        System.out.println(output);
    }
}
