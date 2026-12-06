package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MSw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4519MSw {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "NO_MICROPHONE_PERMISSION";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "OUT_OF_CAPACITY";
            case 3:
                return "UNSUPPORTED_VERSION";
            case 4:
                return "GENERAL_ERROR";
            case 5:
                return "ONGOING_CALL";
            default:
                return "NO_NETWORK_CONNECTION";
        }
    }
}
