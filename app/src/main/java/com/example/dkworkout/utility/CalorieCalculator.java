package com.example.dkworkout.utility;

// Calculates calories burned using MET (Metabolic Equivalent of Task) values
public class CalorieCalculator {

    // MET values for each supported workout type
    private static final double MET_CYCLING = 13.5;
    private static final double MET_WALKING = 19.8;
    private static final double MET_RUNNING = 20.5;

    // Formula: MET * 4.0 * weight(kg) / 200 * duration(min)
    public static double calculateCalories(String workoutType, double durationMinutes, double weightKg) {
        double met = getMET(workoutType);
        return met * 4.0 * weightKg / 200.0 * durationMinutes;
    }

    // Returns the MET value for a given workout type
    private static double getMET(String workoutType) {
        switch (workoutType.toLowerCase()) {
            case "cycling":
                return MET_CYCLING;
            case "walking":
                return MET_WALKING;
            case "running":
                return MET_RUNNING;
            default:
                return 0;
        }
    }

    // Checks if the workout type is one of the three supported types
    public static boolean isValidWorkoutType(String workoutType) {
        if (workoutType == null || workoutType.trim().isEmpty()) {
            return false;
        }
        String type = workoutType.trim().toLowerCase();
        return type.equals("cycling") || type.equals("walking") || type.equals("running");
    }
}
