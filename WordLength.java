package Grooming;

public class WordLength {
	public static void main(String[] args) {
		String sentence = "The quick brown fox jumps over the lazy dog";
		String[] words = sentence.split(" ");
		int maxLength = 0;

		for (String word : words) 
		{
			maxLength = Math.max(maxLength, word.length());
		}
		System.out.println("Length: " + maxLength);
	}
}
