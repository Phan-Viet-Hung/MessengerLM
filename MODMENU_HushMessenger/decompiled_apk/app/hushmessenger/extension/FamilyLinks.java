package app.hushmessenger.extension;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class FamilyLinks {
    private FamilyLinks() {
    }

    public static void launched(boolean z, Context context, Intent intent) {
        if (z || context == null || intent == null) {
            return;
        }
        Intent intent2 = new Intent(intent);
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        try {
            context.startActivity(intent2);
        } catch (Throwable th) {
            if (intent2.getPackage() == null) {
                Log.w("MessengerLM", "Can't open the link", th);
                return;
            }
            Log.w("MessengerLM", "Can't open the link in " + intent2.getPackage() + ", trying the browser", th);
            intent2.setPackage(null);
            try {
                context.startActivity(intent2);
            } catch (Throwable th2) {
                Log.w("MessengerLM", "Can't open the link", th2);
            }
        }
    }
}
