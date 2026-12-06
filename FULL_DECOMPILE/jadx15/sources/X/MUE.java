package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUE {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "ICON";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "IMAGE";
            case 3:
                return "VIDEO";
            case 4:
                return "TEXT_ONLY";
            default:
                return "NONE";
        }
    }
}
