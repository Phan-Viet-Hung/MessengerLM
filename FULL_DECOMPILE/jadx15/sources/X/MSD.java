package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSD {
    public static final String A00(int i) {
        switch (i) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "network";
            case 3:
                return "disk";
            case 4:
            case 5:
            case 6:
                return "memory";
            case 7:
                return "local";
            default:
                return "unknown";
        }
    }
}
