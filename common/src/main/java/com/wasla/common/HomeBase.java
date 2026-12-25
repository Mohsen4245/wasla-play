package com.wasla.common;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** The first screen of each app: its name, a settings button and its picture card. */
public abstract class HomeBase extends Activity {
    protected abstract Class<? extends Activity> settings();
    protected abstract void addBanners(LinearLayout root);

    @Override
    protected void onResume() {
        super.onResume();
        LinearLayout root = Ui.page(this);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout names = new LinearLayout(this);
        names.setOrientation(LinearLayout.VERTICAL);
        TextView title = Ui.text(this, getString(R.string.app_title), 30, getColor(R.color.wasla_text));
        title.setTypeface(Typeface.DEFAULT_BOLD);
        names.addView(title);
        names.addView(Ui.text(this, getString(R.string.home_subtitle), 14, getColor(R.color.wasla_sub)));
        header.addView(names, new LinearLayout.LayoutParams(0, -2, 1));
        ImageView gear = new ImageView(this);
        gear.setImageResource(R.drawable.wasla_gear);
        gear.setColorFilter(getColor(R.color.wasla_text));
        gear.setContentDescription(getString(R.string.settings_title));
        gear.setFocusable(true);
        gear.setOnClickListener(v -> startActivity(new Intent(this, settings())));
        header.addView(gear, new LinearLayout.LayoutParams(Ui.dp(this, 48), Ui.dp(this, 48)));
        Ui.add(this, root, header);

        addBanners(root);
    }

    /** The artwork has its controller on the left and room for the words on the right. */
    protected void banner(LinearLayout root, int art, int title, int sub, View.OnClickListener click) {
        int width = Math.min(getResources().getDisplayMetrics().widthPixels, Ui.dp(this, 600)) - Ui.dp(this, 32);
        int height = width * 9 / 16;

        FrameLayout card = new FrameLayout(this);
        card.setBackground(Ui.round(this, Color.rgb(11, 16, 32)));
        card.setClipToOutline(true);
        ImageView image = new ImageView(this);
        image.setImageResource(art);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        card.addView(image, new FrameLayout.LayoutParams(-1, height));

        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        words.setGravity(Gravity.CENTER_VERTICAL);
        TextView t = Ui.text(this, getString(title), 19, Color.WHITE);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        words.addView(t);
        words.addView(Ui.text(this, getString(sub), 12, Color.argb(215, 255, 255, 255)));
        FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(width * 45 / 100, height, Gravity.RIGHT);
        p.rightMargin = Ui.dp(this, 10);
        card.addView(words, p);

        card.setFocusable(true);
        card.setOnClickListener(click);
        Ui.add(this, root, card);
    }
}
