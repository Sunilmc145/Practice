package Grooming;

public class PatientMonitoringAlertSystem
{
    public static void main(String[] args) 
    {
        int[] pulse = {72, 75, 120, 125, 80};
        
        double sum = 0;
        
        for (int p : pulse)  
            sum += p;
        
        double avg = sum / pulse.length;

        for (int i = 3; i < pulse.length; i++) 
        {
            double a = (pulse[i - 1] - avg) / avg;
            double b = (pulse[i] - avg) / avg;
            if (a > 0.2 && b > 0.2)
                System.out.println("Alert Raised at Hour " + i + " and " + (i + 1));
                return;
        }
        System.out.println("No Alert Raised");
    }
}
