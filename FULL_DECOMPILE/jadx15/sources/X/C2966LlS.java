package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2966LlS extends 1NX {
    public 1Rt A00;
    public Mm8 A01;
    public C6143N3r A02;
    public Integer A03;
    public Function1 A04;

    public 1Jx render(2Gk r61) {
        String strA0I;
        boolean z;
        csz.A0q(r61, 0);
        r61.A09(1337239270, 0);
        try {
            2Vu r8 = C6564NMm.A01(r61, 37);
            boolean zA1W = 001.A1W(this.A03, 0Rv.A01);
            r61.A09(1337239271, 0);
            2np r9 = C6564NMm.A00(r61, 36);
            r61.A09(1337239272, 0);
            2np r14 = C6564NMm.A00(r61, 35);
            r61.A09(1337239273, 0);
            Unit unit = Unit.INSTANCE;
            2Vw.A00(r61, L7M.A00(r14, this, r61, r9, 45), new Object[]{unit});
            r61.A07();
            r61.A09(1337239274, 0);
            2Vw.A00(r61, C6570NMs.A00(r61, this, 99), new Object[]{unit});
            r61.A07();
            C6143N3r c6143N3r = this.A02;
            NRP nrp = c6143N3r.A00;
            NRS nrs = c6143N3r.A01;
            boolean z2 = nrs instanceof N40;
            Boolean bool = (Boolean) r8.getValue();
            boolean zBooleanValue = bool.booleanValue();
            r61.A09(1337239275, 0);
            C6570NMs.A01(r61, nrp, this, new Object[]{nrp, nrs, Boolean.valueOf(z2), this.A04, bool}, 100);
            r61.A07();
            r61.A09(1337239276, 0);
            2Vw.A00(r61, new FwG(r8, 28, zBooleanValue), new Object[]{unit});
            20X r1 = Fv3.A0R(r61);
            1Rt r15 = 2QL.A06(2QL.A07(2H1.A08(r1, 100.0f), 1.0f));
            1Rt r50 = 2H1.A0U(Fv5.A0Q(this.A00, 100.0f), Fv5.A0n());
            2JS r54 = 2JS.A04;
            2JR r55 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            if (zA1W) {
                arrayListA0z.add(new 2JV(2QL.A0Q(r1, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            1Rt r19 = AbstractC1604L6x.A0I(Fv6.A0W(r1, 2J6.A0B()), 85.0f, 1.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r6 = AbstractC1601L6u.A0R(new G2i(Fv4.A01(r61, Integer.MAX_VALUE)), AbstractC1604L6x.A0I(r1, 100.0f, 1.0f));
            csz.A0n(r14);
            csz.A0o(r9);
            C3645LwR c3645LwR = new C3645LwR();
            c3645LwR.A00 = r14;
            c3645LwR.A01 = r9;
            c3645LwR.A02 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3645LwR);
            AbstractC1604L6x.A0u(r15, arrayListA0z2, new ctk(nrp, r61, 66));
            2JS r20 = null;
            arrayListA0z.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (zA1W) {
                arrayListA0z.add(new 2JV(2QL.A0Q(r1, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            boolean z3 = nrp instanceof C6126N3a;
            if (z3) {
                1Rt r40 = 2H1.A0F(r1, Fv5.A0o());
                ArrayList arrayListA0z3 = 001.A0z();
                String strA0I2 = 2ZT.A0I(r61, 2132028341);
                1QN r21 = 1QN.A01;
                MGY mgy = MGY.A2d;
                MGV mgv = MGV.A0b;
                1Rt r22 = 2Jv.A0A(r1, true);
                long jA08 = 2J6.A08();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
                1RT r23 = 1RT.A03;
                arrayListA0z3.add(new C3489Ltt(null, null, r22, r21, null, r23, mgy, mgv, c4035M9gA00, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                r20 = null;
                arrayListA0z3.add(new C3489Ltt(null, null, null, r21, null, r23, MGY.A2p, MGV.A02, C4035M9g.A00(jA08), 2ZT.A0I(r61, 2132028340), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z.add(new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            if (!zA1W) {
                arrayListA0z.add(new 2JV(2QL.A0Q(2H1.A08(r1, 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, r20, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            if (!z3) {
                if (nrp instanceof C6127N3b) {
                    strA0I = 2ZT.A0I(r61, 2132028346);
                    z = false;
                }
                return new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z, false);
            }
            strA0I = 2ZT.A0I(r61, 2132028347);
            z = true;
            arrayListA0z.add(new C3352Lrg(2H1.A0V(r1, Fv5.A0t()), strA0I, C6570NMs.A00(r14, this, 96), null, 18l.A1Z(z)));
            return new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
