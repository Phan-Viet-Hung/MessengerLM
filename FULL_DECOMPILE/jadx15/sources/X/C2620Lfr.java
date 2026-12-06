package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lfr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2620Lfr extends 1NX {
    public Integer A00;

    public 1Jx render(2Gk r49) {
        csz.A0q(r49, 0);
        2JS r25 = 2JS.A0C;
        2JR r26 = 2JR.A06;
        20X r4 = 1Rt.A02;
        long jA09 = 2J6.A09();
        1Rt r38 = 2H1.A0W(r4, 1S9.A06(jA09));
        5tT r44 = 5tT.A02;
        ArrayList arrayListA0z = 001.A0z();
        int i = 1 - this.A00.intValue() != 0 ? 8 : 3;
        int i2 = 1;
        while (true) {
            1S9 r21 = Fv6.A0u(12);
            1Rt r20 = 2QL.A0Q(Fv6.A0X(r4, jA09), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            EnumC4133MDc enumC4133MDc = EnumC4133MDc.SIZE_60;
            ANb aNbA00 = ANb.A00(0);
            ANe aNe = ANe.A02;
            L79 l79 = L78.A00;
            Fv9.A18(l79.A0P(Fv3.A04(enumC4133MDc.sizeDip)).A0Q(Fv3.A04(enumC4133MDc.sizeDip)), aNbA00, aNe, arrayListA0z2, 0);
            2JR r33 = 2JR.A09;
            1Rt r28 = Fv6.A0V(r4, jA09);
            ArrayList arrayListA0z3 = 001.A0z();
            ANb aNbA01 = ANb.A00(1);
            ANe aNe2 = ANe.A04;
            arrayListA0z3.add(new ANi(l79.A0P(Fv3.A03(16.0f)).A0Q(Fv3.A03(250.0f)), aNbA01, aNe2, 24));
            arrayListA0z3.add(new ANi(l79.A0P(Fv3.A03(10.0f)).A0Q(Fv3.A03(125.0f)), ANb.A00(2), aNe2, 12));
            arrayListA0z2.add(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r33, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r20, r21, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z2, false));
            if (i2 == i) {
                return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r25, r26, r44, (String) null, arrayListA0z, false);
            }
            i2++;
        }
    }
}
