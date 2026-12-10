package dev.jason.gboardpatches.extension.emojikitchenbrowse;

public final class GboardEmojiKitchenBrowsePolicy {
    public static final String EMOJI_KITCHEN_BROWSE_FLAG = "enable_emoji_kitchen_browse";

    private GboardEmojiKitchenBrowsePolicy() {
    }

    public static Object maybeForceFlag(
            String flagName,
            Object stockResult,
            boolean enabled) {
        if (!enabled
                || !EMOJI_KITCHEN_BROWSE_FLAG.equals(flagName)
                || !Boolean.FALSE.equals(stockResult)) {
            return stockResult;
        }
        return Boolean.TRUE;
    }

}