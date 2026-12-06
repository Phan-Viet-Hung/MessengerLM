package X;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: renamed from: X.MQo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4463MQo {
    public static final void A00(Context context, MDZ mdz, int i) {
        Boolean bool;
        String str;
        Object objDRA = 18m.A0K().DRA(1QS.A0Z);
        if ((objDRA instanceof Boolean) && (bool = (Boolean) objDRA) != null && bool.booleanValue()) {
            if (i == 0) {
                str = "LONG_PRESS";
            } else if (i == 1) {
                str = "HAPTIC_FEEDBACK";
            } else if (i == 3) {
                str = "KEYBOARD_TAP";
            } else if (i == 4) {
                str = "CLOCK_TICK";
            } else if (i == 6) {
                str = "CONTEXT_CLICK";
            } else if (i == 25) {
                str = "DRAG_START";
            } else if (i == 16) {
                str = "CONFIRM";
            } else if (i == 17) {
                str = "REJECT";
            } else if (i != 21) {
                str = i != 22 ? "UNKNOWN" : "TOGGLE_OFF";
            } else {
                str = "TOGGLE_ON";
            }
            Toast.makeText(context, 0SF.A0y("Haptic Triggered - type: ", mdz.stringValue, ", \n value: ", str), 0).show();
        }
    }
}
