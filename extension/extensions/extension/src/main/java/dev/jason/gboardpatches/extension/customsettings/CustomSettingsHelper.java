package dev.jason.gboardpatches.extension.customsettings;

import android.content.Context;
import android.content.SharedPreferences;

import dev.jason.gboardpatches.extension.flagsettings.GboardFlagRuntimeContext;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettings;

/**
 * Customization settings host for GboardTweaks patches.
 *
 * <p>Routes the three dynamic Phenotype flag overrides ({@code undo_max_chunk},
 * {@code undo_suppress_app_pattern}, {@code emoji_picker_columns}) through the existing
 * {@code GboardFlagFamilyComposer} rather than implementing a separate flag-walker. Settings are
 * exposed as standard {@code GboardSettingsFeature} cards inside {@code GboardPatchesSettingsActivity}.
 */
public final class CustomSettingsHelper {
    private static final String PREFS_NAME = "gboard_customization_prefs";

    // Flag names routed through GboardFlagFamilyComposer.
    public static final String FLAG_UNDO_MAX_CHUNK = "undo_max_chunk";
    public static final String FLAG_UNDO_SUPPRESS_APP_PATTERN = "undo_suppress_app_pattern";
    public static final String FLAG_EMOJI_PICKER_COLUMNS = "emoji_picker_columns";

    private CustomSettingsHelper() {
    }

    public static SharedPreferences preferences(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Flag-value override entry point for {@code GboardFlagFamilyComposer}. Called by the injected
     * bytecode for each of the three CustomSettings flags. Returns the stock result unless this is
     * one of our flags and the user has enabled the override.
     */
    public static Object applyOverriddenFlagValue(String flagName, Object stockResult) {
        try {
            SharedPreferences preferences = GboardFlagRuntimeContext.preferencesOrNull();
            if (preferences == null) {
                return stockResult;
            }
            return switch (flagName) {
                case FLAG_UNDO_MAX_CHUNK -> maybeOverrideInt(flagName, stockResult, preferences);
                case FLAG_UNDO_SUPPRESS_APP_PATTERN -> maybeOverrideBoolean(flagName, stockResult, preferences);
                case FLAG_EMOJI_PICKER_COLUMNS -> maybeOverrideInt(flagName, stockResult, preferences);
                default -> stockResult;
            };
        } catch (Throwable ignored) {
            return stockResult;
        }
    }

    private static Object maybeOverrideInt(String flagName, Object stockResult, SharedPreferences preferences) {
        String valueKey = flagName + "_enabled";
        if (!preferences.getBoolean(valueKey, false)) {
            return stockResult;
        }
        int fallback = 0;
        if (stockResult instanceof Integer) {
            fallback = (Integer) stockResult;
        } else if (stockResult instanceof String) {
            try {
                fallback = Integer.parseInt((String) stockResult);
            } catch (NumberFormatException ignored) {
            }
        }
        return preferences.getInt(flagName, fallback);
    }

    private static Object maybeOverrideBoolean(String flagName, Object stockResult, SharedPreferences preferences) {
        String valueKey = flagName + "_enabled";
        if (!preferences.getBoolean(valueKey, false)) {
            return stockResult;
        }
        return preferences.getBoolean(flagName, Boolean.TRUE.equals(stockResult));
    }

    /**
     * Geminin API key (if ever stored) must be excluded from GboardPatchesBackupManager backups,
     * matching the havaem backup hardening fix.
     */
    public static boolean isSensitiveKey(String key) {
        return "gemini_api_key".equals(key);
    }
}
