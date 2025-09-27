package Grooming;

import java.util.*;

public class MostConsistentRainfallZone {
    public static void main(String[] args) {
        Map<String, int[]> data = new HashMap<>();
        data.put("Zone1", new int[]{12, 13, 12, 13});
        data.put("Zone2", new int[]{20, 10, 25, 5});

        String bestZone = "";
        double minVar = Double.MAX_VALUE;

        for (String zone : data.keySet()) {
            int[] values = data.get(zone);
            double mean = 0, var = 0;

            for (int v : values) 
            	mean = mean+v;
            	mean = mean/values.length;

            for (int v : values) 
            	var = var+(v - mean) * (v - mean);
            	var = var/values.length;

            if (var < minVar) {
                minVar = var;
                bestZone = zone;
            }
        }

        System.out.println("Most consistent rainfall zone: " + bestZone);
    }
}

