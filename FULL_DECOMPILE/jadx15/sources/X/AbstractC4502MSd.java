package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MSd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4502MSd {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "CLOSED";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "RESOLVED";
                break;
            default:
                str = "OPEN";
                break;
        }
        return Dhj.A08(str, iIntValue);
    }
}
