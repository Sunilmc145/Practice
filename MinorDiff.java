package Grooming;

public class MinorDiff {
    public static void main(String[] args) { 
        int[] arr = {10, 20, 30, 40};
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) 
        {
            int mirrorIndex = arr.length - 1 - i;
            result[i] = Math.abs(arr[i] - arr[mirrorIndex]);
        }

        for (int value : result) 
        {
            System.out.print(value + ",");
        }
    }
}
