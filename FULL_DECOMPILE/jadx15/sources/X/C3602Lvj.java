package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3602Lvj extends 1NX {
    public static final 1Rt A0I = 2H1.A0j(1Rt.A02, Fv6.A0u(84), Fv6.A0u(42));
    public int A00;
    public 9S6 A01;
    public 7HZ A02;
    public 1Jx A03;
    public 1Jx A04;
    public 1Jx A05;
    public 1Rt A06;
    public 62i A07;
    public InterfaceC6707NSb A08;
    public InterfaceC6738NTg A09;
    public C5112MhC A0A;
    public MEF A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public fum A0F;
    public 1X3 A0G;
    public boolean A0H;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 8ej A03(65P r4, long j) throws 0Up {
        int iOrdinal = this.A0B.betweenItemDecoration.ordinal();
        if (iOrdinal == 0) {
            return 8ei.A00(r4, (1S9) null, Fv5.A0t(), (1S9) null, 1S9.A06(j));
        }
        if (iOrdinal == 1) {
            return null;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    private final void A04(Drawable drawable, Drawable drawable2, 8ek r55, Function1 function1, fum fumVar, fum fumVar2, int i) throws 0S4, 0Up {
        ?? A0z;
        String str;
        InterfaceC6699NRt interfaceC6699NRt;
        1Jx r3 = this.A03;
        if (r3 != null) {
            8ek.A02(r3, r55, "HeaderComponent");
        }
        MEF mef = this.A0B;
        MEF mef2 = MEF.A03;
        if (mef == mef2) {
            int size = this.A00;
            if (r3 != null) {
                size--;
            }
            C5112MhC c5112MhC = this.A0A;
            List<C4403MOe> list = c5112MhC != null ? c5112MhC.A01 : QJa.A00;
            A0z = 001.A0z();
            for (C4403MOe c4403MOe : list) {
                if (size <= 0) {
                    break;
                }
                List<MQ9> listA1S = QJb.A1S(c4403MOe.A02, size);
                if (!listA1S.isEmpty()) {
                    size -= listA1S.size();
                    ArrayList arrayListA02 = 39B.A02(listA1S);
                    for (MQ9 mq9 : listA1S) {
                        Integer num = 0Rv.A01;
                        String str2 = mq9.A07;
                        String str3 = mq9.A0A;
                        String str4 = mq9.A08;
                        EnumC4088MBi enumC4088MBi = mq9.A05;
                        5MI r4 = mq9.A02;
                        C6223N7b c6223N7b = mq9.A04;
                        MI5 mi5 = mq9.A03;
                        String str5 = mq9.A09;
                        long j = mq9.A00;
                        long j2 = mq9.A01;
                        18n.A1B(str2, str3, str4, enumC4088MBi);
                        MQ9 mq10 = new MQ9();
                        mq10.A07 = str2;
                        mq10.A0A = str3;
                        mq10.A08 = str4;
                        mq10.A05 = enumC4088MBi;
                        mq10.A02 = r4;
                        mq10.A04 = c6223N7b;
                        mq10.A03 = mi5;
                        mq10.A09 = str5;
                        mq10.A00 = j;
                        mq10.A01 = j2;
                        mq10.A06 = num;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(mq10);
                    }
                    String str6 = c4403MOe.A00;
                    C4403MOe c4403MOe2 = new C4403MOe();
                    c4403MOe2.A00 = str6;
                    c4403MOe2.A01 = null;
                    c4403MOe2.A02 = arrayListA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0z.add(c4403MOe2);
                }
            }
        } else {
            C5112MhC c5112MhC2 = this.A0A;
            if (c5112MhC2 == null) {
                return;
            } else {
                A0z = c5112MhC2.A01;
            }
        }
        for (C4403MOe c4403MOe3 : A0z) {
            String str7 = c4403MOe3.A01;
            String str8 = c4403MOe3.A00;
            if (str8 != null && str8.length() != 0 && str7 != null && str7.length() != 0) {
                2JR r15 = 2JR.A08;
                20X r8 = 1Rt.A02;
                1Rt r9 = 20Y.A0W(2Jv.A0A(2H1.A0S(r8, Fv7.A0x(mef.categoryTitleTopPaddingDp)), true), function1);
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3489Ltt(null, null, AbstractC1603L6w.A0J(r8, 2J6.A08()), 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A03, GqK.A00, str7, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                8ek.A02(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r15, (5tT) null, (String) null, arrayListA0z, false), r55, str8);
            }
            List<MQ9> list2 = c4403MOe3.A02;
            if (!list2.isEmpty()) {
                ArrayList arrayListA0z2 = 001.A0z();
                for (MQ9 mq11 : list2) {
                    if (arrayListA0z2.isEmpty() || ((MQ9) QJb.A0z((List) QJb.A0z(arrayListA0z2))).A06 != mq11.A06) {
                        arrayListA0z2.add(3Bc.A0C(new MQ9[]{mq11}));
                    } else {
                        ((List) QJb.A0z(arrayListA0z2)).add(mq11);
                    }
                }
                int i2 = 0;
                for (Object obj : arrayListA0z2) {
                    int i3 = i2 + 1;
                    if (i2 >= 0) {
                        List<MQ9> list3 = (List) obj;
                        int iIntValue = ((MQ9) QJb.A0x(list3)).A06.intValue();
                        if (iIntValue == 1) {
                            str = c4403MOe3.A00;
                            Drawable drawable3 = drawable;
                            if (mef.bubbleRenderStrategy != MB9.PER_ITEM) {
                                drawable3 = null;
                            }
                            ArrayList arrayListA03 = 39B.A02(list3);
                            for (MQ9 mq12 : list3) {
                                boolean zAreEqual = csz.areEqual(mq12, QJb.A10(list3));
                                int iOrdinal = mef.ordinal();
                                if (iOrdinal == 0) {
                                    interfaceC6699NRt = mq12.A04;
                                } else {
                                    if (iOrdinal != 2 && iOrdinal != 1) {
                                        throw 18k.A1A();
                                    }
                                    interfaceC6699NRt = mq12.A03;
                                }
                                InterfaceC6699NRt interfaceC6699NRt2 = interfaceC6699NRt;
                                String str9 = mq12.A07;
                                String str10 = mq12.A0A;
                                MPE mpe = mef.itemConfig;
                                String str11 = mq12.A09;
                                boolean z = this.A0H;
                                MGV mgv = mef == mef2 ? MGV.A03 : MGV.A09;
                                20X r17 = 1Rt.A02;
                                1Rt r14 = 2QR.A04(20Y.A0T(r17, new NON(fumVar, mq12, str, 18)), new NON(fumVar2, mq12, str, 19));
                                18m.A0r(1, str9, str10, mpe);
                                csz.A0j(drawable2);
                                2IP c3445LtB = new C3445LtB();
                                c3445LtB.A06 = str9;
                                c3445LtB.A08 = str10;
                                c3445LtB.A05 = mpe;
                                c3445LtB.A04 = interfaceC6699NRt2;
                                c3445LtB.A07 = str11;
                                c3445LtB.A00 = drawable3;
                                c3445LtB.A01 = drawable2;
                                c3445LtB.A09 = z;
                                c3445LtB.A03 = mgv;
                                c3445LtB.A02 = r14;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (mef.betweenItemDecoration != MB8.SPACING) {
                                    1Rz r5 = AbstractC1601L6u.A0a(c3445LtB);
                                    if (!zAreEqual) {
                                        C5073MgV c5073MgV = new C5073MgV(Fv6.A0u(1), Integer.valueOf(i));
                                        1PS r6 = r55.A00;
                                        9BM r10 = 1Oi.A01(r6);
                                        c5073MgV.A00(r10, r6.A0E, 2J8.A09);
                                        r5.A00(new 2JV(2H1.A0H(2QL.A00(r10.A01(), r17), Fv7.A0x(mef.itemConfig.A00)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A0a().A00, false));
                                    }
                                    c3445LtB = new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r5.A00, false);
                                }
                                arrayListA03.add(c3445LtB);
                            }
                            int iOrdinal2 = mef.bubbleRenderStrategy.ordinal();
                            if (iOrdinal2 == 0) {
                                int i4 = 0;
                                for (Object obj2 : arrayListA03) {
                                    int i5 = i4 + 1;
                                    if (i4 >= 0) {
                                        8ek.A02((1Jx) obj2, r55, ((MQ9) list3.get(i4)).A07);
                                        i4 = i5;
                                    }
                                }
                            } else {
                                if (iOrdinal2 != 1) {
                                    throw 18k.A1A();
                                }
                                String strA0b = 0SF.A0b(str, " section list items");
                                1Rt r7 = 20Y.A02(drawable, 1Rt.A02);
                                ArrayList arrayListA0z3 = 001.A0z();
                                Iterator it = arrayListA03.iterator();
                                while (it.hasNext()) {
                                    Fv7.A1Y(arrayListA0z3, it);
                                }
                                8ek.A02(Fv5.A0d(r7, arrayListA0z3, false), r55, strA0b);
                            }
                        } else {
                            if (iIntValue != 0) {
                                throw 18k.A1A();
                            }
                            str = c4403MOe3.A00;
                            String strA0b2 = 0SF.A0b(str, " section grid items");
                            NOZ noz = new NOZ(str, fumVar, 31);
                            NOZ noz2 = new NOZ(str, fumVar2, 32);
                            C2829LjF c2829LjF = new C2829LjF();
                            c2829LjF.A00 = list3;
                            c2829LjF.A01 = noz;
                            c2829LjF.A02 = noz2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            8ek.A02(c2829LjF, r55, strA0b2);
                        }
                        if (i2 < arrayListA0z2.size() - 1) {
                            8ek.A02(new 2JV(2H1.A09(1Rt.A02, 2J6.A0E()), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r55, 0SF.A0F(i2, str, " ", " grouped section spacing"));
                        }
                        i2 = i3;
                    }
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:32:0x0112  */
    public 1Jx render(2Gk r81) throws 0S4, 0Up {
        boolean z;
        1QY r3;
        csz.A0q(r81, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r81);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        FbUserSession fbUserSession = this.A08;
        csz.A0n(fbUserSession);
        long jA0d = ((1x5) 195.A02(81950)).A05(fbUserSession) ? 2J6.A0d(50) : ANS.A07();
        r81.A09(-1787802776, 0);
        try {
            Function1 function1A0r = Fv4.A0r(r81, C6609NOg.A01(this, 49));
            r81.A09(-1787802775, 0);
            Function1 function1A0r2 = Fv4.A0r(r81, C6609NOg.A01(this, 50));
            r81.A09(-1787802774, 0);
            62i r4 = AbstractC1601L6u.A0b(r81);
            62i r5 = this.A07;
            62i r19 = r5;
            if (r5 == null) {
                r19 = r4;
            }
            MGY mgy = MGY.A1n;
            boolean zDwR = ns1A00.DwR();
            int iAYS = interfaceC7005NbaA00.AYS(mgy, zDwR);
            r81.A09(-1787802773, 0);
            Boolean boolValueOf = Boolean.valueOf(zDwR);
            int iA03 = Fv8.A03(r81, C6568NMq.A01(ns1A00, interfaceC7005NbaA00, 79), new Object[]{boolValueOf});
            r81.A09(-1787802772, 0);
            MEF mef = this.A0B;
            GradientDrawable gradientDrawableA09 = Fv6.A09(r81, new NMM(this, iAYS, r81, iA03, 10), new Object[]{boolValueOf, mef.bubbleStyle});
            r81.A09(-1787802771, 0);
            GradientDrawable gradientDrawableA010 = Fv6.A09(r81, L7M.A00(ns1A00, this, r81, interfaceC7005NbaA00, 60), new Object[]{boolValueOf, mef.itemConfig.A03, mef.iconBackgroundColor});
            r81.A09(-1787802770, 0);
            int iA04 = Fv8.A03(r81, new C0569Kkm(7), new Object[0]);
            r81.A09(-1787802769, 0);
            fum fumVarA12 = Fv3.A12(r81, new NPS(this, 30));
            r81.A09(-1787802768, 0);
            fum fumVarA13 = Fv3.A12(r81, new NPS(this, 29));
            boolean zA1W = 001.A1W(mef, MEF.A03);
            C5112MhC c5112MhC = this.A0A;
            if (c5112MhC != null) {
                z = ANR.A1Y(c5112MhC.A01);
            }
            r81.A09(-1787802767, 0);
            2Vu r14 = Fv5.A0H(r81, new NMC(zA1W, 4));
            r81.A09(412688871, 0);
            2Vw.A00(r81, new Hhq(r14, 4, zA1W, z), new Object[]{Boolean.valueOf(zA1W), Boolean.valueOf(z), r14.getValue()});
            r81.A07();
            r81.A09(412688872, 0);
            if (zA1W) {
                85P r6 = new 85P();
                Fv3.A1F(new DecelerateInterpolator(), r6, 400);
                2mN r7 = Fv3.A0X("StartersTransition");
                Fv6.A1G(r7, 2ae.A00);
                AbstractC1601L6u.A1S(r7, 300);
                r3 = 1QY.A03(new 3DM[]{r6, r7});
            } else {
                r3 = null;
            }
            2mc.A00(r81, r3);
            r81.A07();
            if (!zA1W) {
                8ej r22 = A03(r81, jA0d);
                9S6 r8 = this.A01;
                Function0 function0 = this.A0E;
                long jA07 = ANS.A07();
                20X r15 = 1Rt.A02;
                1PS r0 = r81.A0D;
                04s r9 = r0.A03.A01;
                XTE xte = r9.A06;
                boolean z2 = r9.A0O;
                boolean z3 = r9.A0g;
                Integer num = 0Rv.A00;
                8ek r10 = Fv3.A0b(r0);
                1Jx r11 = this.A04;
                if (r11 != null) {
                    8ek.A02(new 2IP(2Jv.A03(20Y.A0T(2QL.A0Q(r15, (1S9) null, Float.valueOf(1.0f), ANR.A0i(), (Float) null), function1A0r)).A00(this.A06), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r11), false), r10, "RingAnimationView");
                }
                A04(gradientDrawableA09, gradientDrawableA010, r10, function1A0r2, fumVarA13, fumVarA12, iAYS);
                return new 8er((6C6) null, r22, (5yA) null, r8, (2Cj) null, r15, (2rI) null, (5pK) null, 9Pv.A0A(r0, xte, AbstractC1601L6u.A03(r0, 1, jA07), z2, z3), r10.A01, r19, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, true, true, true, true, false);
            }
            2JS r16 = 2JS.A04;
            2JR r55 = 2JR.A03;
            20X r12 = 1Rt.A02;
            1Rt r70 = 2H1.A02(r12);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r60 = 2QL.A0Q(r12, (1S9) null, Float.valueOf(4HX.A1X(r14) ? 0.0f : 1.0f), ANR.A0i(), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            1Jx r13 = this.A04;
            if (r13 != null) {
                arrayListA0z2.add(new 2IP(2Jv.A03(20Y.A0T(r12, function1A0r)).A00(this.A06), (1S9) null, (1S9) null, (2JS) null, r16, r55, (5tT) null, (String) null, 18l.A0w(r13), false));
            }
            1Rt r43 = 2QL.A0R(2Jv.A0A(2H1.A0R(r12, Fv5.A0m()), true), r16);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2d, MGV.A0d, GqK.A00, 2ZT.A0I(r81, iA04), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Jx r17 = this.A05;
            if (r17 != null) {
                arrayListA0z3.add(r17);
            }
            arrayListA0z2.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, r16, r55, (5tT) null, (String) null, arrayListA0z2, false));
            if (4HX.A1X(r14)) {
                1Rt r18 = 2QL.A0Q(r12, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                1PS r20 = r81.A0D;
                1Rt r25 = 4bK.A01(r20, r18, "StartersTransition");
                8ej r21 = A03(r81, jA0d);
                9S6 r110 = this.A01;
                Function0 function1 = this.A0E;
                long jA08 = ANS.A07();
                6C6 r23 = 8et.A0U;
                04s r1 = r20.A03.A01;
                XTE xte2 = r1.A06;
                boolean z4 = r1.A0O;
                boolean z5 = r1.A0g;
                Integer num2 = 0Rv.A00;
                8ek r24 = Fv3.A0b(r20);
                A04(gradientDrawableA09, gradientDrawableA010, r24, function1A0r2, fumVarA13, fumVarA12, iAYS);
                arrayListA0z.add(new 8er(r23, r21, (5yA) null, r110, (2Cj) null, r25, (2rI) null, (5pK) null, 9Pv.A0A(r20, xte2, AbstractC1601L6u.A03(r20, 1, jA08), z4, z5), r24.A01, r19, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, function1, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            return new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, r16, r55, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r81.A07();
            throw th;
        }
    }
}
