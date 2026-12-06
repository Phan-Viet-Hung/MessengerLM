package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3279LqV extends 1NX {
    public 5nA A00;
    public 5nA A01;
    public boolean A02;

    private final 2IP A03(65P r22) {
        ady adyVar = ady.A76;
        5nA r2 = this.A00;
        LHe lHe = new LHe(adyVar, EnumC4250MHz.FILLED, EnumC4148MDr.A06, EnumC4125MCu.A03, null, C6611NOi.A00(r2, 2ZT.A0I(r22, 2132026601), 128), 0Rv.A00, false);
        return new 2IP(Fv4.A0S(1Rt.A02, MVG.A00), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, 18l.A0w(lHe), false);
    }

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        boolean z = this.A02;
        2JS r10 = MW7.A03;
        if (z) {
            2JR r11 = MW7.A05;
            1S9 r7 = 1S9.A06(MW7.A01);
            1Rt r6 = ANS.A0P(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), MW7.A02);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(A03(r26));
            ady adyVar = ady.AEF;
            5nA r5 = this.A01;
            arrayListA0z.add(new LHe(adyVar, EnumC4250MHz.FILLED, EnumC4148MDr.A04, EnumC4125MCu.A03, null, C6611NOi.A00(r5, 2ZT.A0I(r26, 2132035902), 128), 0Rv.A00, false));
            return new 2IP(r6, r7, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z, false);
        }
        2JR r12 = MW7.A04;
        1S9 r8 = 1S9.A06(MW7.A00);
        1Rt r9 = 2H1.A0K(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1S9.A06(MW7.A02));
        ArrayList arrayListA0z2 = 001.A0z();
        ady adyVar2 = ady.AEF;
        5nA r3 = this.A01;
        arrayListA0z2.add(new LHe(adyVar2, EnumC4250MHz.FILLED, EnumC4148MDr.A04, EnumC4125MCu.A03, null, C6611NOi.A00(r3, 2ZT.A0I(r26, 2132035902), 128), 0Rv.A00, false));
        arrayListA0z2.add(A03(r26));
        return new 2JV(r9, r8, (1S9) null, (1S9) null, (2JS) null, r10, r12, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
