package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lk6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2882Lk6 extends 1NX {
    public int A00;
    public C5127MhR A01;
    public Function1 A02;
    public fum A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r51) throws 0Up {
        csz.A0q(r51, 0);
        r51.A09(584703101, 0);
        try {
            C5110MhA c5110MhA = (C5110MhA) C6556NMe.A00(r51, this, new Object[]{Integer.valueOf(this.A00), this.A01.A03}, 106);
            r51.A07();
            2JR r34 = 2JR.A05;
            20X r4 = 1Rt.A02;
            1Rt r39 = 2H1.A02(r4);
            ArrayList arrayListA0z = 001.A0z();
            if (this.A02 != null) {
                2JR r19 = 2JR.A03;
                2JS r27 = 2JS.A04;
                1Rt r23 = 2H1.A0l(r4, Fv5.A0m(), Fv5.A0l());
                ArrayList arrayListA0z2 = 001.A0z();
                String strA0I = 2ZT.A0I(r51, 2132029367);
                C6556NMe c6556NMeA02 = C6556NMe.A02(this, 105);
                MGY mgy = MGY.A2X;
                MGV mgv = MGV.A03;
                MGY mgy2 = MGY.A2m;
                long jA07 = ANS.A07();
                long jA0d = 2J6.A0d(2);
                1Rt r11 = 2H1.A09(r4, 2J6.A0K());
                MGY mgy3 = MGY.A0E;
                C3466LtW c3466LtW = new C3466LtW();
                c3466LtW.A09 = strA0I;
                c3466LtW.A0B = null;
                c3466LtW.A0A = c6556NMeA02;
                c3466LtW.A07 = mgy;
                c3466LtW.A08 = mgv;
                c3466LtW.A05 = mgy2;
                c3466LtW.A06 = mgy3;
                c3466LtW.A00 = jA07;
                c3466LtW.A02 = jA0d;
                c3466LtW.A01 = jA0d;
                c3466LtW.A04 = r19;
                c3466LtW.A03 = r11;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3466LtW);
                arrayListA0z.add(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, r27, (2JS) null, r19, (5tT) null, (String) null, arrayListA0z2, false));
            }
            2JS r32 = 2JS.A06;
            1Rt r8 = 2QL.A06(Fv5.A0U(r4, 100));
            long jA0M = 2J6.A0M();
            1Rt r28 = 2QL.A0I(r8, 1S9.A06(jA0M), 1S9.A06(jA0M));
            ArrayList arrayListA0z3 = 001.A0z();
            1Pz r0 = c5110MhA.A00;
            String str = c5110MhA.A01;
            C6570NMs c6570NMsA00 = C6570NMs.A00(c5110MhA, this, 45);
            7HS r42 = 7HS.A1x;
            int iA06 = AbstractC5346Mmq.A06(r51, MGY.A2t, null);
            int iA04 = AbstractC5346Mmq.A04(r51, MEJ.ForceLightMode, MGY.A2W);
            Gad gad = new Gad(20Y.A0R(Fv8.A0S(r4, 28), str), r42, Integer.valueOf(iA06), Integer.valueOf(iA04), 2ZT.A0I(r51, 2132029405), C6613NOk.A04(c6570NMsA00, 38), 40, 1, true);
            ((1Jx) gad).mHandle = r0;
            arrayListA0z3.add(gad);
            arrayListA0z.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, r32, (2JS) null, r34, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r34, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
