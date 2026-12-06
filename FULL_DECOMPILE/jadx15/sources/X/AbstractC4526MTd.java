package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4526MTd {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "contextual";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "event_reminder";
            default:
                return 4HV.A00(515);
        }
    }
}
