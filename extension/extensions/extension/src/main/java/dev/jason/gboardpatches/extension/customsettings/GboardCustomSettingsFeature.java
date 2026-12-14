package dev.jason.gboardpatches.extension.customsettings;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import dev.jason.gboardpatches.extension.R;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract;
import dev.jason.gboardpatches.extension.settings.GboardSettingsText;

import java.util.Collections;
import java.util.List;

/**
 * Settings feature for Gboard customization tweaks (swipe selection, favemoji, digit snippets,
 * flag overrides). Backed by {@link CustomSettingsHelper}.
 */
public final class GboardCustomSettingsFeature implements GboardPatchesSettingsContract.Feature {
    private GboardCustomSettingsFeature() {
    }

    public static GboardPatchesSettingsContract.Feature create(Context context) {
        return new GboardCustomSettingsFeature();
    }

    @Override
    public String getEntryTitle() {
        return "Custom Tweaks";
    }

    @Override
    public String getEntrySummary() {
        return "Swipe selection, favemoji, digit snippets, and flag overrides";
    }

    @Override
    public int getEntryIcon() {
        return R.drawable.ic_gboard_patches_custom;
    }

    @Override
    public String getEntryTone() {
        return "slate";
    }

    @Override
    public boolean isAvailable(@NonNull Context context) {
        return true;
    }

    @Override
    public @NonNull List<GboardPatchesSettingsContract.Feature> getNavigationChildren() {
        return Collections.emptyList();
    }

    @Override
    public GboardPatchesSettingsContract.Screen buildScreen(
            @NonNull GboardPatchesSettingsContract.FeatureHost host) {
        // The actual settings UI is handled by the main GboardPatchesSettings activity
        // This feature just provides an entry point
        return host.screenBuilder()
                .setTitle(getEntryTitle())
                .setSummary(getEntrySummary())
                .addPreference(GboardPatchesSettingsContract.Preference
                        .navigate(R.string.gboard_patches_custom_swipe_selection_title)
                        .setSummary(R.string.gboard_patches_custom_swipe_selection_summary)
                        .setOnClick(() -> host.navigateTo(GboardSwipeSelectionSettingsFeature.create(host.getContext()))))
                .addPreference(GboardPatchesSettingsContract.Preference
                        .navigate(R.string.gboard_patches_custom_favemoji_title)
                        .setSummary(R.string.gboard_patches_custom_favemoji_summary)
                        .setOnClick(() -> host.navigateTo(GboardFavemojiSettingsFeature.create(host.getContext()))))
                .addPreference(GboardPatchesSettingsContract.Preference
                        .navigate(R.string.gboard_patches_custom_snippets_title)
                        .setSummary(R.string.gboard_patches_custom_snippets_summary)
                        .setOnClick(() -> host.navigateTo(GboardSnippetsSettingsFeature.create(host.getContext()))))
                .addPreference(GboardPatchesSettingsContract.Preference
                        .navigate(R.string.gboard_patches_custom_flag_overrides_title)
                        .setSummary(R.string.gboard_patches_custom_flag_overrides_summary)
                        .setOnClick(() -> host.navigateTo(GboardFlagOverridesSettingsFeature.create(host.getContext()))))
                .build();
    }

    // Sub-feature classes for each custom setting category
    public static final class GboardSwipeSelectionSettingsFeature implements GboardPatchesSettingsContract.Feature {
        private final Context context;

        private GboardSwipeSelectionSettingsFeature(Context context) {
            this.context = context;
        }

        public static GboardPatchesSettingsContract.Feature create(Context context) {
            return new GboardSwipeSelectionSettingsFeature(context);
        }

