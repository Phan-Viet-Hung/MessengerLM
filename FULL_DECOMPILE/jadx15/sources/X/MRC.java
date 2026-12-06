package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRC {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "MODERATE";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "EXPENSIVE";
                break;
            case 3:
                str = "SPLURGE";
                break;
            case 4:
                str = "NOT_APPLICABLE";
                break;
            case 5:
                str = "UNKNOWN";
                break;
            default:
                str = "CHEAP";
                break;
        }
        return Dhj.A08(str, iIntValue);
    }
}
