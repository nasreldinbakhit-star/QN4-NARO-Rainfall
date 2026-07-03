package vu.narosensormanager;

import java.util.Random;

public class NaroSensorManager {
    public static void main(String[] args) {
        // Array declaration to hold 30 daily readings
        double[] rainfallReadings = new double[30];
        Random random = new Random();
        
        double totalRainfall = 0;
        int wetDaysCount = 0;
        
        System.out.println("--- Daily Rainfall Readings (mm) ---");
        for (int i = 0; i < rainfallReadings.length; i++) {
            rainfallReadings[i] = random.nextDouble() * 60;
            
            // Print formatted individual readings for transparency
            System.out.printf("Day %2d: %.2f mm\n", (i + 1), rainfallReadings[i]);
            totalRainfall += rainfallReadings[i];
            
            // Count "wet days" (rainfall greater than 30 mm)
            if (rainfallReadings[i] > 30.0) {
                wetDaysCount++;
            }
        }
        
        double averageRainfall = totalRainfall / rainfallReadings.length;
        
        System.out.println("\n--- Summary Metrics ---");
        System.out.printf("Total Monthly Rainfall: %.2f mm\n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm\n", averageRainfall);
        
        // Display wet days result
        System.out.println("Number of 'Wet Days': " + wetDaysCount);
        
        System.out.print("Seasonal Classification: ");
        if (totalRainfall <= 300.0) {
            System.out.println("Dry");
        } else if (totalRainfall < 600.0) {
            System.out.println("Normal");
        } else {
            System.out.println("Flood-risk");
        }
    }
}