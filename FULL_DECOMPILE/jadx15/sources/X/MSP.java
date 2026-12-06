package X;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSP {
    public static final void A00(Context context, boolean z) {
        Vibrator vibrator;
        if (context != null) {
            long j = z ? 500L : 50L;
            Object systemService = context.getSystemService("vibrator");
            if (!(systemService instanceof Vibrator) || (vibrator = (Vibrator) systemService) == null) {
                return;
            }
            vibrator.vibrate(VibrationEffect.createOneShot(j, -1));
        }
    }
}
