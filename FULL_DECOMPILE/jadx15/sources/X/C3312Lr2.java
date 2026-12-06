package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3312Lr2 extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1PX A02;
    public boolean A03;

    private final 2IP A03(1Jx r12, 65P r13, 1Rt r14, boolean z) {
        2JS r5 = 2JS.A04;
        1Rt r4 = 1Rt.A02;
        1Rt r3 = 20Y.A0c(2H1.A02(r4), false);
        if (!z) {
            boolean zA0q = 002.A0q(2Lh.A00(Fv3.A05(r13)), 1);
            1S9 r0 = 1S9.A06(9221401712017801217L);
            r4 = zA0q ? 2H1.A0T(r4, r0) : 2H1.A0O(r4, r0);
        }
        return new 2IP(AbstractC1601L6u.A0V(r3, r4, r14), (1S9) null, (1S9) null, (2JS) null, r5, (2JR) null, (5tT) null, (String) null, ANS.A0v(r12), false);
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        1PX r1 = this.A02;
        C2599LfW c2599LfW = new C2599LfW(C5709MuH.A00, r1);
        C2599LfW c2599LfW2 = new C2599LfW(C5708MuG.A00, r1);
        20X r9 = 1Rt.A02;
        1Rt r10 = 20Y.A0c(2H1.A02(r9), false);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A03(this.A01, r22, 5H5.A07(c2599LfW, r9), false));
        arrayListA0z.add(A03(this.A00, r22, 5H5.A07(c2599LfW2, r9.A01(new 38n(2IF.A07, -100.0f))), this.A03));
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
