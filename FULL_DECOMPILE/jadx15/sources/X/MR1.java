package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MR1 {
    public static void A00(MZ1 mz1, 2RU r2, 1Rq r3) {
        int i;
        int i2;
        r2.A2B(mz1.A01);
        r3.A0I = mz1.A02;
        r2.A2I(mz1.A04);
        switch (mz1.A0C.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            default:
                i = 0;
                break;
        }
        r3.A0B = i;
        switch (mz1.A0B.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i2 = 2;
                break;
            default:
                i2 = 0;
                break;
        }
        r3.A09 = i2;
        r3.A0C = 1 - mz1.A0D.intValue() != 0 ? 0 : 1;
        r2.A2J(mz1.A08);
        r3.A0f = mz1.A0H;
    }
}
