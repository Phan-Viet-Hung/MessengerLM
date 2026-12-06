package X;

import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3446LtC extends 1NX {
    public static final Integer A0A = 0Rv.A08;
    public 1Rt A00;
    public Hq8 A01;
    public N5H A02;
    public C4812Mc4 A03;
    public C5124MhO A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public fum A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:29:0x0141  */
    /* JADX WARN: Code duplicated, block: B:31:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x02e0 A[PHI: r63
      0x02e0: PHI (r63v3 boolean) = (r63v0 boolean), (r63v4 boolean) binds: [B:30:0x0143, B:28:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r93) throws 0S4 {
        int iA06;
        int iA07;
        MP7 mp7;
        boolean z;
        boolean z2;
        boolean z3;
        csz.A0q(r93, 0);
        List listA07 = C5337Mmh.A07(C5337Mmh.A06(this.A02.A03), this.A05);
        r93.A09(-300063331, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(148);
            Object[] objArr = 1OA.A00;
            2Vu r35 = ANR.A0U(r93, c6564NMmA05, objArr);
            r93.A09(-300063330, 0);
            2Vu r36 = C6564NMm.A02(r93, objArr, 146);
            r93.A09(-300063329, 0);
            2Vu r10 = C6564NMm.A02(r93, objArr, 147);
            r93.A09(-300063328, 0);
            2Vu r79 = C6564NMm.A02(r93, objArr, 145);
            r93.A09(-300063327, 0);
            2Vu r75 = C6564NMm.A03(r93, objArr, 144);
            r93.A09(-300063326, 0);
            62i r37 = AbstractC1601L6u.A0b(r93);
            boolean zA03 = AbstractC5253Mkf.A03(r93);
            boolean zA0P = AbstractC5346Mmq.A0P(r93, MGU.A0I);
            if (zA0P) {
                iA06 = AbstractC5346Mmq.A06(r93, MGY.A06, null);
                int iA08 = AbstractC5346Mmq.A06(r93, MGY.A12, null);
                iA07 = AbstractC5346Mmq.A06(r93, MGY.A15, null);
                mp7 = new MP7();
                mp7.A00 = iA08;
                mp7.A01 = iA06;
            } else {
                iA06 = AbstractC5346Mmq.A06(r93, MGY.A3K, null);
                iA07 = AbstractC5346Mmq.A06(r93, MGY.A2d, null);
                mp7 = new MP7();
                mp7.A00 = iA06;
                mp7.A01 = iA07;
            }
            mp7.A02 = iA07;
            mp7.A03 = iA06;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            1PS r15 = r93.A0D;
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(r15.A0B);
            float f = displayMetricsA0D.widthPixels / displayMetricsA0D.density;
            float fA02 = AbstractC5346Mmq.A02(r93, MGW.A0P);
            if (fA02 <= 0.0f) {
                fA02 = (f - 14.0f) - 79.0f;
            }
            double dFzs = r93.Fzs(2J6.A0V());
            r93.A09(-300063325, 0);
            fum fumVarA12 = Fv3.A12(r93, NPT.A01(37));
            1Rt r82 = 2QR.A07(this.A00, L8U.A00(r10, r93, this, listA07, 51), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            20X r24 = 1Rt.A02;
            1Rt r72 = 2QL.A0Q(2H1.A02(r24), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            LinkedHashMap linkedHashMapA05 = C5337Mmh.A05((java.util.Map) r10.getValue());
            Hq8 hq8 = this.A01;
            C5124MhO c5124MhO = this.A04;
            String str = c5124MhO.A00;
            boolean z4 = c5124MhO.A02;
            int i = mp7.A00;
            int i2 = mp7.A01;
            int i3 = mp7.A02;
            int i4 = mp7.A03;
            Integer num = (Integer) r35.getValue();
            Integer num2 = (Integer) r35.getValue();
            C4812Mc4 c4812Mc4 = this.A03;
            if (c4812Mc4 == null || c4812Mc4.A01 != 1) {
                z = false;
                if (c4812Mc4 == null) {
                    z2 = false;
                    z3 = false;
                } else {
                    z2 = c4812Mc4.A03;
                    z3 = c4812Mc4.A05;
                }
            } else {
                z = true;
                if (this.A09 == null) {
                    z = false;
                    if (c4812Mc4 == null) {
                        z2 = false;
                        z3 = false;
                    } else {
                        z2 = c4812Mc4.A03;
                        z3 = c4812Mc4.A05;
                    }
                } else {
                    z2 = c4812Mc4.A03;
                    z3 = c4812Mc4.A05;
                }
            }
            arrayListA0z2.add(new C3691LxB(null, hq8, null, null, num2, num, Integer.valueOf(i3), Integer.valueOf(i4), str, listA07, linkedHashMapA05, C6564NMm.A05(143), null, this.A06, C6615NOm.A04(r93, this, 124), new NPB(r93, r35, r36, r37, this, listA07, dFzs, 0), i, i2, 8388661, 0, 32, 8, zA03, true, z, zA0P, z2, z3, true, z4));
            if (this.A04.A01 && !listA07.isEmpty()) {
                NCW ncw = new NCW(fumVarA12);
                java.util.Map map = (java.util.Map) r10.getValue();
                1Rt r1 = 2H1.A02(2QL.A08(2QL.A06(r24), 1S9.A05(18.0f)));
                MGW mgw = MGW.A0O;
                1Rt r62 = 20Y.A0c(Fv6.A0X(Fv6.A0J(r1, AbstractC5346Mmq.A02(r93, mgw) + 8.0f), 2J6.A0O()), false);
                2JR r67 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                8ej r28 = AbstractC1603L6w.A0R(r93, 1S9.A05(8.0f), Double.doubleToRawLongBits(10.0d));
                WFb wFb = new WFb();
                2As r32 = 2As.A03;
                C6644NPp c6644NPp = new C6644NPp(2, listA07, r93, r36, this, r35);
                long jA07 = ANS.A07();
                04s r2 = r15.A03.A01;
                XTE xte = r2.A06;
                boolean z5 = r2.A0O;
                boolean z6 = r2.A0g;
                Integer num3 = 0Rv.A00;
                8ek r3 = Fv3.A0b(r15);
                int i5 = 0;
                for (Object obj : listA07) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4843Mca c4843Mca = (C4843Mca) obj;
                    String str2 = c4843Mca.A0B;
                    Object obj2 = str2 != null ? map.get(str2) : null;
                    int iA09 = AbstractC5346Mmq.A06(r3, MGY.A0N, null);
                    float fA03 = AbstractC5346Mmq.A02(r3, mgw);
                    float fA00 = AbstractC5346Mmq.A00(r3, MGT.A0B);
                    1Rt r4 = 20Y.A0K(2H1.A0m(AbstractC1603L6w.A0H(20Y.A0G(r24, iA09), fA02, fA03), Fv7.A0w(AbstractC5346Mmq.A03(r3, MGX.A0J)), Fv7.A0w(AbstractC5346Mmq.A03(r3, MGX.A0M))), 2J6.A0a());
                    String strA0I = c4843Mca.A0E;
                    if (strA0I == null) {
                        strA0I = 2ZT.A0I(r3, 2132029549);
                    }
                    1Rt r39 = 2Jv.A07(r4, strA0I);
                    long jA03 = Fv3.A03(fA00);
                    if (!c4843Mca.A0J) {
                        r39 = C6605NOc.A00(Fv3.A0U(r39), c4843Mca, this, r3, 18);
                    }
                    8ek.A02(new C3322LrC(r39, null, new NMU(15, r75, r3, obj2, c4843Mca, r79, this), jA03), r3, Integer.valueOf(i5));
                    i5 = i6;
                }
                arrayListA0z3.add(new 8er((6C6) null, r28, (5yA) null, (9S6) null, (2Cj) null, r24, (2rI) null, ncw, 9Pv.A04(wFb, r15, xte, r32, Integer.MAX_VALUE, AbstractC1601L6u.A03(r15, 1, jA07), z5, z6), r3.A01, r37, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, true, (Integer) null, 2, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, c6644NPp, (1X4) null, true, true, true, true, false));
                arrayListA0z2.add(new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r67, (5tT) null, (String) null, arrayListA0z3, false));
            }
            arrayListA0z.add(new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r82, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r93.A07();
            throw th;
        }
    }
}
