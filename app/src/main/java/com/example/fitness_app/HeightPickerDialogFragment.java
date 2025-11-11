package com.example.fitness_app;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.NumberPicker;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class HeightPickerDialogFragment extends DialogFragment {

    private NumberPicker feetPicker, inchPicker;

    public interface HeightPickerListener {
        void onHeightPicked(int feet, int inches);
    }

    private HeightPickerListener listener;

    public void setHeightPickerListener(HeightPickerListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_height_picker, null);

        feetPicker = view.findViewById(R.id.feetPicker);
        inchPicker = view.findViewById(R.id.inchPicker);

        feetPicker.setMinValue(1);
        feetPicker.setMaxValue(8);

        inchPicker.setMinValue(0);
        inchPicker.setMaxValue(11);

        builder.setView(view)
                .setTitle("Select Height")
                .setPositiveButton("OK", (dialog, id) -> {
                    if (listener != null) {
                        listener.onHeightPicked(feetPicker.getValue(), inchPicker.getValue());
                    }
                })
                .setNegativeButton("Cancel", (dialog, id) -> dialog.dismiss());

        return builder.create();
    }
}
