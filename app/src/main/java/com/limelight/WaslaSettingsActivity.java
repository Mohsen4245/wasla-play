package com.limelight;

import android.content.Intent;

import com.limelight.binding.input.virtual_controller.Skin;
import com.limelight.preferences.StreamSettings;
import com.wasla.common.SettingsBase;

public class WaslaSettingsActivity extends SettingsBase {
    @Override
    protected void addOwn() {
        choice(R.string.settings_pad, getString(R.string.home_ps), getString(R.string.home_xbox), Skin.isPlayStation(this),
                () -> { Skin.setPlayStation(this, true); onResume(); },
                () -> { Skin.setPlayStation(this, false); onResume(); });
        row(R.string.settings_pc_stream, v -> startActivity(new Intent(this, StreamSettings.class)));
        row(R.string.settings_ps_stream, v -> startActivity(new Intent(this, com.metallic.chiaki.settings.SettingsActivity.class)));
    }

    @Override
    protected int licences() {
        return R.string.licenses_text;
    }
}
