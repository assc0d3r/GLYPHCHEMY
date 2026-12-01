package dev.jason.gboardpatches.extension.swiftkey;

import android.content.Context;
import android.content.SharedPreferences;

import dev.jason.gboardpatches.extension.settings.GboardPatchesSettings;

/**
 * Settings store for SwiftKey Mode. Every switch defaults to OFF so a fresh install behaves
 * exactly like stock Gboard. Only behaviours Gboard lacks are offered here.
 *
 * <p>Port of the Rambler Bangla SwiftKey settings, trimmed to the switches this suite ships: the
 * text-expansion shortcuts already have their own store in the Rambler Enhancements module.</p>
 */
public final class GboardSwiftKeySettings {
    public static final String PREF_KEY_ENABLED = "pref_rambler_swiftkey_mode_enabled";
    public static final String PREF_KEY_SHIFT_CASE_ENABLED =
            "pref_rambler_swiftkey_strip_case_enabled";
    public static final String PREF_KEY_PUNCT_TRIM_ENABLED =
            "pref_rambler_swiftkey_punct_trim_enabled";
    public static final String PREF_KEY_TYPING_STATS_ENABLED =
            "pref_rambler_swiftkey_typing_stats_enabled";

    public static final boolean DEFAULT_ENABLED = false;
    public static final boolean DEFAULT_SHIFT_CASE_ENABLED = false;
    public static final boolean DEFAULT_PUNCT_TRIM_ENABLED = false;
    public static final boolean DEFAULT_TYPING_STATS_ENABLED = false;

    private GboardSwiftKeySettings() {}

    public static boolean readEnabled(Context c) { return readBool(c, PREF_KEY_ENABLED, DEFAULT_ENABLED); }
    public static boolean writeEnabled(Context c, boolean v) { return writeBool(c, PREF_KEY_ENABLED, v); }
    public static boolean readShiftCaseEnabled(Context c) { return readBool(c, PREF_KEY_SHIFT_CASE_ENABLED, DEFAULT_SHIFT_CASE_ENABLED); }
    public static boolean writeShiftCaseEnabled(Context c, boolean v) { return writeBool(c, PREF_KEY_SHIFT_CASE_ENABLED, v); }
    public static boolean readPunctTrimEnabled(Context c) { return readBool(c, PREF_KEY_PUNCT_TRIM_ENABLED, DEFAULT_PUNCT_TRIM_ENABLED); }
    public static boolean writePunctTrimEnabled(Context c, boolean v) { return writeBool(c, PREF_KEY_PUNCT_TRIM_ENABLED, v); }
    public static boolean readTypingStatsEnabled(Context c) { return readBool(c, PREF_KEY_TYPING_STATS_ENABLED, DEFAULT_TYPING_STATS_ENABLED); }
    public static boolean writeTypingStatsEnabled(Context c, boolean v) { return writeBool(c, PREF_KEY_TYPING_STATS_ENABLED, v); }

    private static boolean readBool(Context c, String key, boolean fallback) {
        SharedPreferences p = GboardPatchesSettings.preferencesOrNull(c);
        if (p == null) return fallback;
        try { return p.getBoolean(key, fallback); } catch (Throwable t) { return fallback; }
    }

    private static boolean writeBool(Context c, String key, boolean value) {
        SharedPreferences p = GboardPatchesSettings.preferencesOrNull(c);
        if (p == null) return false;
        try {
            boolean ok = p.edit().putBoolean(key, value).commit();
            GboardSwiftKeyRuntime.invalidateCache();
            return ok;
        } catch (Throwable t) { return false; }
    }
}
