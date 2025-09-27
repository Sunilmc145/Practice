package Grooming;

import java.util.Scanner;

public class PrimeSum {
    public static void main(String[] args) {
    	System.out.println("Enter num of prime num: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0, num = 2, sum = 0;

        while (count < n) {
            if (isPrime(num)) {
                sum += num;
                count++;
            }
            num++;
        }

        System.out.println("Sum of first " + n + " prime numbers is: " + sum);
    }

    static boolean isPrime(int number) {
        if (number < 2) 
        	return false;
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0)
                return false;
        }
        return true;
    }
}
