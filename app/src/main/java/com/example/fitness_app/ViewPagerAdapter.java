package com.example.fitness_app;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new PageFragment(R.layout.start_1st);
            case 1:
                return new PageFragment(R.layout.start_2nd);
            default:
                return new PageFragment(R.layout.start_3rd);
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
