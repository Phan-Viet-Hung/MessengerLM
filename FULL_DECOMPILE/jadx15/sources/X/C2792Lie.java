package X;

import android.content.res.Resources;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2792Lie extends 1NX {
    public M4P A00;
    public Function1 A01;
    public boolean A02;

    public 1Jx render(2Gk r70) {
        int i;
        int i2;
        String strA0J;
        csz.A0q(r70, 0);
        Y8J y8j = new Y8J(0Rv.A01, 0Rv.A0N, 0Rv.A0C);
        M4P m4p = this.A00;
        boolean z = this.A02;
        20X r4 = Fv3.A0S(m4p, 1);
        1Rt r6 = 2H1.A02(r4);
        long jA0H = 2J6.A0H();
        1S9 r3 = 1S9.A06(jA0H);
        long jA09 = 2J6.A09();
        1Rt r57 = 2H1.A0m(r6, r3, 1S9.A06(jA09));
        2JS r51 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        Fqo fqoA04 = 8f3.A04(m4p.A07, (java.util.Map) null);
        1Rt r2 = Fv8.A0S(r4, 64);
        Float fA0i = ANR.A0i();
        Float fA0a = AbstractC1604L6x.A0a(new C3354Lri(fqoA04, 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null), null, null, null), arrayListA0z);
        1Rt r59 = Fv6.A0L(2QL.A0Q(r4, (1S9) null, fA0a, fA0a, (Float) null), 2J6.A0F());
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r46 = 2H1.A02(r4);
        ArrayList arrayListA0z3 = 001.A0z();
        String str = m4p.A04;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2d;
        long jA07 = 2J6.A07();
        C4035M9g c4035M9gA00 = C4035M9g.A00(jA07);
        1QN r27 = 1QN.A07;
        1RT r29 = 1RT.A03;
        arrayListA0z3.add(new C3489Ltt(null, null, r4, r27, null, r29, mgy, mgv, c4035M9gA00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (m4p.A0G) {
            AbstractC1601L6u.A1R(Fv6.A0V(Fv4.A0S(r4, 2J6.A0G()), jA09), 7HS.A23, AbstractC5346Mmq.A0N(r70, MGY.A2b, null), arrayListA0z3);
        }
        arrayListA0z2.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        String str2 = m4p.A09;
        if (str2 != null) {
            arrayListA0z2.add(new C3489Ltt(null, null, ANS.A0P(r4, 2J6.A0d(2)), r27, null, r29, MGY.A2p, MGV.A05, C4035M9g.A00(jA07), str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        int i3 = m4p.A00;
        Resources resourcesA08 = Fv7.A08(r70);
        long j = AbstractC5199Mjb.A00;
        String strA00 = i3 < 1000 ? null : 0Ll.A00(resourcesA08, Integer.valueOf(i3), 1000, false, true, false);
        if (m4p.A0E) {
            if (strA00 != null) {
                i2 = 2132018672;
                strA0J = Fv5.A0y(r70, m4p.A03, strA00, i2);
            } else {
                i = 2132018671;
                strA0J = 2ZT.A0J(r70, m4p.A03, i);
            }
        } else if (strA00 != null) {
            i2 = 2132018702;
            strA0J = Fv5.A0y(r70, m4p.A03, strA00, i2);
        } else {
            i = 2132018701;
            strA0J = 2ZT.A0J(r70, m4p.A03, i);
        }
        arrayListA0z2.add(new C3489Ltt(null, null, ANS.A0P(r4, 2J6.A0d(2)), r27, null, r29, MGY.A2p, MGV.A0A, C4035M9g.A00(jA07), strA0J, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (z) {
            AbstractC1601L6u.A1R(2QL.A0Q(Fv4.A0S(r4, jA0H), (1S9) null, (Float) null, fA0i, (Float) null), 7HS.A0p, AbstractC5346Mmq.A0N(r70, MGY.A2n, null), arrayListA0z);
        }
        return AbstractC1600L6t.A0c(new 2JV(r57, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r4, y8j, C1612L7f.A03(this, 85), null);
    }
}
