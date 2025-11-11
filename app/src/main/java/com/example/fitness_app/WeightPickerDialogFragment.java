package com.example.fitness_app;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class WeightPickerDialogFragment extends DialogFragment {

    private NumberPicker weightPicker;

    public interface WeightListener {
        void onWeightPicked(int weight);
    }

    private WeightListener listener;

    public void setWeightListener(WeightListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_single_picker, null);


//        // Set title text dynamically
//        TextView title = view.findViewById(R.id.dialogTitle);
//        title.setText("Select Weight (kg)");
        weightPicker = view.findViewById(R.id.singlePicker);
        weightPicker.setMinValue(30);
        weightPicker.setMaxValue(300); // assuming kg

        builder.setView(view)
                .setTitle("Select Weight (kg)")
                .setPositiveButton("OK", (dialog, id) -> {
                    if (listener != null) {
                        listener.onWeightPicked(weightPicker.getValue());
                    }
                })
                .setNegativeButton("Cancel", (dialog, id) -> dialog.dismiss());

        return builder.create();
    }
}
