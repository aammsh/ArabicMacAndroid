package ris58h.exkeymo_keyboard_layout;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Registered for android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS.
 * The system reads the keyboard layout metadata; no runtime action is needed.
 */
public class KeyboardLayoutReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Intentionally empty: layouts are declared via <meta-data> in the manifest.
    }
}
