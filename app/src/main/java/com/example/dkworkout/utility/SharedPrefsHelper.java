package com.example.dkworkout.utility;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.dkworkout.model.WorkoutSession;

import java.util.ArrayList;
import java.util.List;

// Handles saving and loading workout sessions using SharedPreferences
public class SharedPrefsHelper {

    private static final String PREFS_NAME = "DKWorkoutPrefs";
    private static final String KEY_WORKOUTS = "workouts";
    private static final String SESSION_DELIMITER = "\\|\\|\\|"; // regex version for splitting
    private static final String SESSION_DELIMITER_RAW = "|||"; // raw version for joining
    private static final String FIELD_DELIMITER = ";;;";

    // Serializes all sessions into a single string and saves to SharedPreferences
    public static void saveWorkouts(Context context, List<WorkoutSession> sessions) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sessions.size(); i++) {
            WorkoutSession session = sessions.get(i);
            // Each session stored as: type;;;duration;;;calories
            sb.append(session.getWorkoutType())
                    .append(FIELD_DELIMITER)
                    .append(session.getDurationMillis())
                    .append(FIELD_DELIMITER)
                    .append(session.getCaloriesBurned());
            if (i < sessions.size() - 1) {
                sb.append(SESSION_DELIMITER_RAW);
            }
        }
        prefs.edit().putString(KEY_WORKOUTS, sb.toString()).apply();
    }

    // Reads the saved string and deserializes it back into a list of sessions
    public static List<WorkoutSession> loadWorkouts(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String data = prefs.getString(KEY_WORKOUTS, "");
        List<WorkoutSession> sessions = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            return sessions;
        }
        String[] entries = data.split(SESSION_DELIMITER);
        for (String entry : entries) {
            String[] fields = entry.split(FIELD_DELIMITER);
            if (fields.length == 3) {
                try {
                    String workoutType = fields[0];
                    long durationMillis = Long.parseLong(fields[1]);
                    double caloriesBurned = Double.parseDouble(fields[2]);
                    sessions.add(new WorkoutSession(workoutType, durationMillis, caloriesBurned));
                } catch (NumberFormatException e) {
                    // Skip malformed entries
                }
            }
        }
        return sessions;
    }

    // Loads existing sessions, appends the new one, and saves everything back
    public static void addWorkout(Context context, WorkoutSession session) {
        List<WorkoutSession> sessions = loadWorkouts(context);
        sessions.add(session);
        saveWorkouts(context, sessions);
    }
}
