package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ljr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2867Ljr extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1Jx A02;
    public 1Rt A03;

    public 1Jx render(2Gk r26) {
        2JS r13 = Fv3.A0r(r26, 0);
        20X r6 = 1Rt.A02;
        1Rt r8 = 2H1.A0C(r6, 2J6.A0D()).A00(this.A03);
        ArrayList arrayListA0z = 001.A0z();
        Float fA0d = 7Bs.A0d();
        1Rt r15 = 2QL.A0Q(r6, Fv8.A0o(), fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z2.add(r0);
        }
        arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Jx r2 = this.A02;
        Float fA0i = ANR.A0i();
        if (r2 != null) {
            arrayListA0z.add(new 2IP(2H1.A0I(2QL.A0Q(r6, (1S9) null, (Float) null, fA0i, (Float) null), Fv5.A0t()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r2), false));
        }
        1Jx r3 = this.A00;
        if (r3 != null) {
            arrayListA0z.add(new 2IP(2H1.A0I(2QL.A0Q(r6, (1S9) null, (Float) null, fA0i, (Float) null), Fv5.A0t()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false));
        }
        return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
