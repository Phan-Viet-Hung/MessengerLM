package X;

import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2953LlF extends 1NX {
    public 1Jx A00;
    public String A01;
    public String A02;
    public Locale A03;
    public Function1 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r35) throws 0Up {
        csz.A0q(r35, 0);
        boolean z = false;
        r35.A09(-630475596, 0);
        try {
            2Vu r14 = Fv5.A0H(r35, L7G.A03(this, 97));
            r35.A09(-630475595, 0);
            2np r5 = Fv3.A0Q(r35, L7G.A03(this, 98));
            r35.A09(-630475594, 0);
            2Vw.A00(r35, C6571NMt.A02(r5, r14, this, 73), new Object[]{false});
            r35.A07();
            r35.A09(-630475593, 0);
            int iA00 = AbstractC5293Mln.A00(r35, MCS.ICON_PRIMARY);
            Uvi.A04(this.A03);
            String strA12 = this.A01;
            if (strA12 != null) {
                int iA0V = QJX.A0V(strA12, "[LLM Review]", 0, false);
                if (iA0V >= 0) {
                    strA12 = 4HW.A12(strA12.substring(0, iA0V));
                }
            } else {
                strA12 = null;
            }
            if (strA12 == null || QJX.A19(strA12)) {
                strA12 = null;
            }
            String strA0J = "KALSHI".equals(this.A02) ? 2ZT.A0J(r35, 2ZT.A0I(r35, 2132019130), 2132019129) : null;
            if (strA12 != null || this.A00 != null) {
                z = true;
            } else if (strA0J == null) {
                return null;
            }
            2JS r22 = 2JS.A04;
            20X r0 = 1Rt.A02;
            1Rt r17 = 2H1.A0C(r0, 2J6.A0D());
            ArrayList arrayListA0z = 001.A0z();
            Float fA0d = 7Bs.A0d();
            1Rt r24 = 2QL.A0Q(r0, (1S9) null, fA0d, fA0d, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r35, 2132019131);
            C2693Lh3 c2693Lh3 = new C2693Lh3();
            c2693Lh3.A01 = strA0I;
            c2693Lh3.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2693Lh3);
            if (strA0J != null) {
                arrayListA0z2.add(AbstractC5293Mln.A03(ANS.A0P(r0, 2J6.A07()), MCS.TEXT_TERTIARY, strA0J, 0Rv.A1P));
            }
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (z) {
                arrayListA0z.add(C5136Mhb.A00(4HX.A1X(r14) ? MWB.A01 : MWB.A02, 0Rv.A01, iA00, 2J6.A0J()));
            }
            1Jx r8 = new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            long jA0E = 2J6.A0E();
            1Rt r21 = Fv6.A0O(r0, jA0E);
            ArrayList arrayListA0z3 = 001.A0z();
            if (z) {
                EnumC4211MGe enumC4211MGe = 4HX.A1X(r14) ? EnumC4211MGe.A08 : EnumC4211MGe.A0D;
                r8 = AbstractC4938Me8.A00(r8, r35, null, C5288MlZ.A00(enumC4211MGe, 0Rv.A00, C5288MlZ.A01(enumC4211MGe)), C4985Meu.A00, 0Rv.A01, 2ZT.A0I(r35, 4HX.A1X(r14) ? 2132019087 : 2132019088), C6615NOm.A04(r14, this, 23), 2J6.A07(), false);
            }
            arrayListA0z3.add(r8);
            if (4HX.A1X(r14)) {
                if (strA12 != null) {
                    arrayListA0z3.add(AbstractC5293Mln.A04(ANS.A0P(r0, jA0E), strA12, 0Rv.A0Y));
                }
                1Jx r2 = this.A00;
                if (r2 != null) {
                    arrayListA0z3.add(new 2IP(ANS.A0P(r0, jA0E), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r2), false));
                }
            }
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
