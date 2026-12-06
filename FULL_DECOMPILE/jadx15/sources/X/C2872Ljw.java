package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ljw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2872Ljw extends 1NX {
    public Boolean A00;
    public Runnable A01;
    public String A02;
    public boolean A03;

    /* JADX WARN: Code duplicated, block: B:40:0x0156  */
    /* JADX WARN: Code duplicated, block: B:42:0x015b  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x028e  */
    public 1Jx render(2Gk r49) {
        boolean zBooleanValue;
        Object objA00;
        C5090Mgp c5090Mgp;
        boolean zA1Q;
        C2874Ljy c2874Ljy;
        Drawable drawableA00;
        S8C s8cA00;
        Unit unit;
        20X r6;
        Float fA0d;
        ArrayList arrayListA0z;
        Integer num;
        String str;
        csz.A0q(r49, 0);
        r49.A09(-2146207200, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(27);
            Object[] objArr = 1OA.A00;
            2Vu r26 = Fv5.A0I(r49, c6567NMpA08, objArr);
            r49.A09(-2146207199, 0);
            2Vu r37 = C6567NMp.A04(r49, objArr, 29);
            r49.A09(-2146207198, 0);
            2Vu r7 = C6567NMp.A04(r49, objArr, 26);
            r49.A09(-2146207197, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r49);
            r49.A09(-2146207196, 0);
            L9P l9pA01 = AbstractC4943MeD.A00(r49);
            r49.A09(-2146207195, 0);
            2Vu r24 = C6567NMp.A04(r49, objArr, 24);
            r49.A09(-2146207194, 0);
            2Vu r23 = C6567NMp.A05(r49, objArr, 28);
            r49.A09(-2146207193, 0);
            2Vu r22 = C6567NMp.A04(r49, objArr, 25);
            r49.A09(-2146207192, 0);
            C5283MlA c5283MlA = (C5283MlA) C6567NMp.A06(r49, new Object[0], 23);
            r49.A07();
            Boolean bool = this.A00;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
                if (!zBooleanValue || (objA00 = 1QE.A00(r49.A0D.A0B)) == null) {
                }
                r49.A09(-2146207191, 0);
                c5090Mgp = (C5090Mgp) 2Gp.A00(r49, new NMU(9, objA00, r49, r23, r7, c5283MlA, this), new Object[0]);
                boolean zA1W = Fv8.A1W(r49, r23);
                C1612L7f c1612L7fA03 = C1612L7f.A03(r24, 56);
                zA1Q = 18m.A1Q(l9pA00, l9pA01);
                c2874Ljy = new C2874Ljy();
                c2874Ljy.A01 = l9pA00;
                c2874Ljy.A00 = l9pA01;
                c2874Ljy.A03 = zA1W;
                c2874Ljy.A02 = c1612L7fA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                19I r8 = UoM.A00;
                r49.A09(-2107913681, 0);
                drawableA00 = AbstractC5189MiZ.A00(r49, new L7X(r49, 31), new Object[]{2132476026});
                r49.A09(-2107913680, 0);
                s8cA00 = MRA.A00(r49, new NMU(10, c5090Mgp, r49, r22, c5283MlA, objA00, this));
                r49.A07();
                r49.A09(-2107913679, 0);
                boolean zA1X = Fv8.A1X(r49, L7G.A03(objA00, 149), new Object[0]);
                r49.A09(-2107913678, 0);
                unit = Unit.INSTANCE;
                2Vw.A00(r49, new Vbn(4, objA00, r49, r37, r26, zBooleanValue, zA1X), new Object[]{unit});
                if (Fv8.A1W(r49, r7)) {
                    return AbstractC1600L6t.A0P();
                }
                02y[] r20 = 4HW.A1b(C5283MlA.class, c5283MlA, 02y.A00(C5090Mgp.class, c5090Mgp));
                r6 = 1Rt.A02;
                1Rt r3 = 2H1.A0s(r6, 1S9.A06(2J6.A0G()), 1S9.A06(2J6.A09()), 1S9.A06(((1S9) r37.getValue()).A00));
                fA0d = 7Bs.A0d();
                1Rt r4 = C6615NOm.A01(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), objA00, r26, 30);
                csz.A0q(s8cA00, 2);
                1Rt r38 = 3FT.A00(r4, s8cA00, unit);
                2JS r42 = 2JS.A0C;
                2JR r43 = 2JR.A08;
                arrayListA0z = 001.A0z();
                ArrayList arrayListA0z2 = 001.A0z();
                num = 0Rv.A00;
                arrayListA0z2.add(new C3317Lr7(null, num, QJa.A00, null));
                arrayListA0z.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                str = this.A02;
                if (!"ld_no_language_selector".equals(str) && !4HX.A1X(r26)) {
                    boolean zA1X2 = 4HX.A1X(r23);
                    C2632Lg3 c2632Lg3 = new C2632Lg3();
                    c2632Lg3.A00 = zA1X2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2632Lg3);
                }
                if (!zBooleanValue) {
                    1Rt r28 = Fv6.A0c(2QL.A0Q(r6, (1S9) null, fA0d, Float.valueOf(100.0f), (Float) null), Fv8.A0o(), 2J6.A0H());
                    2JR r33 = 2JR.A03;
                    2JS r32 = 2JS.A04;
                    ArrayList arrayListA0z3 = 001.A0z();
                    AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_INSIDE, null, arrayListA0z3);
                    arrayListA0z.add(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, r32, r33, (5tT) null, (String) null, arrayListA0z3, false));
                }
                arrayListA0z.add(c2874Ljy);
                boolean zA1X3 = 4HX.A1X(r23);
                MBS mbs = (MBS) r24.getValue();
                boolean zA1X4 = 4HX.A1X(r22);
                boolean z = this.A03;
                L7G l7gA03 = L7G.A03(r22, 143);
                L7G l7gA04 = L7G.A03(r22, 144);
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                csz.A0g(mbs);
                C3107Lnj c3107Lnj = new C3107Lnj();
                c3107Lnj.A01 = l9pA00;
                c3107Lnj.A00 = l9pA01;
                c3107Lnj.A08 = zA1X3;
                c3107Lnj.A02 = mbs;
                c3107Lnj.A06 = zA1X4;
                c3107Lnj.A07 = z;
                c3107Lnj.A05 = l7gA03;
                c3107Lnj.A04 = l7gA04;
                c3107Lnj.A03 = boolValueOf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3107Lnj);
                boolean zA1X5 = 4HX.A1X(r23);
                C3282LqY c3282LqY = new C3282LqY();
                c3282LqY.A00 = l9pA00;
                c3282LqY.A02 = zA1X5;
                c3282LqY.A01 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3282LqY);
                if (!4HX.A1X(r26)) {
                    arrayListA0z.add(new 2IP(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A05, (5tT) null, (String) null, 001.A0z(), false));
                    boolean zA1X6 = 4HX.A1X(r23);
                    C2956LlI c2956LlI = new C2956LlI();
                    c2956LlI.A04 = zA1X6;
                    c2956LlI.A01 = "NATIVE_LOGIN_FORM";
                    c2956LlI.A00 = null;
                    c2956LlI.A03 = false;
                    c2956LlI.A02 = str;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2956LlI);
                    2JS r12 = 2JS.A04;
                    2JR r13 = 2JR.A03;
                    1Rt r9 = 2H1.A0j(r6, Fv5.A0n(), Fv7.A0w(20.0f - AbstractC5250Mkc.A00(MGQ.A08, AbstractC5253Mkf.A00(r49))));
                    ArrayList arrayListA0z4 = 001.A0z();
                    Integer num2 = 0Rv.A01;
                    C2791Lid c2791Lid = new C2791Lid();
                    c2791Lid.A00 = num2;
                    c2791Lid.A01 = num;
                    c2791Lid.A02 = zA1Q;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(c2791Lid);
                    arrayListA0z.add(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r12, r13, (5tT) null, (String) null, arrayListA0z4, false));
                }
                return Fv3.A0Y(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r42, r43, (5tT) null, (String) null, arrayListA0z, false), r20, (02y[]) null);
            }
            zBooleanValue = false;
            objA00 = r49.A0D.A0B;
            r49.A09(-2146207191, 0);
            c5090Mgp = (C5090Mgp) 2Gp.A00(r49, new NMU(9, objA00, r49, r23, r7, c5283MlA, this), new Object[0]);
            boolean zA1W2 = Fv8.A1W(r49, r23);
            C1612L7f c1612L7fA04 = C1612L7f.A03(r24, 56);
            zA1Q = 18m.A1Q(l9pA00, l9pA01);
            c2874Ljy = new C2874Ljy();
            c2874Ljy.A01 = l9pA00;
            c2874Ljy.A00 = l9pA01;
            c2874Ljy.A03 = zA1W2;
            c2874Ljy.A02 = c1612L7fA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            19I r10 = UoM.A00;
            r49.A09(-2107913681, 0);
            drawableA00 = AbstractC5189MiZ.A00(r49, new L7X(r49, 31), new Object[]{2132476026});
            r49.A09(-2107913680, 0);
            s8cA00 = MRA.A00(r49, new NMU(10, c5090Mgp, r49, r22, c5283MlA, objA00, this));
            r49.A07();
            r49.A09(-2107913679, 0);
            boolean zA1X7 = Fv8.A1X(r49, L7G.A03(objA00, 149), new Object[0]);
            r49.A09(-2107913678, 0);
            unit = Unit.INSTANCE;
            2Vw.A00(r49, new Vbn(4, objA00, r49, r37, r26, zBooleanValue, zA1X7), new Object[]{unit});
            if (Fv8.A1W(r49, r7)) {
                return AbstractC1600L6t.A0P();
            }
            02y[] r21 = 4HW.A1b(C5283MlA.class, c5283MlA, 02y.A00(C5090Mgp.class, c5090Mgp));
            r6 = 1Rt.A02;
            1Rt r5 = 2H1.A0s(r6, 1S9.A06(2J6.A0G()), 1S9.A06(2J6.A09()), 1S9.A06(((1S9) r37.getValue()).A00));
            fA0d = 7Bs.A0d();
            1Rt r11 = C6615NOm.A01(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), objA00, r26, 30);
            csz.A0q(s8cA00, 2);
            1Rt r39 = 3FT.A00(r11, s8cA00, unit);
            2JS r44 = 2JS.A0C;
            2JR r45 = 2JR.A08;
            arrayListA0z = 001.A0z();
            ArrayList arrayListA0z5 = 001.A0z();
            num = 0Rv.A00;
            arrayListA0z5.add(new C3317Lr7(null, num, QJa.A00, null));
            arrayListA0z.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            str = this.A02;
            if (!"ld_no_language_selector".equals(str)) {
                boolean zA1X8 = 4HX.A1X(r23);
                C2632Lg3 c2632Lg4 = new C2632Lg3();
                c2632Lg4.A00 = zA1X8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2632Lg4);
            }
            if (!zBooleanValue) {
                1Rt r29 = Fv6.A0c(2QL.A0Q(r6, (1S9) null, fA0d, Float.valueOf(100.0f), (Float) null), Fv8.A0o(), 2J6.A0H());
                2JR r34 = 2JR.A03;
                2JS r35 = 2JS.A04;
                ArrayList arrayListA0z6 = 001.A0z();
                AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_INSIDE, null, arrayListA0z6);
                arrayListA0z.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r35, r34, (5tT) null, (String) null, arrayListA0z6, false));
            }
            arrayListA0z.add(c2874Ljy);
            boolean zA1X9 = 4HX.A1X(r23);
            MBS mbs2 = (MBS) r24.getValue();
            boolean zA1X10 = 4HX.A1X(r22);
            boolean z2 = this.A03;
            L7G l7gA05 = L7G.A03(r22, 143);
            L7G l7gA06 = L7G.A03(r22, 144);
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
            csz.A0g(mbs2);
            C3107Lnj c3107Lnj2 = new C3107Lnj();
            c3107Lnj2.A01 = l9pA00;
            c3107Lnj2.A00 = l9pA01;
            c3107Lnj2.A08 = zA1X9;
            c3107Lnj2.A02 = mbs2;
            c3107Lnj2.A06 = zA1X10;
            c3107Lnj2.A07 = z2;
            c3107Lnj2.A05 = l7gA05;
            c3107Lnj2.A04 = l7gA06;
            c3107Lnj2.A03 = boolValueOf2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3107Lnj2);
            boolean zA1X11 = 4HX.A1X(r23);
            C3282LqY c3282LqY2 = new C3282LqY();
            c3282LqY2.A00 = l9pA00;
            c3282LqY2.A02 = zA1X11;
            c3282LqY2.A01 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3282LqY2);
            if (!4HX.A1X(r26)) {
                arrayListA0z.add(new 2IP(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A05, (5tT) null, (String) null, 001.A0z(), false));
                boolean zA1X12 = 4HX.A1X(r23);
                C2956LlI c2956LlI2 = new C2956LlI();
                c2956LlI2.A04 = zA1X12;
                c2956LlI2.A01 = "NATIVE_LOGIN_FORM";
                c2956LlI2.A00 = null;
                c2956LlI2.A03 = false;
                c2956LlI2.A02 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2956LlI2);
                2JS r14 = 2JS.A04;
                2JR r15 = 2JR.A03;
                1Rt r16 = 2H1.A0j(r6, Fv5.A0n(), Fv7.A0w(20.0f - AbstractC5250Mkc.A00(MGQ.A08, AbstractC5253Mkf.A00(r49))));
                ArrayList arrayListA0z7 = 001.A0z();
                Integer num3 = 0Rv.A01;
                C2791Lid c2791Lid2 = new C2791Lid();
                c2791Lid2.A00 = num3;
                c2791Lid2.A01 = num;
                c2791Lid2.A02 = zA1Q;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z7.add(c2791Lid2);
                arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r15, (5tT) null, (String) null, arrayListA0z7, false));
            }
            return Fv3.A0Y(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r44, r45, (5tT) null, (String) null, arrayListA0z, false), r21, (02y[]) null);
        } catch (Throwable th) {
            r49.A07();
            throw th;
        }
    }
}
