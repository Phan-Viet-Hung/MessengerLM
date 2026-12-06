package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MSc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4501MSc {
    public static int A00(Integer num) {
        String strA00;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                strA00 = "LOADING";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                strA00 = "READY";
                break;
            case 3:
                strA00 = "FAILED";
                break;
            default:
                strA00 = ANQ.A00(214);
                break;
        }
        return Dhj.A08(strA00, iIntValue);
    }
}
