package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4541MTs {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "LIVE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "FINAL";
            case 3:
                return "UNKNOWN";
            default:
                return "SCHEDULED";
        }
    }
}
