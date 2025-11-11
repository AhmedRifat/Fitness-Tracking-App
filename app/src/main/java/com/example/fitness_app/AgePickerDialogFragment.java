package com.example.fitness_app;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.NumberPicker;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class AgePickerDialogFragment extends DialogFragment {

    private NumberPicker agePicker;

    public interface AgeListener {
        void onAgePicked(int age);
    }

    private AgeListener listener;

    public void setAgeListener(AgeListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_single_picker, null);

        agePicker = view.findViewById(R.id.singlePicker);
        agePicker.setMinValue(5);
        agePicker.setMaxValue(100);

        builder.setView(view)
                .setTitle("Select Age")
                .setPositiveButton("OK", (dialog, id) -> {
                    if (listener != null) {
                        listener.onAgePicked(agePicker.getValue());
                    }
                })
                .setNegativeButton("Cancel", (dialog, id) -> dialog.dismiss());

        return builder.create();
    }
}
