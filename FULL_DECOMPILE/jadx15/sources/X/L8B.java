package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8B {
    public static String A00;
    public static boolean A01;
    public static boolean A02;
    public static boolean A03;
    public static final L8B A05 = new L8B();
    public static final 0MK A04 = AbstractC1601L6u.A0O();

    public static final void A00(int i) {
        AbstractC1602L6v.A0n(A04).markerStart(i, true);
    }

    public static final void A01(int i, short s) {
        AbstractC1602L6v.A0n(A04).markerEnd(i, s);
    }

    public static final void A02(String str, int i) {
        AbstractC1602L6v.A0n(A04).markerPoint(i, str);
    }

    public static final void A03(String str, String str2, int i) {
        AbstractC1602L6v.A0n(A04).markerAnnotate(i, str, str2);
    }

    public final void A04(Integer num, String str) {
        short s;
        if (csz.areEqual(str, A00)) {
            switch (num.intValue()) {
                case 0:
                    s = 2;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    s = 3;
                    break;
                default:
                    s = 4;
                    break;
            }
            A01(283779930, s);
            A00 = null;
        }
    }
}
