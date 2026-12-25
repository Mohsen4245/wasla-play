package com.limelight.binding.input.virtual_controller;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/** On-screen gamepad look: PlayStation layout or Xbox layout. Original artwork, no logos. */
public final class Skin {
    private static final String PREF = "wasla";
    private static final String KEY = "pad_style";

    public static boolean isPlayStation(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "xbox").equals("ps");
    }

    public static void setPlayStation(Context c, boolean ps) {
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY, ps ? "ps" : "xbox").apply();
    }

    /** A raised round cap with a top-left highlight. Keeps the paint's alpha-free state clean. */
    static void cap(Canvas canvas, Paint p, float cx, float cy, float r, boolean pressed, boolean light) {
        int top = light ? Color.rgb(250, 251, 255) : Color.rgb(78, 82, 96);
        int bottom = light ? Color.rgb(170, 176, 192) : Color.rgb(14, 15, 20);
        if (pressed) {
            top = Color.rgb(126, 240, 200);
            bottom = Color.rgb(30, 120, 96);
        }
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(110, 0, 0, 0));
        canvas.drawCircle(cx, cy + r * 0.07f, r, p);
        p.setColor(Color.WHITE);
        p.setShader(new RadialGradient(cx - r * 0.35f, cy - r * 0.45f, r * 1.7f, top, bottom, Shader.TileMode.CLAMP));
        canvas.drawCircle(cx, cy, r * 0.95f, p);
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(Math.max(2f, r * 0.04f));
        p.setColor(Color.argb(140, 255, 255, 255));
        canvas.drawCircle(cx, cy, r * 0.93f, p);
    }

    /** Draws the face of a button: coloured letter (Xbox) or coloured shape (PlayStation). */
    static void label(Canvas canvas, Paint p, boolean ps, String text, float cx, float cy, float r) {
        p.setShader(null);
        p.setTextAlign(Paint.Align.CENTER);
        boolean face = text.equals("A") || text.equals("B") || text.equals("X") || text.equals("Y");
        if (ps && face) {
            float s = r * 0.42f;
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(r * 0.13f);
            if (text.equals("A")) {
                p.setColor(Color.rgb(124, 170, 255));
                canvas.drawLine(cx - s, cy - s, cx + s, cy + s, p);
                canvas.drawLine(cx + s, cy - s, cx - s, cy + s, p);
            } else if (text.equals("B")) {
                p.setColor(Color.rgb(255, 112, 120));
                canvas.drawCircle(cx, cy, s * 1.1f, p);
            } else if (text.equals("X")) {
                p.setColor(Color.rgb(240, 140, 230));
                canvas.drawRect(cx - s, cy - s, cx + s, cy + s, p);
            } else {
                p.setColor(Color.rgb(80, 225, 170));
                Path t = new Path();
                t.moveTo(cx, cy - s * 1.25f);
                t.lineTo(cx + s * 1.2f, cy + s * 0.85f);
                t.lineTo(cx - s * 1.2f, cy + s * 0.85f);
                t.close();
                canvas.drawPath(t, p);
            }
            return;
        }
        int color = Color.WHITE;
        if (face) {
            if (text.equals("A")) color = Color.rgb(96, 210, 90);
            else if (text.equals("B")) color = Color.rgb(240, 80, 80);
            else if (text.equals("X")) color = Color.rgb(80, 160, 255);
            else color = Color.rgb(245, 200, 60);
        }
        if (ps) {
            if (text.equals("LB")) text = "L1";
            else if (text.equals("RB")) text = "R1";
            else if (text.equals("LT")) text = "L2";
            else if (text.equals("RT")) text = "R2";
            else if (text.equals("BACK")) text = "CREATE";
            else if (text.equals("START")) text = "OPTIONS";
            else if (text.equals("GUIDE")) text = "HOME";
        }
        p.setStyle(Paint.Style.FILL);
        p.setFakeBoldText(true);
        p.setColor(color);
        float size = text.length() <= 2 ? r * 0.85f : r * 0.42f;
        p.setTextSize(size);
        canvas.drawText(text, cx, cy + size * 0.35f, p);
        p.setFakeBoldText(false);
    }
}
