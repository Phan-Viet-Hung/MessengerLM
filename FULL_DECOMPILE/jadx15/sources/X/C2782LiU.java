package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2782LiU extends 1NX {
    public 5nA A00;
    public boolean A01;
    public boolean A02;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        long jA0K = 2J6.A0K();
        if (!this.A02) {
            2JS r10 = 2JS.A04;
            1Rt r5 = Fv5.A0W(2QL.A0R(1Rt.A02, r10), jA0K);
            boolean z = this.A01;
            1Rt r6 = 2H1.A0O(2H1.A0T(2H1.A0V(r5, 1S9.A06(z ? ANS.A07() : 2J6.A09())), Fv7.A0x(z ? 4 : 6)), Fv8.A0o());
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new LHe(ady.A1v, EnumC4250MHz.FILLED, EnumC4148MDr.A06, EnumC4125MCu.A03, null, C6611NOi.A00(this, 2ZT.A0I(r26, 2132026293), 126), 0Rv.A00, false));
            return new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        20X r0 = 1Rt.A02;
        2JS r3 = 2JS.A04;
        1Rt r7 = 2H1.A0F(Fv5.A0b(Fv4.A0W(2QL.A0R(r0, r3), r26, 2132410389), r26, 2132410389), Fv6.A0y(r26));
        2JR r11 = 2JR.A03;
        ArrayList arrayListA0z2 = 001.A0z();
        B67 b67A04 = B66.A04(r26.A0D);
        b67A04.A0B();
        B66 b66 = b67A04.A01;
        if (b66 != null) {
            arrayListA0z2.add(b66);
        }
        return new 2IP(r7, (1S9) null, (1S9) null, r3, (2JS) null, r11, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
