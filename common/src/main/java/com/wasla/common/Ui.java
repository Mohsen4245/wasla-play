package com.wasla.common;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Small helpers shared by the home and settings screens. */
public final class Ui {
    public static int dp(Activity a, int v) {
        return Math.round(v * a.getResources().getDisplayMetrics().density);
    }

    /** A scrolling column, kept to a readable width on tablets and in landscape. */
    public static LinearLayout page(Activity a) {
        ScrollView scroll = new ScrollView(a);
        scroll.setBackgroundColor(a.getColor(R.color.wasla_bg));
        scroll.setFitsSystemWindows(true);
        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(a, 16);
        root.setPadding(pad, pad, pad, pad);
        int width = Math.min(a.getResources().getDisplayMetrics().widthPixels, dp(a, 600));
        ScrollView.LayoutParams p = new ScrollView.LayoutParams(width, -2);
        p.gravity = Gravity.CENTER_HORIZONTAL;
        scroll.addView(root, p);
        a.setContentView(scroll);
        return root;
    }

    public static TextView text(Activity a, CharSequence s, int size, int color) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.START);
        return t;
    }

    public static GradientDrawable round(Activity a, int color) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(a, 18));
        return bg;
    }

    public static void add(Activity a, LinearLayout root, View v) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.bottomMargin = dp(a, 14);
        root.addView(v, p);
    }
}
