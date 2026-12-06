package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUU {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "ConsentSecondary";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "Text";
            case 3:
                return "PrimaryDeemphasized";
            case 4:
                return "ConsentPrimary";
            default:
                return "Primary";
        }
    }
}
