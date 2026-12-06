package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lm6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3006Lm6 extends 1NX {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public 1Rt A05;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        float fA00 = Fv3.A00(r29, this.A02);
        r29.A09(-1371868854, 0);
        try {
            9A6 r8 = AbstractC1602L6v.A0g(r29, new C6552NMa(this, fA00, 11), new Object[]{Integer.valueOf(this.A01), Float.valueOf(fA00)});
            float f = this.A00;
            float fA02 = Math.abs(f) <= Float.MAX_VALUE ? 1Zw.A02(f) * 100.0f : 0.0f;
            20X r2 = 1Rt.A02;
            long j = this.A03;
            1Rt r18 = 2H1.A09(r2, j).A00(this.A05);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2IP(Fv5.A0L(r8, 2H1.A0D(2H1.A08(r2, fA02), this.A04), j), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
