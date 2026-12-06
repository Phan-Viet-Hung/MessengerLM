package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lm7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3007Lm7 extends 1NX {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public 1Jx A04;
    public 1Rt A05;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        float fA00 = Fv3.A00(r14, this.A01);
        r14.A09(-330274406, 0);
        try {
            9A6 r3 = AbstractC1602L6v.A0g(r14, new C6552NMa(this, fA00, 12), new Object[]{Integer.valueOf(this.A00), Float.valueOf(fA00)});
            2JS r7 = 2JS.A04;
            2JR r8 = 2JR.A03;
            1Rt r4 = 20Y.A02(r3, 2H1.A0m(2H1.A0C(2H1.A0D(1Rt.A02, this.A03), this.A02), Fv5.A0t(), Fv5.A0r())).A00(this.A05);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A04;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, r7, r8, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
