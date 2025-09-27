package Grooming;


public class SumOfColumns {
	public static void main(String[] args) {
	        int[][] data = {
	            {10, 20, 30},
	            {5, 15, 25},
	            {0, 10, 20}
	        };

	        int[] columnSums = new int[data[0].length];

	        for (int i = 0; i < data.length; i++) {
	            for (int j = 0; j < data[0].length; j++) {
	                columnSums[j] += data[i][j];
	            }
	        }

	        for (int sum : columnSums) {
	            System.out.print(sum + " ");
	        }
	    }
	}	