package dev.jason.gboardpatches.extension.customsettings;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import dev.jason.gboardpatches.extension.favemoji.FavemojiHelper;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.Feature;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.FeatureHost;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.Row;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.Screen;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.Section;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.SelectorRow;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.SliderRow;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract.SwitchRow;

/**
 * GboardTweaks settings embedded in the Gboard Patches settings hub.
 *
 * <p>This replaces the upstream standalone settings activity, root settings.xml entry and SAF
 * backup codes. Swipe Selection, Favemoji, digit snippets, flag overrides and the Gemini text
 * actions are all sections of this single screen.
 */
public final class GboardCustomSettingsFeature implements Feature {
    private static final String TAG = "GboardPatches";
    private static final String TITLE = "Custom Settings";
    private static final String SUMMARY = "Swipe Selection, Favemoji, digit snippets, flag overrides "
            + "and Gemini text actions.";

    public GboardCustomSettingsFeature() {
    }

    @Override
    public String getEntryTitle() {
        return TITLE;
    }

    @Override
    public String getEntrySummary() {
        return SUMMARY;
    }

    @Override
    public boolean isAvailable(@NonNull Context context) {
        return true;
    }

    @Override
    public Screen buildScreen(@NonNull FeatureHost host) {
        Context context = host == null ? null : host.getContext();
        if (context == null) {
            return new Screen(TITLE, TITLE, TITLE, SUMMARY, new ArrayList<Row>());
        }
        try {
            CustomSettingsHelper.ensureInitialized(context);
        } catch (Throwable failure) {
            Log.w(TAG, "Failed to load the Custom Settings cache", failure);
        }
        List<Section> sections = new ArrayList<Section>();
        sections.add(swipeSelectionSection(context));
        sections.add(favemojiSection(host, context));
        sections.add(flagSection(host, context));
        sections.add(snippetSection(host));
        sections.add(geminiSection(host, context));
        return new Screen(TITLE, "Tweaks", TITLE, SUMMARY,
                Collections.<GboardPatchesSettingsContract.StatusBlock>emptyList(),
                sections,
                GboardPatchesSettingsContract.RefreshPolicy.none(),
                GboardPatchesSettingsContract.PanelStyle.FLAT);
    }

    private static Section swipeSelectionSection(Context context) {
        boolean enabled = CustomSettingsHelper.isSwipeSelectionEnabled(context);
        List<Row> rows = new ArrayList<Row>();
        rows.add(new SwitchRow(
                "Swipe Selection",
                "Swipe across the keyboard to move the cursor. Swipe from Shift or Delete to select.",
                true,
                enabled,
                value -> {
                    CustomSettingsHelper.setSwipeSelectionEnabled(value);
                }));
        int horizontal = Math.round(CustomSettingsHelper.getHorizontalSensitivity() * 100f);
        int vertical = Math.round(CustomSettingsHelper.getVerticalSensitivity() * 100f);
        rows.add(new SliderRow(
                "Horizontal sensitivity",
                "Higher values move the cursor further for the same swipe.",
                50, 200, 10, horizontal, enabled,
                value -> String.format(Locale.US, "%.1fx", value / 100f),
                value -> CustomSettingsHelper.setSwipeSensitivity(
                        value / 100f, CustomSettingsHelper.getVerticalSensitivity())));
        rows.add(new SliderRow(
                "Vertical sensitivity",
                "Higher values move the cursor further for the same vertical swipe.",
                50, 200, 10, vertical, enabled,
                value -> String.format(Locale.US, "%.1fx", value / 100f),
                value -> CustomSettingsHelper.setSwipeSensitivity(
                        CustomSettingsHelper.getHorizontalSensitivity(), value / 100f)));
        return new Section("Swipe Selection", rows);
    }

    private static Section favemojiSection(FeatureHost host, Context context) {
        boolean enabled = CustomSettingsHelper.isFavemojiEnabled();
        String list = CustomSettingsHelper.getFavemojiList();
        boolean collapse = CustomSettingsHelper.isCollapseEmojiKitchenEnabled();
        List<Row> rows = new ArrayList<Row>();
        rows.add(new SwitchRow(
                "Favemoji",
                "Pin favorite emojis in the Recent Emojis tab in your own order.",
                true,
                enabled,
                value -> {
                    CustomSettingsHelper.setFavemojiEnabled(value);
                    syncFavemoji(context, value, CustomSettingsHelper.getFavemojiList());
                    GboardPatchesSettingsContract.refresh(host);
                }));
        rows.add(new SelectorRow(
                "Favorite emojis",
                "Paste or type emojis separated by spaces or commas.",
                list.trim().isEmpty() ? "Not set" : "Edit",
                true,
                () -> GboardPatchesSettingsContract.showTextInputDialog(
                        host,
                        "Favorite emojis",
                        "Paste emojis here",
                        CustomSettingsHelper.getFavemojiList(),
                        value -> {
                            CustomSettingsHelper.setFavemojiList(value);
                            syncFavemoji(context,
                                    CustomSettingsHelper.isFavemojiEnabled(), value);
                            GboardPatchesSettingsContract.refresh(host);
                        })));
        rows.add(new SwitchRow(
                "Collapse Emoji Kitchen",
                "Keep the Emoji Kitchen panel collapsed.",
                true,
                collapse,
                value -> {
                    CustomSettingsHelper.setCollapseEmojiKitchenEnabled(value);
                    GboardPatchesSettingsContract.refresh(host);
                }));
        return new Section("Favemoji", rows);
    }

