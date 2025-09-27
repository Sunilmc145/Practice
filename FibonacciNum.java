package Grooming;

public class FibonacciNum {
	public static void main(String[] args) {
		int[] input = { 10, 20, 30, 40, 50, 60, 70, 80 };

		int a = 0, b = 1;

		while (a < input.length) {
			System.out.println(input[a]);

			int temp = a + b;
			a = b;
			b = temp;
		}
	}
}
