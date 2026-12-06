package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MeB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4941MeB {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "Center";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "End";
                break;
            default:
                str = "Start";
                break;
        }
        return Dhj.A08(str, iIntValue);
    }

    public static String A01(Integer num) {
        if (num == null) {
            return "null";
        }
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "Center";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "End";
            default:
                return "Start";
        }
    }
}
