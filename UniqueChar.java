package Grooming;

public class UniqueChar {

    public static boolean isUnique(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j))
                    return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str1 = "test";
        String str2 = "machine";

        System.out.println(str1 + ": " + isUnique(str1));
        System.out.println(str2 + ": " + isUnique(str2));
    }
}