    private static void syncFavemoji(final Context context, final boolean enabled,
            final String list) {
        if (context == null) {
            return;
        }
        final Context app = context.getApplicationContext() != null
                ? context.getApplicationContext() : context;
        new Thread(() -> FavemojiHelper.syncFavoritesToDatabase(app, enabled, list),
                "FavemojiSettingsSync").start();
    }

    private static Section flagSection(FeatureHost host, Context context) {
        boolean hideUndo = CustomSettingsHelper.isHideUndoSuggestionsEnabled();
        int columns = CustomSettingsHelper.getEmojiPickerColumns();
        List<Row> rows = new ArrayList<Row>();
        rows.add(new SwitchRow(
                "Hide Undo/Redo suggestions",
                "Hide the Undo and Redo chips from the suggestion strip.",
                true,
                hideUndo,
                value -> {
                    CustomSettingsHelper.setHideUndoSuggestionsEnabled(value);
                    GboardPatchesSettingsContract.refresh(host);
                }));
        rows.add(new SelectorRow(
                "Emoji picker columns",
                "Number of emoji columns. Default uses Gboard's value.",
                columns > 0 ? Integer.toString(columns) : "Default",
                true,
                () -> GboardPatchesSettingsContract.showPositiveIntegerDialog(
                        host,
                        "Emoji picker columns",
                        "Enter a column count",
                        columns > 0 ? columns : 8,
                        value -> {
                            CustomSettingsHelper.setEmojiPickerColumns(value);
                            GboardPatchesSettingsContract.refresh(host);
                        })));
        return new Section("Flag overrides", rows);
    }

    private static Section snippetSection(FeatureHost host) {
        List<Row> rows = new ArrayList<Row>();
        for (int digit = 0; digit < 10; digit++) {
            final int slot = digit;
            String value = CustomSettingsHelper.getSnippet(digit);
            String display = value.isEmpty() ? "(empty)"
                    : (value.length() > 24 ? value.substring(0, 24) + "..." : value);
            rows.add(new SelectorRow(
                    "Digit snippet " + digit,
                    "Long-press " + digit + " to insert this text.",
                    display,
                    true,
                    () -> GboardPatchesSettingsContract.showTextInputDialog(
                            host,
                            "Digit snippet " + slot,
                            "Text to insert",
                            CustomSettingsHelper.getSnippet(slot),
                            value1 -> {
                                CustomSettingsHelper.setSnippet(slot, value1);
                                GboardPatchesSettingsContract.refresh(host);
                            })));
        }
        return new Section("Digit snippets (0-9)", rows);
    }

    private static Section geminiSection(FeatureHost host, Context context) {
        List<Row> rows = new ArrayList<Row>();
        String apiKey = CustomSettingsHelper.getGeminiApiKey();
        rows.add(new SelectorRow(
                "Gemini API key",
                "Used by the G (Action 1) and Q (Action 2) keys.",
                apiKey.trim().isEmpty() ? "Not set" : "Set",
                true,
                () -> GboardPatchesSettingsContract.showTextInputDialog(
                        host,
                        "Gemini API key",
                        "Paste your API key",
                        CustomSettingsHelper.getGeminiApiKey(),
                        value -> {
                            CustomSettingsHelper.setGeminiApiKey(value);
                            GboardPatchesSettingsContract.refresh(host);
                        })));
        String prompt1 = CustomSettingsHelper.getGeminiAction1Prompt();
        rows.add(new SelectorRow(
                "Action 1 prompt (G)",
                "Instruction for rewriting the selection or editor text.",
                prompt1.trim().isEmpty() ? "Default" : "Edit",
                true,
                () -> GboardPatchesSettingsContract.showTextInputDialog(
                        host,
                        "Action 1 prompt",
                        "Instruction for Gemini",
                        CustomSettingsHelper.getGeminiAction1Prompt(),
                        value -> {
                            CustomSettingsHelper.setGeminiAction1Prompt(value);
                            GboardPatchesSettingsContract.refresh(host);
                        })));
        String prompt2 = CustomSettingsHelper.getGeminiAction2Prompt();
        rows.add(new SelectorRow(
                "Action 2 prompt (Q)",
                "Instruction for replying to the clipboard conversation.",
                prompt2.trim().isEmpty() ? "Default" : "Edit",
                true,
                () -> GboardPatchesSettingsContract.showTextInputDialog(
                        host,
                        "Action 2 prompt",
                        "Instruction for Gemini",
                        CustomSettingsHelper.getGeminiAction2Prompt(),
                        value -> {
                            CustomSettingsHelper.setGeminiAction2Prompt(value);
                            GboardPatchesSettingsContract.refresh(host);
                        })));
        return new Section("Gemini actions", rows);
    }
}
