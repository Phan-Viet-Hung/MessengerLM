package X;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUH {
    public static boolean A00(Context context, InterfaceC6707NSb interfaceC6707NSb) {
        try {
            Rli.A02(context, UNY.A00(context, interfaceC6707NSb), "nme_gai_msgr_imagine_quota_limit_upsell", "nme_gai", 39C.A03("should_skip_transition", "true"));
            return true;
        } catch (Exception e) {
            0sS.A0H("MsgrFxCalSettingsLauncher", "Failed to launch FXCAL via Bloks helper", e);
            return false;
        }
    }
}
