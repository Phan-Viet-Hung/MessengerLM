package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3206LpK extends 1NX {
    public int A00 = 8;

    public C3206LpK() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r48) {
        20X r6 = Fv3.A0S(r48, 0);
        1Rt r37 = 2H1.A0U(r6, 1S9.A05(16.0f));
        ArrayList arrayListA0z = 001.A0z();
        int i = this.A00;
        int i2 = 0;
        while (i2 < i) {
            2JS r25 = 2JS.A04;
            long jA0c = 2J6.A0c(12.0f);
            1Rt r20 = 2QL.A0Q(Fv6.A0N(r6, jA0c), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            ANb aNbA00 = ANb.A00(i2);
            ANe aNe = ANe.A02;
            L79 l79 = L78.A00;
            long jA0c2 = 2J6.A0c(56.0f);
            Fv9.A18(l79.A0P(jA0c2).A0Q(jA0c2), aNbA00, aNe, arrayListA0z2, 0);
            1Rt r27 = Fv6.A0V(r6, jA0c);
            ArrayList arrayListA0z3 = 001.A0z();
            ANb aNbA01 = ANb.A00(i2);
            ANe aNe2 = ANe.A04;
            arrayListA0z3.add(new ANi((L78) AbstractC1610L7d.A07(l79.A0P(Fv3.A03(16.0f)).A0Q(Fv3.A03(180.0f)), Fv7.A0w(0.0f)), aNbA01, aNe2, 24));
            i2++;
            arrayListA0z3.add(new ANi((L78) AbstractC1610L7d.A07(l79.A0P(Fv3.A03(12.0f)).A0Q(Fv3.A03(120.0f)), Fv7.A0w(6.0f)), ANb.A00(i2), aNe2, 12));
            arrayListA0z2.add(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
