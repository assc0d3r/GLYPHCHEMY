package dev.jason.gboardpatches.extension.prefs;

import android.content.Context;
import android.content.SharedPreferences;

public final class Preferences {
    private static final String NAME = "flexboard";

    private Preferences() {}

    public static SharedPreferences of(Context context) {
        return context.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }
}