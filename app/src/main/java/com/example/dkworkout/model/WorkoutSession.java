package com.example.dkworkout.model;

import java.util.Locale;

// Represents a single workout session with type, duration, and calories
public class WorkoutSession {

    private String workoutType;
    private long durationMillis;
    private double caloriesBurned;

    public WorkoutSession(String workoutType, long durationMillis, double caloriesBurned) {
        this.workoutType = workoutType;
        this.durationMillis = durationMillis;
        this.caloriesBurned = caloriesBurned;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(String workoutType) {
        this.workoutType = workoutType;
    }

    public long getDurationMillis() {
        return durationMillis;
    }

    public void setDurationMillis(long durationMillis) {
        this.durationMillis = durationMillis;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    // Returns duration formatted as MM:SS:CS (minutes, seconds, centiseconds)
    public String getFormattedDuration() {
        long totalCentiseconds = durationMillis / 10;
        long centiseconds = totalCentiseconds % 100;
        long totalSeconds = durationMillis / 1000;
        long seconds = totalSeconds % 60;
        long minutes = totalSeconds / 60;
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", minutes, seconds, centiseconds);
    }

    // Converts milliseconds to fractional minutes for display in the list
    public double getDurationMinutes() {
        return durationMillis / 60000.0;
    }
}
