package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4537MTo {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "PLANNED";
            case TonePalette.NEUTRAL /* 1 */:
                return "IN_PROGRESS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "COMPLETED";
            default:
                return "STOPPED";
        }
    }
}
