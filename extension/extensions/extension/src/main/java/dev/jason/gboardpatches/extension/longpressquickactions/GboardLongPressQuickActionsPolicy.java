package dev.jason.gboardpatches.extension.longpressquickactions;

import android.content.res.Resources;

public final class GboardLongPressQuickActionsPolicy {
    // Drawable resource names resolved at runtime via Resources.getIdentifier().
    // Hardcoded Gboard drawable IDs (0x7f08*) shift between releases and break patching.
    private static final QuickAction SELECT_ALL = new QuickAction(
            -0x2766, "ic_menu_selectall", GboardEditingShortcutPolicy.Shortcut.SELECT_ALL, true);
    private static final QuickAction UNDO = new QuickAction(
            -0x273d, "ic_undo", GboardEditingShortcutPolicy.Shortcut.UNDO, false);
    private static final QuickAction COPY = new QuickAction(
            -0x2767, "ic_copy", GboardEditingShortcutPolicy.Shortcut.COPY, true);
    private static final QuickAction CUT = new QuickAction(
            -0x2769, "ic_cut", GboardEditingShortcutPolicy.Shortcut.CUT, true);
    private static final QuickAction PASTE = new QuickAction(
            -0x2768, "ic_paste", GboardEditingShortcutPolicy.Shortcut.PASTE, true);
    private static final QuickAction REDO = new QuickAction(
            -0x27a3, "ic_redo", GboardEditingShortcutPolicy.Shortcut.REDO, false);

    /**
     * Resolves a Gboard drawable resource ID by name at release time.
     * Returns 0 if the name is not found (caller should handle gracefully).
     */
    public static int resolveIconResId(Resources res, String packageName, String name) {
        if (res == null || name == null) {
            return 0;
        }
        return res.getIdentifier(name, "drawable", packageName);
    }

    private GboardLongPressQuickActionsPolicy() {
    }

    public static QuickAction plan(int keyId, String pressText, int[] existingCodes) {
        QuickAction action = resolve(keyId, pressText);
        if (action == null || contains(existingCodes, action.actionCode)) {
            return null;
        }
        return action;
    }

    public static Integer contextMenuActionFor(int keyId, String pressText,
            String actionTypeName, int selectedCode) {
        if (!isQuickActionEvent(keyId, pressText, actionTypeName, selectedCode)) {
            return null;
        }
        QuickAction action = resolve(keyId, pressText);
        if (action == null || action.contextMenuActionId == 0) {
            return null;
        }
        return Integer.valueOf(action.contextMenuActionId);
    }

    public static boolean isQuickActionEvent(int keyId, String pressText,
            String actionTypeName, int selectedCode) {
        if (!"LONG_PRESS".equals(actionTypeName)) {
            return false;
        }
        QuickAction action = resolve(keyId, pressText);
        return action != null && action.actionCode == selectedCode;
    }

    public static boolean containsAssignedAction(int keyId, String pressText,
            int[] existingCodes) {
        QuickAction action = resolve(keyId, pressText);
        return action != null && contains(existingCodes, action.actionCode);
    }

    public static GboardEditingShortcutPolicy.Shortcut shortcutForChord(
            int keyId, String pressText, int selectedCode, int typingPulseCode,
            int plainTextCode) {
        QuickAction action = resolve(keyId, pressText);
        if (action == null) {
            return null;
        }
        GboardEditingShortcutPolicy.Shortcut latinCarrier =
                GboardEditingShortcutPolicy.resolveLatinChord(
                        pressText, selectedCode, typingPulseCode);
        return selectedCode == action.actionCode
                || selectedCode == plainTextCode
                || latinCarrier == action.shortcut
                ? action.shortcut : null;
    }

    public static GboardEditingShortcutPolicy.Shortcut shortcutForPointerTarget(
            int keyId, String pressText, int pressCarrierCode,
            int typingPulseCode) {
        QuickAction action = resolve(keyId, pressText);
        if (action == null) {
            return null;
        }
        return GboardEditingShortcutPolicy.resolveLatinChord(
                pressText, pressCarrierCode, typingPulseCode) == action.shortcut
                ? action.shortcut : null;
    }

    public static boolean isZhuyinKeyId(int keyId) {
        return keyId >= 0x7f0b28b9 && keyId <= 0x7f0b28e5;
    }

    private static QuickAction resolve(int keyId, String pressText) {
        if (pressText == null) {
            return null;
        }
        return switch (keyId) {
            case 0x7f0b18d4 -> "a".equals(pressText) ? SELECT_ALL : null;
            case 0x7f0b17f7 -> "A".equals(pressText) ? SELECT_ALL : null;
            case 0x7f0b1a0d -> "z".equals(pressText) ? UNDO : null;
            case 0x7f0b18ad -> "Z".equals(pressText) ? UNDO : null;
            case 0x7f0b18e9 -> "c".equals(pressText) ? COPY : null;
            case 0x7f0b1808 -> "C".equals(pressText) ? COPY : null;
            case 0x7f0b1a03 -> "x".equals(pressText) ? CUT : null;
            case 0x7f0b18a8 -> "X".equals(pressText) ? CUT : null;
            case 0x7f0b19fb -> "v".equals(pressText) ? PASTE : null;
            case 0x7f0b18a3 -> "V".equals(pressText) ? PASTE : null;
            case 0x7f0b1a06 -> "y".equals(pressText) ? REDO : null;
            case 0x7f0b18a9 -> "Y".equals(pressText) ? REDO : null;
            case 0x7f0b28d1 -> "a".equals(pressText) ? SELECT_ALL : null;
            case 0x7f0b28c8 -> "z".equals(pressText) ? UNDO : null;
            case 0x7f0b28cb -> "c".equals(pressText) ? COPY : null;
            case 0x7f0b28d0 -> "x".equals(pressText) ? CUT : null;
            case 0x7f0b28e2 -> "v".equals(pressText) ? PASTE : null;
            case 0x7f0b28e4 -> "y".equals(pressText) ? REDO : null;
            default -> null;
        };
    }

    private static boolean contains(int[] values, int expected) {
        if (values == null) {
            return false;
        }
        for (int value : values) {
            if (value == expected) {
                return true;
            }
        }
        return false;
    }

    public static final class QuickAction {
        public final int actionCode;
        public final String iconResName;
        public final String debugName;
        public final int contextMenuActionId;
        public final GboardEditingShortcutPolicy.Shortcut shortcut;

        private QuickAction(int actionCode, String iconResName,
                GboardEditingShortcutPolicy.Shortcut shortcut,
                boolean dispatchThroughInputConnection) {
            this.actionCode = actionCode;
            this.iconResName = iconResName;
            this.shortcut = shortcut;
            this.debugName = shortcut.debugName;
            this.contextMenuActionId = dispatchThroughInputConnection
                    ? shortcut.contextMenuActionId : 0;
        }
    }
}
