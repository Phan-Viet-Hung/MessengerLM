package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lpa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3222Lpa extends 1NX {
    public 1Rt A00;
    public static final long A02 = 2J6.A0d(102);
    public static final long A01 = 2J6.A0d(56);

    public 1Jx render(2Gk r20) {
        2JS r13 = Fv3.A0r(r20, 0);
        2JR r14 = 2JR.A03;
        1Rt r9 = this.A00;
        ArrayList arrayListA0z = 001.A0z();
        20X r6 = 1Rt.A02;
        long j = A01;
        1Rt r8 = 2H1.A0C(2H1.A09(r6, j), j);
        Fvx fvx = new Fvx(77);
        long jA0D = AbstractC1600L6t.A0D();
        arrayListA0z.add(AP1.A01(r20, r8, fvx, jA0D));
        long j2 = A02;
        arrayListA0z.add(AP1.A01(r20, 2H1.A0C(2H1.A09(r6, j2), j2), new Fvx(78), jA0D));
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
    }
}
