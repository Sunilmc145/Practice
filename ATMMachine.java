package Grooming;
import java.util.Scanner;

public class ATMMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount (multiple of 50): ");
        int amount = sc.nextInt();

        if (amount % 50 != 0) 
        {
            System.out.println("Amount should be in multiples of 50.");
            return;
        }

        int notes500 = amount / 500;
        amount = amount % 500;

        int notes200 = amount / 200;
        amount = amount % 200;

        int notes100 = amount / 100;
        amount = amount % 100;

        int notes50 = amount / 50;
        amount = amount % 50;

        System.out.println("Minimum number of notes:");
        if (notes500 > 0) System.out.println(notes500 + " - 500 Rs note");
        if (notes200 > 0) System.out.println(notes200 + " - 200 Rs note");
        if (notes100 > 0) System.out.println(notes100 + " - 100 Rs note");
        if (notes50 > 0) System.out.println(notes50 + " - 50 Rs note");
    }
}

