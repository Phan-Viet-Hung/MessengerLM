package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MeA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4940MeA {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "CENTER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "END";
                break;
            default:
                str = "START";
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
                return "CENTER";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "END";
            default:
                return "START";
        }
    }
}
