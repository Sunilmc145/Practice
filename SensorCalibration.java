package Grooming;

import java.util.Arrays;

public class SensorCalibration {
    public static int[] calibrateReadings(int[] rs) {
        int n = rs.length;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            int sum = rs[i];

            if (i > 0) {
                sum += rs[i - 1]; 
            }
            if (i < n - 1) {
                sum += rs[i + 1];
            }

            result[i] = sum;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] input = {2, 4, 6, 8, 10};
        int[] output = calibrateReadings(input);

        System.out.println("Modified Array: " + Arrays.toString(output));
    }
}

