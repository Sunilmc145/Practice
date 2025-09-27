package Grooming;

public class StudPercentage {
    public static void main(String[] args) {
        int[][] marks = {
            {45, 70, 85},
            {88, 67, 55},
            {76, 91, 89}
        };

        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int mark : marks[i]) {
                total = total + mark;
            }
            double percentage = total / 3;  
            System.out.println("Student " + (i + 1) + ": " + percentage + "%");
        }
    }
}
