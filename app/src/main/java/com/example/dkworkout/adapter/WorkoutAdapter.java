package com.example.dkworkout.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dkworkout.databinding.WorkoutRowBinding;
import com.example.dkworkout.model.WorkoutSession;

import java.util.List;
import java.util.Locale;

// RecyclerView adapter that displays saved workout sessions in a list
public class WorkoutAdapter extends RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder> {

    private final List<WorkoutSession> sessions;

    public WorkoutAdapter(List<WorkoutSession> sessions) {
        this.sessions = sessions;
    }

    @NonNull
    @Override
    public WorkoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        WorkoutRowBinding binding = WorkoutRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new WorkoutViewHolder(binding);
    }

    // Formats each session as "Running - 30.2 min - 410.5 Cal"
    @Override
    public void onBindViewHolder(@NonNull WorkoutViewHolder holder, int position) {
        WorkoutSession session = sessions.get(position);
        String display = String.format(Locale.getDefault(), "%s - %.1f min - %.1f Cal",
                session.getWorkoutType(),
                session.getDurationMinutes(),
                session.getCaloriesBurned());
        holder.binding.txtWorkout.setText(display);
    }

    @Override
    public int getItemCount() {
        return sessions.size();
    }

    // ViewHolder that holds a reference to the row binding
    static class WorkoutViewHolder extends RecyclerView.ViewHolder {
        final WorkoutRowBinding binding;

        WorkoutViewHolder(WorkoutRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
