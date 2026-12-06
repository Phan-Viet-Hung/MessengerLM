package X;

import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lus, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3549Lus extends 1NX {
    public static final Set A08 = AbstractC1605L6y.A07();
    public final Function0 A00;
    public final 1Rt A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C3549Lus(1Rt r1, String str, String str2, String str3, Function0 function0, boolean z, boolean z2, boolean z3) {
        csz.A0f(function0);
        this.A03 = str;
        this.A04 = str2;
        this.A00 = function0;
        this.A07 = z;
        this.A06 = z2;
        this.A05 = z3;
        this.A02 = str3;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r43) {
        MGY mgy;
        MGY mgy2;
        2JV r0;
        csz.A0q(r43, 0);
        boolean z = this.A05;
        float fA00 = AbstractC5346Mmq.A00(r43, z ? MGT.A0V : MGT.A0T);
        r43.A09(1000795656, 0);
        try {
            AU3 au3A00 = NMA.A00(r43, new Object[]{Float.valueOf(fA00)}, fA00, 15);
            if (z) {
                mgy = MGY.A0N;
            } else {
                mgy = (this.A07 && this.A06) ? MGY.A02 : MGY.A07;
            }
            boolean z2 = this.A06;
            if (z2) {
                mgy2 = (!this.A07 || z) ? MGY.A2d : MGY.A06;
            } else {
                mgy2 = MGY.A1M;
            }
            float fA02 = AbstractC5346Mmq.A02(r43, z ? MGW.A1K : MGW.A08);
            float fA01 = AbstractC1600L6t.A00(AbstractC5346Mmq.A02(r43, MGW.A1a), fA02);
            if (fA01 < 0.0f) {
                fA01 = 0.0f;
            }
            2JS r36 = 2JS.A04;
            2JR r37 = 2JR.A03;
            1Rt r7 = 1Rt.A02;
            if (!z) {
                r7 = 2H1.A02(r7);
            }
            1Rt r1 = 2H1.A0m(AbstractC1601L6u.A0T(r7, fA02), AbstractC5346Mmq.A0K(r43, z ? MGX.A1d : MGX.A1c), AbstractC5346Mmq.A0K(r43, MGX.A1g));
            String str = this.A04;
            1Rt r6 = 20Y.A0L(AbstractC5346Mmq.A0H(r43, r1, mgy, str), au3A00);
            if (z) {
                r6 = 2QL.A0F(r6, Fv7.A0w(fA00), AbstractC5346Mmq.A06(r43, MGY.A1N, str), 9221401712017801217L);
            }
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new C3489Ltt(null, null, 2Jv.A03(r7), 1QN.A01, null, 1RT.A03, mgy2, z ? MGV.A15 : MGV.A12, GqK.A00, this.A03, null, null, null, null, str, 0, 0, 0, false, false, false, false));
            2JV r8 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
            1Rt r2 = r7;
            if (!z) {
                r2 = 2H1.A02(r7);
            }
            1Rt r9 = 20Y.A0N(20Y.A0e(2Jv.A07(Fv3.A0U(r2), this.A02), z2), Fv7.A0w(fA01));
            1Rt r3 = this.A01;
            if (!z) {
                r3 = 2H1.A02(r3);
            }
            ArrayList arrayListA0z2 = 001.A0z();
            if (z2) {
                Y8I y8iA00 = AbstractC4961MeV.A00(r43);
                C6612NOj c6612NOjA03 = C6612NOj.A03(this, 150);
                L7C l7c = new L7C(13);
                r0 = AbstractC1600L6t.A0c(r8, 1Th.A00(r7, r9, new C5921Mxi(l7c), new Object[]{l7c}, C1655L8w.A01(7)), y8iA00, c6612NOjA03, null);
            } else {
                r0 = new 2JV(20Y.A0B(r9), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r8), false);
            }
            arrayListA0z2.add(r0);
            return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r36, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
