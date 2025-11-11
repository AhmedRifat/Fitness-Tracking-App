package com.example.fitness_app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PageFragment extends Fragment {

    private int layoutId;
    private Button btnTry;

    public PageFragment(int layoutId) {
        this.layoutId = layoutId;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(layoutId, container, false);

        if(layoutId == R.layout.start_3rd){
            btnTry = view.findViewById(R.id.btnTry);
            btnTry.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SharedPreferences sp = requireActivity().getSharedPreferences("FirstTime", getActivity().MODE_PRIVATE);
                    SharedPreferences.Editor e = sp.edit();

                    e.putBoolean("isFirstTime", true);
                    e.apply();

                    Intent i = new Intent(getActivity(), GoogleAuthenticationActivity.class);
                    startActivity(i);
                    requireActivity().finishAffinity();
                }
            });
        }

        return view;
    }
}
