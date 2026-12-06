package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LmA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3010LmA extends 1NX {
    public long A00;
    public 1Jx A01;
    public 1Jx A02;
    public 1Jx A03;
    public 1Rt A04;
    public 2JS A05;

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        2JS r4 = this.A05;
        1Rt r3 = this.A04;
        ArrayList arrayListA0z = 001.A0z();
        1Jx r0 = this.A02;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        2JS r14 = 2JS.A04;
        1S9 r10 = Fv5.A0r();
        20X r8 = 1Rt.A02;
        1Rt r9 = 2H1.A0S(r8, 1S9.A06(this.A00));
        ArrayList arrayListA0z2 = 001.A0z();
        1Jx r7 = this.A01;
        if (r7 != null) {
            arrayListA0z2.add(new 2IP(2QL.A0Q(r8, (1S9) null, (Float) null, ANR.A0i(), (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r7), false));
        }
        1Jx r1 = this.A03;
        if (r1 != null) {
            arrayListA0z2.add(r1);
        }
        arrayListA0z.add(new 2JV(r9, r10, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r4, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
