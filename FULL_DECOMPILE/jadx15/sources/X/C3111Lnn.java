package X;

import android.animation.ValueAnimator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lnn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3111Lnn extends 1NX {
    public int A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;
    public C4853Mck A03;
    public Function0 A04;
    public C5309Mm7 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0181  */
    /* JADX WARN: Code duplicated, block: B:50:0x018b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0248  */
    /* JADX WARN: Code duplicated, block: B:57:0x0253  */
    /* JADX WARN: Code duplicated, block: B:59:0x026f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0273  */
    /* JADX WARN: Code duplicated, block: B:61:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c2  */
    public 1Jx render(2Gk r60) {
        int iA06;
        boolean z;
        long jA00;
        boolean z2;
        int iA07;
        String strA00;
        int i;
        20X r10;
        ArrayList arrayListA0z;
        2JV r4;
        float fA00;
        1Rt r15;
        7HS r6;
        csz.A0q(r60, 0);
        C6403NEb c6403NEb = this.A02;
        String str = c6403NEb.A0S;
        int iA08 = AbstractC5346Mmq.A06(r60, MGY.A0N, str);
        MGY mgy = MGY.A1y;
        int iA09 = AbstractC5346Mmq.A06(r60, mgy, str);
        boolean z3 = this.A07;
        if (z3) {
            mgy = this.A06 ? MGY.A12 : MGY.A15;
        } else if (!this.A08) {
            mgy = MGY.A2d;
        }
        if (z3 || this.A08) {
            iA06 = AbstractC5346Mmq.A06(r60, mgy, str);
            if (z3) {
                iA08 = AbstractC5346Mmq.A06(r60, this.A06 ? MGY.A1w : MGY.A1v, str);
            }
            Integer num = 0Rv.A01;
            csz.A0n(r60);
            jA00 = 1MO.A00((int) AbstractC5253Mkf.A01(r60).Ajq(num));
            if (z) {
                r60.A09(201155271, 0);
                long j = ((long) iA08) & 4294967295L;
                try {
                    C5013MfM c5013MfM = Yh4.A00;
                    Yh4 yh4 = C5013MfM.A02;
                    z2 = true;
                    4tk r1 = ei0.A00(r60, new Xz7(yh4, jA00, 0L), j);
                    r60.A07();
                    iA08 = (int) ((e8Z) r1.getValue()).A00;
                    r60.A09(201155272, 0);
                    4tk r2 = ei0.A00(r60, new Xz7(yh4, jA00, 0L), ((long) iA06) & 4294967295L);
                    r60.A07();
                    iA06 = (int) ((e8Z) r2.getValue()).A00;
                } catch (Throwable th) {
                    r60.A07();
                    throw th;
                }
            } else {
                z2 = true;
            }
            iA07 = AbstractC5346Mmq.A06(r60, mgy, str);
            if (z) {
                r60.A09(201155273, 0);
                4tk r3 = ei0.A00(r60, AbstractC1602L6v.A0f(jA00), ((long) iA07) & 4294967295L);
                r60.A07();
                iA07 = (int) ((e8Z) r3.getValue()).A00;
            }
            float fA01 = AbstractC5346Mmq.A00(r60, MGT.A0U);
            r60.A09(201155274, 0);
            AU3 au3A00 = NMA.A00(r60, new Object[]{Float.valueOf(fA01)}, fA01, 17);
            strA00 = AbstractC5201Mjd.A00(this.A00);
            if (!z3) {
                i = 2132038726;
            } else if (this.A06) {
                i = 2132038727;
                if (this.A08) {
                    i = 2132038755;
                }
            } else {
                i = 2132038728;
            }
            C4853Mck c4853Mck = this.A03;
            String strA0y = Fv5.A0y(r60, strA00, AbstractC5201Mjd.A01(c4853Mck), i);
            2JS r19 = 2JS.A0C;
            r10 = 1Rt.A02;
            1Rt r7 = 2H1.A02(r10);
            MGW mgw = MGW.A1W;
            1Rt r45 = 2Jv.A01(2QL.A0F(20Y.A0G(20Y.A0L(2H1.A0C(r7, AbstractC5346Mmq.A08(r60, mgw)), au3A00), iA08), Fv7.A0w(fA01), iA06, 9221401712017801217L));
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r51 = 2JS.A04;
            2JR r52 = 2JR.A03;
            1Rt r8 = 2QL.A0R(2QL.A0Q(AbstractC5346Mmq.A0I(r60, r10, MGW.A1V), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), r19);
            MGY mgy2 = MGY.A2d;
            1Rt r47 = 20Y.A0G(r8, 1xk.A03(AbstractC5346Mmq.A01(r60, MCQ.QuizLetterStripOverlay), iA08, AbstractC5346Mmq.A06(r60, mgy2, str)));
            arrayListA0z = 001.A0z();
            if (z3) {
                long jA08 = AbstractC5346Mmq.A08(r60, MGW.A1Y);
                if (this.A06) {
                    r6 = 7HS.A0t;
                } else {
                    r6 = 7HS.A15;
                }
                AbstractC1601L6u.A1R(Fv4.A0S(r10, jA08), r6, AbstractC5346Mmq.A0N(r60, mgy, str), arrayListA0z);
            } else {
                arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy, MGV.A17, GqK.A00, strA00, null, null, null, Integer.valueOf(iA07), str, 0, 0, 0, false, false, false, false));
            }
            Float fA0a = AbstractC1604L6x.A0a(new 2IP(r47, (1S9) null, (1S9) null, (2JS) null, r51, r52, (5tT) null, (String) null, arrayListA0z, false), arrayListA0z2);
            1Rt r23 = 2H1.A0t(2QL.A0Q(r10, (1S9) null, fA0a, fA0a, (Float) null), AbstractC5346Mmq.A0K(r60, MGX.A1g), 1S9.A06(AbstractC5346Mmq.A09(r60, MGX.A1d)), 1S9.A06(AbstractC5346Mmq.A09(r60, MGX.A1c)));
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3378Ls6(this.A01, c6403NEb, c4853Mck, mgy2, MGV.A13, this.A05));
            arrayListA0z2.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r52, (5tT) null, (String) null, arrayListA0z3, false));
            r4 = new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            1Rt r9 = 20Y.A0B(2Jv.A0B(2Jv.A07(2H1.A02(r10), strA0y), z2));
            fA00 = AbstractC1600L6t.A00(AbstractC5346Mmq.A02(r60, MGW.A1a), AbstractC5346Mmq.A02(r60, mgw));
            if (fA00 < 0.0f) {
                fA00 = 0.0f;
            }
            r15 = 20Y.A0N(r9, Fv7.A0w(fA00));
            if (z3) {
                return new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false);
            }
            return AbstractC1600L6t.A0c(r4, 20Y.A0g(Fv3.A0U(r15), this.A08), AbstractC4961MeV.A00(r60), C6612NOj.A03(this, 152), null);
        }
        iA06 = AbstractC5346Mmq.A06(r60, MGY.A1N, str);
        if (this.A08) {
            iA08 = 1xk.A03(AbstractC5346Mmq.A01(r60, MCQ.QuizSelectedOptionWash), iA08, iA09);
        }
        z = ValueAnimator.areAnimatorsEnabled();
        Integer num2 = 0Rv.A01;
        csz.A0n(r60);
        jA00 = 1MO.A00((int) AbstractC5253Mkf.A01(r60).Ajq(num2));
        if (z) {
            r60.A09(201155271, 0);
            long j2 = ((long) iA08) & 4294967295L;
            C5013MfM c5013MfM2 = Yh4.A00;
            Yh4 yh5 = C5013MfM.A02;
            z2 = true;
            4tk r5 = ei0.A00(r60, new Xz7(yh5, jA00, 0L), j2);
            r60.A07();
            iA08 = (int) ((e8Z) r5.getValue()).A00;
            r60.A09(201155272, 0);
            4tk r11 = ei0.A00(r60, new Xz7(yh5, jA00, 0L), ((long) iA06) & 4294967295L);
            r60.A07();
            iA06 = (int) ((e8Z) r11.getValue()).A00;
        } else {
            z2 = true;
        }
        iA07 = AbstractC5346Mmq.A06(r60, mgy, str);
        if (z) {
            r60.A09(201155273, 0);
            4tk r12 = ei0.A00(r60, AbstractC1602L6v.A0f(jA00), ((long) iA07) & 4294967295L);
            r60.A07();
            iA07 = (int) ((e8Z) r12.getValue()).A00;
        }
        float fA02 = AbstractC5346Mmq.A00(r60, MGT.A0U);
        r60.A09(201155274, 0);
        AU3 au3A01 = NMA.A00(r60, new Object[]{Float.valueOf(fA02)}, fA02, 17);
        strA00 = AbstractC5201Mjd.A00(this.A00);
        if (!z3) {
            i = 2132038726;
        } else if (this.A06) {
            i = 2132038727;
            if (this.A08) {
                i = 2132038755;
            }
        } else {
            i = 2132038728;
        }
        C4853Mck c4853Mck2 = this.A03;
        String strA0y2 = Fv5.A0y(r60, strA00, AbstractC5201Mjd.A01(c4853Mck2), i);
        2JS r110 = 2JS.A0C;
        r10 = 1Rt.A02;
        1Rt r13 = 2H1.A02(r10);
        MGW mgw2 = MGW.A1W;
        1Rt r46 = 2Jv.A01(2QL.A0F(20Y.A0G(20Y.A0L(2H1.A0C(r13, AbstractC5346Mmq.A08(r60, mgw2)), au3A01), iA08), Fv7.A0w(fA02), iA06, 9221401712017801217L));
        ArrayList arrayListA0z4 = 001.A0z();
        2JS r53 = 2JS.A04;
        2JR r54 = 2JR.A03;
        1Rt r14 = 2QL.A0R(2QL.A0Q(AbstractC5346Mmq.A0I(r60, r10, MGW.A1V), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), r110);
        MGY mgy3 = MGY.A2d;
        1Rt r48 = 20Y.A0G(r14, 1xk.A03(AbstractC5346Mmq.A01(r60, MCQ.QuizLetterStripOverlay), iA08, AbstractC5346Mmq.A06(r60, mgy3, str)));
        arrayListA0z = 001.A0z();
        if (z3) {
            long jA09 = AbstractC5346Mmq.A08(r60, MGW.A1Y);
            if (this.A06) {
                r6 = 7HS.A0t;
            } else {
                r6 = 7HS.A15;
            }
            AbstractC1601L6u.A1R(Fv4.A0S(r10, jA09), r6, AbstractC5346Mmq.A0N(r60, mgy, str), arrayListA0z);
        } else {
            arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy, MGV.A17, GqK.A00, strA00, null, null, null, Integer.valueOf(iA07), str, 0, 0, 0, false, false, false, false));
        }
        Float fA0a2 = AbstractC1604L6x.A0a(new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, r53, r54, (5tT) null, (String) null, arrayListA0z, false), arrayListA0z4);
        1Rt r24 = 2H1.A0t(2QL.A0Q(r10, (1S9) null, fA0a2, fA0a2, (Float) null), AbstractC5346Mmq.A0K(r60, MGX.A1g), 1S9.A06(AbstractC5346Mmq.A09(r60, MGX.A1d)), 1S9.A06(AbstractC5346Mmq.A09(r60, MGX.A1c)));
        ArrayList arrayListA0z5 = 001.A0z();
        arrayListA0z5.add(new C3378Ls6(this.A01, c6403NEb, c4853Mck2, mgy3, MGV.A13, this.A05));
        arrayListA0z4.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z5, false));
        r4 = new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r110, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
        1Rt r16 = 20Y.A0B(2Jv.A0B(2Jv.A07(2H1.A02(r10), strA0y2), z2));
        fA00 = AbstractC1600L6t.A00(AbstractC5346Mmq.A02(r60, MGW.A1a), AbstractC5346Mmq.A02(r60, mgw2));
        if (fA00 < 0.0f) {
            fA00 = 0.0f;
        }
        r15 = 20Y.A0N(r16, Fv7.A0w(fA00));
        if (z3) {
            return new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false);
        }
        return AbstractC1600L6t.A0c(r4, 20Y.A0g(Fv3.A0U(r15), this.A08), AbstractC4961MeV.A00(r60), C6612NOj.A03(this, 152), null);
    }
}
