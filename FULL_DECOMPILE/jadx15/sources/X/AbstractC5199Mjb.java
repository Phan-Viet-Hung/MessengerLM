package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Mjb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5199Mjb {
    public static final long A00 = 2J6.A0d(78);

    /* JADX WARN: Code duplicated, block: B:12:0x0092  */
    public static final 2IP A00(Drawable drawable, 2Gk r66, M4P m4p, boolean z) {
        String str;
        int i;
        String str2;
        2JR r54 = 2JR.A05;
        20X r11 = 1Rt.A02;
        1Rt r59 = 20Y.A02(drawable, 2QL.A0E(2QL.A06(Fv5.A0Q(r11, 100.0f)), Fv8.A0o()));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r49 = Fv6.A0h(2H1.A08(r11, 100.0f), 1S9.A06(2J6.A0M()), 1S9.A06(2J6.A0K()), 2J6.A09());
        ArrayList arrayListA0z2 = 001.A0z();
        String str3 = m4p.A04;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2f;
        long jA07 = 2J6.A07();
        C4035M9g c4035M9gA00 = C4035M9g.A00(jA07);
        1QN r12 = 1QN.A07;
        1RT r14 = 1RT.A03;
        arrayListA0z2.add(new C3489Ltt(null, null, r11, r12, null, r14, mgy, mgv, c4035M9gA00, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (!z) {
            if (m4p.A00 == 0 && ((str2 = m4p.A0B) == null || str2.length() == 0)) {
                i = m4p.A0E ? 2132018669 : 2132018673;
            }
            arrayListA0z2.add(new C3489Ltt(null, null, ANS.A0P(r11, jA07), r12, null, r14, mgy, MGV.A05, C4035M9g.A00(jA07), 2ZT.A0J(r66, m4p.A03, i), null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        int i2 = m4p.A00;
        if (i2 > 0 || ((str = m4p.A0B) != null && str.length() != 0)) {
            boolean z2 = m4p.A0E;
            String strA0J = m4p.A0B;
            if (strA0J == null || strA0J.length() == 0) {
                Resources resourcesA08 = Fv7.A08(r66);
                if (i2 < 1000) {
                    strA0J = 2ZT.A0I(r66, z2 ? 2132018668 : 2132018661);
                } else {
                    strA0J = 2ZT.A0J(r66, 0Ll.A00(resourcesA08, Integer.valueOf(i2), 1000, false, true, false), z2 ? 2132018670 : 2132018674);
                }
            }
            arrayListA0z2.add(new C3489Ltt(null, null, ANS.A0P(r11, jA07), r12, null, r14, mgy, MGV.A05, C4035M9g.A00(jA07), strA0J, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        arrayListA0z.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final java.util.Map A01(List list) throws 0S4 {
        1Rt r0;
        boolean z;
        csz.A0n(list);
        ArrayList arrayListA0T = Dhq.A0T(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            MYH myh = (MYH) obj;
            if (myh instanceof M4P) {
                z = ((M4P) myh).A0D;
            } else {
                if (myh instanceof M4N) {
                    z = ((M4N) myh).A06;
                } else {
                    r0 = 1Rt.A02;
                }
                18l.A1P(myh.A00, 2H1.A02(r0), arrayListA0T);
                i = i2;
            }
            20X r1 = 1Rt.A02;
            1S9 r2 = Fv6.A0u(10);
            r0 = z ? 2H1.A0T(r1, r2) : 2H1.A0O(r1, r2);
            18l.A1P(myh.A00, 2H1.A02(r0), arrayListA0T);
            i = i2;
        }
        return 4NS.A0E(arrayListA0T);
    }
}
