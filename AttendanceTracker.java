package Grooming;

public class AttendanceTracker {
    public static void main(String[] args) {
        String[] learnerIds = {"Lnr1", "Lnr2", "Lnr3", "Lnr4"};
        int[] inHours = {9, 8, 9, 9};
        int[] inMinutes = {0, 45, 0, 15};
        int[] outHours = {17, 17, 17, 17};
        int[] outMinutes = {0, 30, 35, 30};

        int maxMinutes = 0;
        String topLearner = "";

        for (int i = 0; i < learnerIds.length; i++) {
            int inTime = inHours[i] * 60 + inMinutes[i];
            int outTime = outHours[i] * 60 + outMinutes[i];
            int totalMinutes = outTime - inTime;

            if (totalMinutes > maxMinutes) {
                maxMinutes = totalMinutes;
                topLearner = learnerIds[i];
            }
        }

        int hrs = maxMinutes / 60;
        int min = maxMinutes % 60;
        System.out.println("Top Learner: " + topLearner);
        System.out.println("Time Spent: " + hrs + " Hrs " + min + " Min");
    }
}
