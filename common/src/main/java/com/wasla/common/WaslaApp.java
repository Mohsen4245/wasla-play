package com.wasla.common;

import android.app.Activity;
import android.app.Application;
import android.app.LocaleManager;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.Locale;

/** Applies the language and light/dark choice made in Settings to every screen. */
public class WaslaApp extends Application implements Application.ActivityLifecycleCallbacks {
    private static final String PREFS = "wasla";

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, MODE_PRIVATE);
    }

    public static boolean isDark(Context c) {
        return prefs(c).getBoolean("dark", true);
    }

    public static boolean isArabic(Context c) {
        return "ar".equals(c.getResources().getConfiguration().getLocales().get(0).getLanguage());
    }

    public static void setDark(Activity a, boolean dark) {
        prefs(a).edit().putBoolean("dark", dark).apply();
        applyNight(a);
        a.recreate();
    }

    public static void setLanguage(Activity a, String tag) {
        prefs(a).edit().putString("language", tag).apply();
        if (Build.VERSION.SDK_INT >= 33) {
            a.getSystemService(LocaleManager.class).setApplicationLocales(LocaleList.forLanguageTags(tag));
        } else {
            apply(a);
            apply(a.getApplicationContext());
            a.recreate();
        }
    }

    private static void applyNight(Context c) {
        boolean dark = isDark(c);
        AppCompatDelegate.setDefaultNightMode(dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        if (Build.VERSION.SDK_INT >= 31) {
            c.getSystemService(UiModeManager.class).setApplicationNightMode(
                    dark ? UiModeManager.MODE_NIGHT_YES : UiModeManager.MODE_NIGHT_NO);
        }
    }

    /** Older Android versions have no per-app setting, so the resources are changed directly. */
    @SuppressWarnings("deprecation")
    private static void apply(Context c) {
        Resources res = c.getResources();
        Configuration config = new Configuration(res.getConfiguration());
        String tag = prefs(c).getString("language", null);
        if (Build.VERSION.SDK_INT < 33 && tag != null) {
            Locale locale = new Locale(tag);
            Locale.setDefault(locale);
            config.setLocale(locale);
            config.setLayoutDirection(locale);
        }
        if (Build.VERSION.SDK_INT < 31) {
            config.uiMode = (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK)
                    | (isDark(c) ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO);
        }
        res.updateConfiguration(config, res.getDisplayMetrics());
    }

    @Override
    public void onCreate() {
        super.onCreate();
        applyNight(this);
        apply(this);
        registerActivityLifecycleCallbacks(this);
    }

    @Override
    public void onActivityCreated(Activity a, Bundle b) {
        apply(a);
    }

    @Override public void onActivityStarted(Activity a) {}
    @Override
    public void onActivityResumed(Activity a) {
        // Some screens reset the status bar icons, which hides them on the light background
        String screen = a.getClass().getSimpleName();
        if (screen.equals("Game") || screen.equals("XboxActivity") || screen.equals("StreamActivity")) {
            return;
        }
        a.getWindow().getDecorView().post(() -> {
            WindowInsetsControllerCompat bars = WindowCompat.getInsetsController(a.getWindow(), a.getWindow().getDecorView());
            bars.setAppearanceLightStatusBars(!isDark(a));
            bars.setAppearanceLightNavigationBars(!isDark(a));
        });
    }
    @Override public void onActivityPaused(Activity a) {}
    @Override public void onActivityStopped(Activity a) {}
    @Override public void onActivitySaveInstanceState(Activity a, Bundle b) {}
    @Override public void onActivityDestroyed(Activity a) {}
}
