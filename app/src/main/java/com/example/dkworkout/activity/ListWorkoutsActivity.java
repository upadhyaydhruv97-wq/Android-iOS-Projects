package com.example.dkworkout.activity;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.wear.widget.WearableLinearLayoutManager;

import com.example.dkworkout.R;
import com.example.dkworkout.adapter.WorkoutAdapter;
import com.example.dkworkout.databinding.ActivityListworkoutsBinding;
import com.example.dkworkout.model.WorkoutSession;
import com.example.dkworkout.utility.SharedPrefsHelper;

import java.util.List;

// Displays all saved workout sessions in a scrollable Wear OS list
public class ListWorkoutsActivity extends AppCompatActivity {

    private ActivityListworkoutsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListworkoutsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Center items on the round screen, null disables curving that garbles text
        binding.wrcWorkouts.setEdgeItemsCenteringEnabled(true);
        binding.wrcWorkouts.setLayoutManager(new WearableLinearLayoutManager(this, null));
    }

    // Reload workouts every time this screen becomes visible
    @Override
    protected void onResume() {
        super.onResume();
        loadWorkouts();
    }

    // Fetches saved sessions from SharedPreferences and populates the list
    private void loadWorkouts() {
        List<WorkoutSession> sessions = SharedPrefsHelper.loadWorkouts(this);
        if (sessions.isEmpty()) {
            Toast.makeText(this, R.string.no_workouts, Toast.LENGTH_SHORT).show();
        }
        WorkoutAdapter adapter = new WorkoutAdapter(sessions);
        binding.wrcWorkouts.setAdapter(adapter);
    }
}
