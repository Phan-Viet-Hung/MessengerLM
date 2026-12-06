package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3476Ltg extends 1NX {
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public long A04;
    public 1Rt A05;
    public Float A06;
    public Function0 A07;
    public Function1 A08;
    public fum A09;
    public fum A0A;
    public Yod A0B;
    public boolean A0C;
    public boolean A0D;

    public static final float A03(2Vu r0) {
        return AbstractC1602L6v.A0z(r0).floatValue();
    }

    public 1Jx render(2Gk r80) {
        csz.A0q(r80, 0);
        r80.A09(681299960, 0);
        try {
            long j = this.A03;
            float fA01 = Fv8.A01(r80, C6570NMs.A00(r80, this, 128), new Object[]{1S9.A06(j)});
            r80.A09(681299961, 0);
            int iA03 = Fv8.A03(r80, C6563NMl.A03(r80, 6), new Object[0]);
            float fA00 = Fv3.A00(r80, 2J6.A0D());
            r80.A09(681299962, 0);
            float fA02 = Fv8.A01(r80, new C6522NKw(this, fA00, iA03, 7), new Object[0]);
            long jA0H = 2J6.A0H();
            r80.A09(681299963, 0);
            float fA03 = Fv8.A01(r80, new C6515NKp(r80, jA0H, 6), new Object[0]);
            r80.A09(681299964, 0);
            float fA04 = Fv8.A01(r80, new C6519NKt(iA03, fA00, fA03, fA02), new Object[0]);
            r80.A09(681299965, 0);
            long jA07 = AbstractC1604L6x.A07(r80, new NMA(fA04, 7), new Object[0]);
            r80.A09(681299966, 0);
            long jA08 = AbstractC1604L6x.A07(r80, new C6552NMa(this, fA02, 16), new Object[0]);
            r80.A09(681299967, 0);
            int iA04 = Fv8.A03(r80, new NMH(10, jA08, r80, this), new Object[0]);
            r80.A09(681299968, 0);
            H2J h2j = (H2J) C6564NMm.A04(r80, new Object[0], 74);
            r80.A07();
            r80.A09(681299969, 0);
            C6564NMm c6564NMmA05 = C6564NMm.A05(77);
            Object[] objArr = 1OA.A00;
            2Vu r50 = Fv5.A0I(r80, c6564NMmA05, objArr);
            r80.A09(-354537641, 0);
            2Vu r15 = C6564NMm.A02(r80, objArr, 75);
            r80.A09(-354537640, 0);
            2Vu r10 = C6564NMm.A03(r80, objArr, 76);
            r80.A09(-354537639, 0);
            2Vu r29 = ANR.A0U(r80, new NMA(fA01, 8), objArr);
            r80.A09(-354537638, 0);
            2Vu r30 = ANR.A0U(r80, new NMA(fA02, 9), objArr);
            r80.A09(-354537637, 0);
            2Vu r27 = ANR.A0U(r80, new NLQ(r80, r30, r50, r29, this, fA01, jA08), new Object[]{this.A06});
            r80.A09(-354537636, 0);
            Function1 function1A02 = C6612NOj.A02(r80, r15, 17);
            r80.A09(-354537635, 0);
            Function1 function1A03 = C6612NOj.A02(r80, r10, 18);
            r80.A09(-354537634, 0);
            Function1 function1A0r = Fv4.A0r(r80, new C6583NNg(r29, r50, this, fA03, fA00, fA01, iA04, 0));
            r80.A09(-354537633, 0);
            Function1 function1A0r2 = Fv4.A0r(r80, new C6583NNg(r30, r50, this, fA03, fA00, fA01, iA04, 1));
            r80.A09(-354537632, 0);
            Function1 function1A0r3 = Fv4.A0r(r80, new NOV(r50, r27, this, fA03, fA00, iA04, 1));
            r80.A09(-354537610, 0);
            Function3 function3A03 = 2Vi.A03(r80, new Q4h(iA04, 2, r50, r29, this, r30));
            r80.A07();
            r80.A09(-354537609, 0);
            C5740Mum c5740Mum = (C5740Mum) C6563NMl.A00(r80, r15, new Object[0], 7);
            r80.A07();
            1Rt r0 = this.A05;
            2Zs r6 = 2Zs.A03;
            1Rt r54 = Fv4.A0V(2QL.A0S(r0, r6), r80, 2132029513);
            2JS r59 = 2JS.A04;
            2JR r60 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            int iFzs = r80.Fzs(2J6.A0E());
            20X r17 = 1Rt.A02;
            1Rt r7 = 2H1.A0J(Fv7.A0W(r17), AbstractC1600L6t.A0Z((int) fA00));
            boolean z = this.A0C;
            arrayListA0z.add(AP1.A00(r80, 2QL.A0S(20Y.A0a(r7, C6607NOe.A02(12), !z), r6), h2j, c5740Mum, new NO3(r80, r15, r27, r10, r29, r30, this, function1A03, function1A0r3, fA01, fA00, jA0H, jA07, jA08), function3A03, 1, iFzs, AbstractC1600L6t.A0D(), false, false, true));
            7HS r63 = this.A0D ? 7HS.A1a : 7HS.A1g;
            MGY mgy = MGY.A3q;
            arrayListA0z.add(new Gad(2QL.A09(2QL.A06(2QL.A05(2H1.A0E(r17, 2J6.A0J()))), 1S9.A06(2J6.A0F())), r63, (Integer) null, Integer.valueOf(AbstractC5346Mmq.A06(r80, mgy, null)), "Toggle play/pause", C6612NOj.A03(this, 16), 12, 1, z));
            1Rt r31 = 2QL.A06(2H1.A00(2H1.A08(r17, 75.0f)));
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r80, 2132029515);
            1Rt r9 = 20Y.A0a(20Y.A0Y(2QL.A09(2QL.A06(2H1.A0E(2H1.A00(r17), j)), Fv4.A0d((int) AbstractC1602L6v.A0z(r29).floatValue())), C6615NOm.A04(r15, function1A02, 84), z), new Hjp(r30, function1A02, function1A0r, fA00, fA03, fA01), z);
            MGY mgy2 = MGY.A3r;
            long jA09 = ANS.A07();
            C3058Lmw c3058Lmw = new C3058Lmw();
            c3058Lmw.A03 = mgy;
            c3058Lmw.A04 = mgy2;
            c3058Lmw.A00 = j;
            c3058Lmw.A01 = jA09;
            c3058Lmw.A06 = z;
            c3058Lmw.A05 = strA0I;
            c3058Lmw.A02 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3058Lmw);
            String strA0I2 = 2ZT.A0I(r80, 2132029514);
            1Rt r11 = 20Y.A0a(20Y.A0Y(2QL.A09(2QL.A06(2H1.A0E(2H1.A00(r17), j)), ANT.A0U((int) AbstractC1602L6v.A0z(r30).floatValue())), C6615NOm.A04(r15, function1A02, 85), z), new NNT(r29, function1A02, function1A0r2, fA00, fA03, fA01, fA02), z);
            C3058Lmw c3058Lmw2 = new C3058Lmw();
            c3058Lmw2.A03 = mgy;
            c3058Lmw2.A04 = mgy2;
            c3058Lmw2.A00 = jA09;
            c3058Lmw2.A01 = j;
            c3058Lmw2.A06 = z;
            c3058Lmw2.A05 = strA0I2;
            c3058Lmw2.A02 = r11;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3058Lmw2);
            1Rt r8 = 2H1.A00(r17);
            C5073MgV c5073MgV = new C5073MgV(1S9.A06(this.A02), AbstractC5346Mmq.A0N(r80, mgy, null));
            1PS r3 = r80.A0D;
            9BM r5 = 1Oi.A01(r3);
            c5073MgV.A00(r5, r3.A0E, 2J8.A0A);
            1Rt r12 = 2QL.A06(2QL.A00(r5.A01(), r8));
            csz.A0f(r80);
            int iA06 = AbstractC5346Mmq.A06(r80, MGY.A3i, null);
            if (!z) {
                r12 = 20Y.A0H(r12, iA06);
            }
            arrayListA0z2.add(new 2JV(2QL.A09(Fv3.A0W(r12, (int) ((AbstractC1602L6v.A0z(r30).floatValue() - AbstractC1602L6v.A0z(r29).floatValue()) - fA01)), Fv4.A0d((int) (Fv3.A00(r80, j) + AbstractC1602L6v.A0z(r29).floatValue()))), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r59, r60, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r80.A07();
            throw th;
        }
    }
}
