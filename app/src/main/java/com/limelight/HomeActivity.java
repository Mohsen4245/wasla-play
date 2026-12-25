package com.limelight;

import android.app.Activity;
import android.content.Intent;
import android.preference.PreferenceManager;
import android.widget.LinearLayout;

import com.wasla.common.HomeBase;

public class HomeActivity extends HomeBase {
    @Override
    protected Class<? extends Activity> settings() {
        return WaslaSettingsActivity.class;
    }

    @Override
    protected void addBanners(LinearLayout root) {
        banner(root, R.drawable.banner_pc, R.string.home_pc, R.string.home_pc_sub, v -> openPc());
        banner(root, R.drawable.banner_blue, R.string.home_ps, R.string.home_ps_sub,
                v -> startActivity(new Intent(this, com.metallic.chiaki.main.MainActivity.class)));
    }

    private void openPc() {
        // show the on-screen gamepad while streaming
        PreferenceManager.getDefaultSharedPreferences(this).edit()
                .putBoolean("checkbox_show_onscreen_controls", true).apply();
        startActivity(new Intent(this, PcView.class));
    }
}
