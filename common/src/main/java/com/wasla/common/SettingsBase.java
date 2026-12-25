package com.wasla.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Language, appearance and legal texts; each app adds its own entries in between. */
public abstract class SettingsBase extends Activity {
    protected LinearLayout root;

    protected void addOwn() {}

    /** The licences text, or 0 when the app has none to show. */
    protected int licences() {
        return 0;
    }

    @Override
    protected void onResume() {
        super.onResume();
        root = Ui.page(this);
        TextView title = Ui.text(this, getString(R.string.settings_title), 28, getColor(R.color.wasla_text));
        title.setTypeface(Typeface.DEFAULT_BOLD);
        Ui.add(this, root, title);

        choice(R.string.settings_language, "العربية", "English", WaslaApp.isArabic(this),
                () -> WaslaApp.setLanguage(this, "ar"), () -> WaslaApp.setLanguage(this, "en"));
        boolean dark = WaslaApp.isDark(this);
        choice(R.string.settings_theme, getString(R.string.theme_light), getString(R.string.theme_dark), !dark,
                () -> WaslaApp.setDark(this, false), () -> WaslaApp.setDark(this, true));
        addOwn();
        row(R.string.settings_privacy, v -> dialog(R.string.settings_privacy, R.string.privacy_text));
        int licences = licences();
        if (licences != 0) {
            row(R.string.settings_licenses, v -> dialog(R.string.settings_licenses, licences));
        }
    }

    protected void choice(int label, String first, String second, boolean firstOn, Runnable a, Runnable b) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.round(this, getColor(R.color.wasla_card)));
        int pad = Ui.dp(this, 14);
        card.setPadding(pad, pad, pad, pad);
        card.addView(Ui.text(this, getString(label), 16, getColor(R.color.wasla_text)));
        LinearLayout options = new LinearLayout(this);
        options.setPadding(0, Ui.dp(this, 10), 0, 0);
        options.addView(option(first, firstOn, a), new LinearLayout.LayoutParams(0, -2, 1));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1);
        p.setMarginStart(Ui.dp(this, 10));
        options.addView(option(second, !firstOn, b), p);
        card.addView(options);
        Ui.add(this, root, card);
    }

    protected TextView option(String s, boolean on, Runnable action) {
        TextView t = Ui.text(this, s, 15, on ? Color.WHITE : getColor(R.color.wasla_sub));
        t.setGravity(Gravity.CENTER);
        t.setBackground(Ui.round(this, on ? Color.rgb(37, 99, 235) : getColor(R.color.wasla_bg)));
        t.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 12));
        t.setFocusable(true);
        t.setSelected(on);
        t.setOnClickListener(v -> { if (!on) action.run(); });
        return t;
    }

    protected void row(int label, View.OnClickListener click) {
        TextView t = Ui.text(this, getString(label), 16, getColor(R.color.wasla_text));
        t.setBackground(Ui.round(this, getColor(R.color.wasla_card)));
        int pad = Ui.dp(this, 16);
        t.setPadding(pad, pad, pad, pad);
        t.setFocusable(true);
        t.setOnClickListener(click);
        Ui.add(this, root, t);
    }

    protected void dialog(int title, int body) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(body)
                .setPositiveButton(android.R.string.ok, null).show();
    }
}
