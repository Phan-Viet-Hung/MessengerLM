package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4542MTt {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "EURO";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "NFL";
            case 3:
                return "UNKNOWN";
            default:
                return "WORLD_CUP";
        }
    }
}
