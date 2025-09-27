package Grooming;

public class ReplaceVowels {
    public static String replaceVowels(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                result = result + i;
            } else {
                result = result + ch;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String input = "education";
        String output = replaceVowels(input);
        System.out.println("Final vowels: " + output);
    }
}
