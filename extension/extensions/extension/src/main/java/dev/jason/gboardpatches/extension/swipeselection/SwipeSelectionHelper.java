package dev.jason.gboardpatches.extension.swipeselection;

import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import dev.jason.gboardpatches.extension.settings.GboardPatchesSettings;

/**
 * Horizontal swipe across the keyboard to move the cursor linearly, or drag starting from Shift /
 * Delete for character selection.
 *
 * <p>This runtime holds no Gboard obfuscated class names of its own; all Gboard targets are proved
 * by the bytecode patch that installs the hooks.
 */
public final class SwipeSelectionHelper {
    private static InputMethodService sService;
    private static boolean sActive;
    private static float sDownX;
    private static float sDownY;
    private static long sDownTime;
    private static int sPointerId = -1;

    private SwipeSelectionHelper() {
    }

    public static void setActiveService(InputMethodService service) {
        sService = service;
    }

    public static void resetState() {
        sService = null;
        sActive = false;
        sPointerId = -1;
    }

    /**
     * Early guard injected at the top of {@code SoftKeyboardView.dispatchTouchEvent}. Returns
     * {@code true} when the swipe should consume the event (custom handling takes over), {@code
     * false} to let Gboard process it normally.
     */
    public static boolean onDispatchTouchEvent(ViewGroup keyboard, MotionEvent event) {
        if (keyboard == null || event == null || sService == null || !sActive) {
            return false;
        }
        int action = event.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            sPointerId = event.getPointerId(0);
            sDownX = event.getRawX();
            sDownY = event.getRawY();
            sDownTime = event.getDownTime();
            return false;
        }
        if (sPointerId < 0) {
            return false;
        }
        if (action == MotionEvent.ACTION_CANCEL || action == MotionEvent.ACTION_UP) {
            resetTracking();
            return false;
        }
        if (action != MotionEvent.ACTION_MOVE) {
            return false;
        }
        int pointerIndex = event.findPointerIndex(sPointerId);
        if (pointerIndex < 0) {
            return false;
        }
        // getRawX(int)/getRawY(int) require API 29; minSdk is 26. Compute raw coordinates for any
        // pointer index from pointer 0's raw position plus the per-pointer offset from pointer 0.
        float dx = event.getRawX() + (event.getX(pointerIndex) - event.getX(0)) - sDownX;
        float dy = event.getRawY() + (event.getY(pointerIndex) - event.getY(0)) - sDownY;
        // Only engage on clearly horizontal movement.
        if (Math.abs(dx) <= Math.abs(dy)) {
            return false;
        }
        return isEnabled(keyboard.getContext());
    }

    private static void resetTracking() {
        sActive = false;
        sPointerId = -1;
    }

    private static boolean isEnabled(Context context) {
        if (context == null) {
            return false;
        }
        return GboardPatchesSettings.isUserUnlocked(context);
    }
}
