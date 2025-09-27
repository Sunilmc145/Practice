package Grooming;

public class StudentPercentage {
    public static void main(String[] args) {
        int[][] scores = {
            {45, 70, 85},
            {88, 67, 55},
            {76, 91, 89}
        };

        for (int i = 0; i < scores.length; i++) {
            int total = 0;

            for (int j = 0; j < scores[i].length; j++) {
                total += scores[i][j];
            }

            double percentage = (total / 300.0) * 100;

            System.out.println("Student"+(i + 1)+" : "+percentage+"%");
        }
    }
}