        @Override public String getEntryTitle() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_swipe_selection_title);
        }
        @Override public String getEntrySummary() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_swipe_selection_summary);
        }
        @Override public int getEntryIcon() { return R.drawable.ic_gboard_patches_swipe_selection; }
        @Override public String getEntryTone() { return "slate"; }
        @Override public boolean isAvailable(@NonNull Context context) { return true; }
        @Override public @NonNull List<GboardPatchesSettingsContract.Feature> getNavigationChildren() { return Collections.emptyList(); }
        @Override public GboardPatchesSettingsContract.Screen buildScreen(@NonNull GboardPatchesSettingsContract.FeatureHost host) {
            return host.screenBuilder()
                    .setTitle(getEntryTitle())
                    .setSummary(getEntrySummary())
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .toggle(R.string.gboard_patches_custom_swipe_selection_enabled_title)
                            .setSummary(R.string.gboard_patches_custom_swipe_selection_enabled_summary)
                            .setKey(CustomSettingsHelper.KEY_SWIPE_SELECTION_ENABLED)
                            .setDefaultValue(true)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setSwipeSelectionEnabled(value)))
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .number(R.string.gboard_patches_custom_swipe_horizontal_sensitivity_title)
                            .setSummary(R.string.gboard_patches_custom_swipe_horizontal_sensitivity_summary)
                            .setKey(CustomSettingsHelper.KEY_SWIPE_HORIZONTAL_SENSITIVITY)
                            .setDefaultValue(1.0f)
                            .setMin(0.5f)
                            .setMax(2.0f)
                            .setStep(0.1f)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setSwipeSensitivity(value, CustomSettingsHelper.getVerticalSensitivity())))
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .number(R.string.gboard_patches_custom_swipe_vertical_sensitivity_title)
                            .setSummary(R.string.gboard_patches_custom_swipe_vertical_sensitivity_summary)
                            .setKey(CustomSettingsHelper.KEY_SWIPE_VERTICAL_SENSITIVITY)
                            .setDefaultValue(1.0f)
                            .setMin(0.5f)
                            .setMax(2.0f)
                            .setStep(0.1f)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setSwipeSensitivity(CustomSettingsHelper.getHorizontalSensitivity(), value)))
                    .build();
        }
    }

    public static final class GboardFavemojiSettingsFeature implements GboardPatchesSettingsContract.Feature {
        private final Context context;

        private GboardFavemojiSettingsFeature(Context context) {
            this.context = context;
        }

        public static GboardPatchesSettingsContract.Feature create(Context context) {
            return new GboardFavemojiSettingsFeature(context);
        }

        @Override public String getEntryTitle() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_favemoji_title);
        }
        @Override public String getEntrySummary() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_favemoji_summary);
        }
        @Override public int getEntryIcon() { return R.drawable.ic_gboard_patches_favemoji; }
        @Override public String getEntryTone() { return "slate"; }
        @Override public boolean isAvailable(@NonNull Context context) { return true; }
        @Override public @NonNull List<GboardPatchesSettingsContract.Feature> getNavigationChildren() { return Collections.emptyList(); }
        @Override public GboardPatchesSettingsContract.Screen buildScreen(@NonNull GboardPatchesSettingsContract.FeatureHost host) {
            return host.screenBuilder()
                    .setTitle(getEntryTitle())
                    .setSummary(getEntrySummary())
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .toggle(R.string.gboard_patches_custom_favemoji_enabled_title)
                            .setSummary(R.string.gboard_patches_custom_favemoji_enabled_summary)
                            .setKey(CustomSettingsHelper.KEY_FAVEMOJI_ENABLED)
                            .setDefaultValue(false)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setFavemojiEnabled(value)))
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .text(R.string.gboard_patches_custom_favemoji_list_title)
                            .setSummary(R.string.gboard_patches_custom_favemoji_list_summary)
                            .setKey(CustomSettingsHelper.KEY_FAVEMOJI_LIST)
                            .setDefaultValue("")
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setFavemojiList(value)))
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .toggle(R.string.gboard_patches_custom_collapse_emoji_kitchen_title)
                            .setSummary(R.string.gboard_patches_custom_collapse_emoji_kitchen_summary)
                            .setKey(CustomSettingsHelper.KEY_COLLAPSE_EMOJI_KITCHEN)
                            .setDefaultValue(false)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setCollapseEmojiKitchenEnabled(value)))
                    .build();
        }
    }

    public static final class GboardSnippetsSettingsFeature implements GboardPatchesSettingsContract.Feature {
        private final Context context;

        private GboardSnippetsSettingsFeature(Context context) {
            this.context = context;
        }

        public static GboardPatchesSettingsContract.Feature create(Context context) {
            return new GboardSnippetsSettingsFeature(context);
        }

        @Override public String getEntryTitle() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_snippets_title);
        }
        @Override public String getEntrySummary() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_snippets_summary);
        }
        @Override public int getEntryIcon() { return R.drawable.ic_gboard_patches_snippets; }
        @Override public String getEntryTone() { return "slate"; }
        @Override public boolean isAvailable(@NonNull Context context) { return true; }
        @Override public @NonNull List<GboardPatchesSettingsContract.Feature> getNavigationChildren() { return Collections.emptyList(); }
        @Override public GboardPatchesSettingsContract.Screen buildScreen(@NonNull GboardPatchesSettingsContract.FeatureHost host) {
            GboardPatchesSettingsContract.ScreenBuilder builder = host.screenBuilder()
                    .setTitle(getEntryTitle())
                    .setSummary(getEntrySummary());
            for (int i = 0; i < 10; i++) {
                final int digit = i;
                builder.addPreference(GboardPatchesSettingsContract.Preference
                        .text(R.string.gboard_patches_custom_snippet_title, String.valueOf(digit))
                        .setSummary(R.string.gboard_patches_custom_snippet_summary)
                        .setKey(CustomSettingsHelper.KEY_SNIPPET_PREFIX + digit)
                        .setDefaultValue("")
                        .setOnChange((prefs, value) -> CustomSettingsHelper.setSnippet(digit, value)));
            }
            return builder.build();
        }
    }

    public static final class GboardFlagOverridesSettingsFeature implements GboardPatchesSettingsContract.Feature {
        private final Context context;

        private GboardFlagOverridesSettingsFeature(Context context) {
            this.context = context;
        }

        public static GboardPatchesSettingsContract.Feature create(Context context) {
            return new GboardFlagOverridesSettingsFeature(context);
        }

        @Override public String getEntryTitle() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_flag_overrides_title);
        }
        @Override public String getEntrySummary() {
            return GboardSettingsText.get(context, R.string.gboard_patches_custom_flag_overrides_summary);
        }
        @Override public int getEntryIcon() { return R.drawable.ic_gboard_patches_flag_override; }
        @Override public String getEntryTone() { return "slate"; }
        @Override public boolean isAvailable(@NonNull Context context) { return true; }
        @Override public @NonNull List<GboardPatchesSettingsContract.Feature> getNavigationChildren() { return Collections.emptyList(); }
        @Override public GboardPatchesSettingsContract.Screen buildScreen(@NonNull GboardPatchesSettingsContract.FeatureHost host) {
            return host.screenBuilder()
                    .setTitle(getEntryTitle())
                    .setSummary(getEntrySummary())
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .toggle(R.string.gboard_patches_custom_hide_undo_suggestions_title)
                            .setSummary(R.string.gboard_patches_custom_hide_undo_suggestions_summary)
                            .setKey(CustomSettingsHelper.KEY_HIDE_UNDO_SUGGESTIONS)
                            .setDefaultValue(false)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setHideUndoSuggestionsEnabled(value)))
                    .addPreference(GboardPatchesSettingsContract.Preference
                            .number(R.string.gboard_patches_custom_emoji_picker_columns_title)
                            .setSummary(R.string.gboard_patches_custom_emoji_picker_columns_summary)
                            .setKey(CustomSettingsHelper.KEY_EMOJI_PICKER_COLUMNS)
                            .setDefaultValue(0)
                            .setMin(0)
                            .setMax(10)
                            .setStep(1)
                            .setOnChange((prefs, value) -> CustomSettingsHelper.setEmojiPickerColumns(value)))
                    .build();
        }
    }
}