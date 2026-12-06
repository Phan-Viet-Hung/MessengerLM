package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: X.LpW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3218LpW extends 1NX {
    public static final List A01 = Arrays.asList(7Bs.A1b(Float.valueOf(48.0f), Float.valueOf(95.0f), 02y.A00(Float.valueOf(58.0f), Float.valueOf(91.0f)), 02y.A00(Float.valueOf(72.0f), Float.valueOf(77.0f))));
    public int A00;

    public 1Jx render(2Gk r35) {
        csz.A0q(r35, 0);
        List list = A01;
        int i = this.A00;
        02y r1 = (02y) AbstractC1602L6v.A14(list, i);
        float fA02 = 18k.A02(r1.first);
        float fA03 = 18k.A02(r1.second);
        r35.A09(1748827291, 0);
        try {
            4MH r0 = 4MH.A0E;
            1PS r2 = r35.A0D;
            int iA06 = AbstractC5343Mmn.A06(r0, r2, r35);
            r35.A07();
            r35.A09(1748827292, 0);
            int iA07 = AbstractC5343Mmn.A06(4MH.A0F, r2, r35);
            r35.A07();
            2JS r22 = 2JS.A04;
            20X r9 = 1Rt.A02;
            2QH r16 = 2QH.A05;
            1S9 r3 = 1S9.A07(r16);
            2QH r15 = 2QH.A03;
            1Rt r17 = 2H1.A0h(r9, r3, 1S9.A07(r15));
            ArrayList arrayListA0z = 001.A0z();
            ANb aNbA00 = ANb.A00(i);
            ANe aNe = ANe.A02;
            L79 l79 = L78.A00;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(56.0d);
            Fv9.A18(L78.A03((L78) AbstractC1610L7d.A0E(l79.A0P(jDoubleToRawLongBits).A0Q(jDoubleToRawLongBits), null, null, 1S9.A07(r16), 1S9.A07(r16), null, 1S9.A07(r15), null, null, null), null, Float.valueOf(0.0f)), aNbA00, aNe, arrayListA0z, 0);
            1Rt r24 = 2QL.A0Q(2H1.A0F(r9, 1S9.A07(r16)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            ANb aNbA01 = ANb.A00(i);
            ANe aNe2 = ANe.A04;
            arrayListA0z2.add(new ANi((L78) AbstractC1610L7d.A07(l79.A0O(fA02).A0P(Fv3.A03(16.0f)), Fv7.A0w(0.0f)), aNbA01, aNe2, iA06));
            arrayListA0z2.add(new ANi((L78) AbstractC1610L7d.A07(l79.A0O(fA03).A0P(Fv3.A03(12.0f)), Fv7.A0w(6.0f)), ANb.A00(i), aNe2, iA07));
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
