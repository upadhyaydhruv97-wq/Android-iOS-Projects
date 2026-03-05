package com.example.dkworkout.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.dkworkout.R;
import com.example.dkworkout.databinding.ActivityMainBinding;
import com.example.dkworkout.model.WorkoutSession;
import com.example.dkworkout.utility.CalorieCalculator;
import com.example.dkworkout.utility.SharedPrefsHelper;

import java.util.Locale;

// Main screen where users enter weight, pick workout type, and run a stopwatch timer
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private ActivityMainBinding binding;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable timerRunnable;
    private long startTime;
    private long elapsedMillis;
    private boolean isTimerRunning = false;

    private String[] workoutTypes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Load workout types from strings.xml and set up the dropdown
        workoutTypes = getResources().getStringArray(R.array.workout_types);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                R.layout.spinner_item, workoutTypes);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        binding.spnWorkoutType.setAdapter(adapter);

        binding.btnTimer.setOnClickListener(this);
    }

    // Toggle between starting and stopping the timer
    @Override
    public void onClick(View v) {
        if (v.getId() == binding.btnTimer.getId()) {
            if (!isTimerRunning) {
                startTimer();
            } else {
                stopTimer();
            }
        }
    }

    // Validates inputs, then starts the stopwatch with 10ms updates
    private void startTimer() {
        String weightStr = binding.edtWeight.getText().toString().trim();
        String workoutType = binding.spnWorkoutType.getSelectedItem().toString();

        // Make sure weight is entered and valid
        if (weightStr.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_weight, Toast.LENGTH_SHORT).show();
            return;
        }

        double weight;
        try {
            weight = Double.parseDouble(weightStr);
            if (weight <= 0) {
                Toast.makeText(this, R.string.error_invalid_weight, Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_weight, Toast.LENGTH_SHORT).show();
            return;
        }

        // Lock inputs and switch button to "Stop"
        isTimerRunning = true;
        binding.btnTimer.setText(R.string.stop_timer);
        binding.edtWeight.setEnabled(false);
        binding.spnWorkoutType.setEnabled(false);

        // Record start time and begin updating the display every 10ms
        startTime = SystemClock.uptimeMillis();

        timerRunnable = new Runnable() {
            @Override
            public void run() {
                elapsedMillis = SystemClock.uptimeMillis() - startTime;
                updateTimerDisplay(elapsedMillis);
                handler.postDelayed(this, 10);
            }
        };
        handler.post(timerRunnable);
    }

    // Stops timer, calculates calories, saves session, and opens the workout list
    private void stopTimer() {
        isTimerRunning = false;
        handler.removeCallbacks(timerRunnable);

        // Calculate calories using the entered weight and elapsed time
        String weightStr = binding.edtWeight.getText().toString().trim();
        String workoutType = binding.spnWorkoutType.getSelectedItem().toString();
        double weight = Double.parseDouble(weightStr);

        double durationMinutes = elapsedMillis / 60000.0;
        double calories = CalorieCalculator.calculateCalories(workoutType, durationMinutes, weight);

        // Save the completed workout session
        WorkoutSession session = new WorkoutSession(workoutType, elapsedMillis, calories);
        SharedPrefsHelper.addWorkout(this, session);

        Toast.makeText(this, R.string.workout_saved, Toast.LENGTH_SHORT).show();

        // Reset the UI back to its initial state
        binding.btnTimer.setText(R.string.start_timer);
        binding.txtTimer.setText(R.string.initial_time);
        binding.edtWeight.setEnabled(true);
        binding.spnWorkoutType.setEnabled(true);
        binding.edtWeight.setText("");
        binding.spnWorkoutType.setSelection(0);
        elapsedMillis = 0;

        // Navigate to the list of all saved workouts
        Intent intent = new Intent(this, ListWorkoutsActivity.class);
        startActivity(intent);
    }

    // Converts milliseconds into MM:SS:CS and updates the timer text
    private void updateTimerDisplay(long millis) {
        long totalCentiseconds = millis / 10;
        long centiseconds = totalCentiseconds % 100;
        long totalSeconds = millis / 1000;
        long seconds = totalSeconds % 60;
        long minutes = totalSeconds / 60;
        String time = String.format(Locale.getDefault(), "%02d:%02d:%02d", minutes, seconds, centiseconds);
        binding.txtTimer.setText(time);
    }
}
