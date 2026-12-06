package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSA {
    public static final 9A6 A00(float f, float f2, float f3, int i, boolean z) {
        9A6 r3 = Fv3.A0Z();
        r3.setColor(i);
        float f4 = f;
        if (z) {
            f4 = f2;
        }
        float f5 = f4 * f3;
        if (!z) {
            f = f2;
        }
        float f6 = f * f3;
        float[] fArrA1b = AbstractC1600L6t.A1b(f5, 8);
        fArrA1b[1] = f5;
        fArrA1b[2] = f6;
        fArrA1b[3] = f6;
        AbstractC1603L6w.A10(r3, fArrA1b, f6, f5);
        return r3;
    }
}
