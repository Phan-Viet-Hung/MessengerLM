package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUW {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "FocusedAndFilled";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "FocusedOrFilled";
            case 3:
                return "Filled";
            case 4:
                return "FocusedAndFilledNotBlank";
            case 5:
                return "FocusedOrFilledNotBlank";
            case 6:
                return "FilledNotBlank";
            default:
                return "Visible";
        }
    }
}
