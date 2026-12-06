package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4536MTn {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "MODERATE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "EXPENSIVE";
            case 3:
                return "SPLURGE";
            case 4:
                return "NOT_APPLICABLE";
            case 5:
                return "UNKNOWN";
            default:
                return "CHEAP";
        }
    }
}
