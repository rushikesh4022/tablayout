package com.example.tablayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class viewpageAdaptor extends FragmentPagerAdapter {

    public viewpageAdaptor(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new chatfragment();
            case 1:
                return new statusfragment();
            case 2:
                return new callsfragment();
            default:
                return new chatfragment();
        }
    }

    @Override
    public int getCount() {
        return 3;
    }

    // 🔥 THIS IS IMPORTANT
    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        switch (position) {
            case 0:
                return "Chats";
            case 1:
                return "Status";
            case 2:
                return "Calls";
            default:
                return "";
        }
    }
}
