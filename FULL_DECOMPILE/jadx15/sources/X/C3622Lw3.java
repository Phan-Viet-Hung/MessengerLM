package X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lw3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3622Lw3 extends 1NX {
    public MIE A00;
    public EnumC4058MAd A01;

    public static final EnumC4092MBm A03(C3622Lw3 c3622Lw3) {
        int iOrdinal = c3622Lw3.A01.ordinal();
        if (iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 4) {
            return EnumC4092MBm.NON_MEDIA;
        }
        if (iOrdinal == 1) {
            return EnumC4092MBm.NON_MEDIA_ON_MEDIA;
        }
        if (iOrdinal == 2) {
            return EnumC4092MBm.HIGH_CONTRAST;
        }
        throw 18k.A1A();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public static final C2396LbJ A04(1kA r2, C3622Lw3 c3622Lw3, boolean z) {
        Object objG0G;
        1js r3;
        1js r4;
        1js r0;
        NTL ntl = r2.A00;
        if (ntl.E2A()) {
            int iOrdinal = c3622Lw3.A01.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 3 || iOrdinal == 4) {
                    if (z) {
                        r3 = 1js.A1b;
                        r4 = 1js.A1d;
                        r0 = 1js.A1c;
                    } else {
                        r3 = 1js.A0M;
                        r4 = 1js.A26;
                        r0 = 1js.A22;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    if (z) {
                        r3 = 1js.A1S;
                        r4 = 1js.A1Z;
                        r0 = 1js.A1V;
                    } else {
                        r3 = 1js.A08;
                        r4 = 1js.A1i;
                        r0 = 1js.A1f;
                    }
                } else if (z) {
                    r3 = 1js.A1T;
                    r4 = 1js.A1a;
                    r0 = 1js.A1W;
                } else {
                    r3 = 1js.A08;
                    r4 = 1js.A1j;
                    r0 = 1js.A1g;
                }
            } else if (z) {
                r3 = 1js.A1b;
                r4 = 1js.A1d;
                r0 = 1js.A1c;
            } else {
                r3 = 1js.A08;
                r4 = 1js.A26;
                r0 = 1js.A22;
            }
            C2396LbJ c2396LbJ = new C2396LbJ();
            c2396LbJ.A00 = r3;
            c2396LbJ.A01 = r0;
            c2396LbJ.A02 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            objG0G = c2396LbJ;
        } else {
            objG0G = ntl.G0G("sub_navigation_bar_tab_colors", C6565NMn.A00(c3622Lw3, 4, z));
        }
        return (C2396LbJ) objG0G;
    }

    public static final FDSText A05(1js r15, String str, boolean z) {
        return new FDSText(r15, null, z ? 5Hc.A07 : 5Hc.A06, null, new C2496Ld7(null, null, null, null, null, null, 0, 524286, 0L, true, false), str);
    }

    public static final 1Jx A06(4MF r19, 1kA r20, C2397LbK c2397LbK, C3622Lw3 c3622Lw3, 65P r23, 2Vu r24, 9A6 r25, fum fumVar, int i, int i2, boolean z, boolean z2, boolean z3) {
        Object objG0G;
        NTL ntl = r20.A00;
        if (ntl.E2A()) {
            C2396LbJ c2396LbJA04 = A04(r20, c3622Lw3, z);
            EnumC4092MBm enumC4092MBmA03 = A03(c3622Lw3);
            String str = c2397LbK.A01;
            String str2 = c2397LbK.A00;
            String str3 = str;
            if (str2 != null) {
                str3 = str2;
            }
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str3, Fv5.A0y(r23, AbstractC1600L6t.A0x(i), Integer.valueOf(i2), 2132023784));
            csz.A0p(strLocaleSafe);
            if (z2) {
                YVX yvx = new YVX(0, r19, c2397LbK, c3622Lw3, r23, z);
                L95 l95 = new L95(0, r19, r23, c3622Lw3);
                objG0G = AbstractC4866Mcx.A01(r19, r20, enumC4092MBmA03, c2396LbJA04, c2397LbK, r23, r24, r25, strLocaleSafe, C6569NMr.A03(r23, c3622Lw3, 28), C6557NMf.A02(c3622Lw3, 101), L8U.A00(c2397LbK, r19, c3622Lw3, r23, 6), l95, fumVar, yvx, z, z3);
            } else {
                1Rt r6 = 20Y.A02(r25, 2H1.A0V(2H1.A0U(1Rt.A02, AbstractC1603L6w.A0W(r19, 69D.A1B)), AbstractC1603L6w.A0W(r19, 69D.A1C)));
                if (z3) {
                    r6 = 2H1.A0I(r6, AbstractC1603L6w.A0W(r19, 69D.A1D));
                }
                1Rt r15 = r6;
                2JV r14 = new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, Fv3.A10(A05(c2396LbJA04.A02, str, z), Fv3.A0a()), false);
                C5087Mgl c5087Mgl = new C5087Mgl(strLocaleSafe, null, c2397LbK.A02);
                C5621Msr c5621MsrA00 = C5621Msr.A00(r19, r23);
                objG0G = AbstractC4864Mcv.A00(null, new C5208Mjk(enumC4092MBmA03), c5087Mgl, c5621MsrA00, new C5022MfV(C5623Mst.A00, 0Rv.A0C), r14, r23, "android.widget.TabWidget", QJa.A00, null, z);
            }
        } else {
            objG0G = ntl.G0G("sub_navigation_bar_create_tab_item", new C6544NLs(r19, r20, c2397LbK, c3622Lw3, r23, r24, r25, fumVar, i, i2, z, z2, z3));
        }
        return (1Jx) objG0G;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A07(4MF r1) throws 0Up {
        r1.A04(69D.A1A);
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r60) throws 0S4 {
        Object objG0H;
        9A6 r5;
        9A6 r4;
        csz.A0q(r60, 0);
        1kA r13 = 1kA.A00();
        NTL ntl = r13.A00;
        if (ntl.E2A()) {
            1PS r0 = r60.A0D;
            4MF r1 = 4MF.A01(r0);
            float fA03 = r1.A03(5vf.A11);
            r60.A08(-1711545618);
            try {
                2Vu r28 = AbstractC1602L6v.A0X(r60, NM9.A00);
                boolean zA0n = 002.A0n(18k.A1Y(AbstractC1602L6v.A0h(), 72339107684745286L) ? 1 : 0);
                boolean zA1Y = 18k.A1Y(AbstractC1602L6v.A0h(), 72339107684941896L);
                boolean zA1Y2 = 18k.A1Y(AbstractC1602L6v.A0h(), 72339107686187085L);
                boolean zA1Y3 = 18k.A1Y(AbstractC1602L6v.A0h(), 72339107685204041L);
                r60.A08(-1711545617);
                fum fumVar = (fum) 2Gp.A00(r60, new C1643L8k(1, r13, r60, r1, zA1Y), new Object[]{Boolean.valueOf(zA1Y), r1});
                r60.A07();
                r60.A08(-1711545616);
                int iA06 = AbstractC5343Mmn.A06(4MH.A0u, r0, r60);
                r60.A07();
                MIE mie = this.A00;
                boolean z = mie instanceof LI3;
                r60.A08(-1711545615);
                int iA04 = AbstractC5343Mmn.A04(z ? A04(r13, this, true).A00 : 1js.A08, r0, r60);
                r60.A08(-1711545614);
                int iA05 = AbstractC5343Mmn.A04(z ? A04(r13, this, false).A00 : 1js.A08, r0, r60);
                r60.A08(-1711545613);
                1js r12 = 1js.A08;
                AbstractC5343Mmn.A02(r12, 4sq.A01(r0), r60);
                r60.A07();
                if (z) {
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    r5 = new 9A6(orientation, (int[]) null);
                    r5.setColor(iA04);
                    float f = iA06;
                    r5.setCornerRadius(f);
                    r4 = new 9A6(orientation, (int[]) null);
                    r4.setColor(iA05);
                    r4.setCornerRadius(f);
                } else {
                    r5 = null;
                    r4 = null;
                }
                EnumC4058MAd enumC4058MAd = this.A01;
                int iOrdinal = enumC4058MAd.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 3) {
                        r12 = 1js.A0K;
                    } else if (iOrdinal == 4) {
                        r12 = 1js.A0M;
                    }
                }
                r60.A08(-1711545612);
                int iA07 = AbstractC5343Mmn.A04(r12, r0, r60);
                r60.A08(-1711545611);
                9A6 r7 = AbstractC1602L6v.A0g(r60, new NMF(r13, iA07, 0, zA1Y3), new Object[]{enumC4058MAd, null, r12, Boolean.valueOf(zA1Y3)});
                if (zA1Y3) {
                    csz.A0p(r7);
                } else {
                    r7 = Fv3.A0Z();
                    r7.setColor(iA07);
                }
                if (zA1Y2) {
                    20X r9 = 1Rt.A02;
                    1Rt r14 = 20Y.A02(r7, r9);
                    ArrayList arrayListA0z = 001.A0z();
                    1Rt r10 = Fv6.A0J(r9, fA03);
                    1S9 r8 = AbstractC1603L6w.A0W(r1, 69D.A1E);
                    if (zA0n) {
                        Fv7.A1N(r60, 2H1.A0F(r10, r8), arrayListA0z, new C6594NNr(r1, r13, this, r28, r5, r4, fumVar, z, zA1Y));
                        objG0H = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        1Rt r29 = 2H1.A0F(r10, r8);
                        8ej r25 = AbstractC1603L6w.A0Q(r1, r60);
                        long jA07 = ANS.A07();
                        6C6 r24 = 8et.A0U;
                        04s r2 = r0.A03.A01;
                        XTE xte = r2.A06;
                        boolean z2 = r2.A0O;
                        boolean z3 = r2.A0g;
                        Integer num = 0Rv.A00;
                        8ek r3 = Fv3.A0b(r0);
                        if (z && r5 != null && r4 != null) {
                            8ek.A05(r3, ((LI3) mie).A01, NOH.A00, new YV7(0, r1, this, r13, r4, r5, fumVar, r28, zA1Y));
                        }
                        arrayListA0z.add(new 8er(r24, r25, (5yA) null, (9S6) null, (2Cj) null, r29, (2rI) null, (5pK) null, 9Pv.A06(r0, xte, AbstractC1601L6u.A03(r0, 1, jA07), z2, z3), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                        objG0H = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else if (z) {
                    GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.TOP_BOTTOM;
                    9A6 r6 = new 9A6(orientation2, (int[]) null);
                    r6.setColor(iA04);
                    float f2 = iA06;
                    r6.setCornerRadius(f2);
                    9A6 r11 = new 9A6(orientation2, (int[]) null);
                    r11.setColor(iA05);
                    r11.setCornerRadius(f2);
                    LI3 li3 = (LI3) mie;
                    List list = li3.A01;
                    ArrayList arrayListA02 = 39B.A02(list);
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C2397LbK c2397LbK = (C2397LbK) obj;
                        boolean z4 = false;
                        9A6 r210 = r11;
                        if (i == li3.A00) {
                            z4 = true;
                            r210 = r6;
                        }
                        arrayListA02.add(A06(r1, r13, c2397LbK, this, r60, r28, r210, fumVar, i, list.size(), z4, zA1Y, 002.A0p(i)));
                        i = i2;
                    }
                    if (zA0n) {
                        long jA0G = AbstractC1602L6v.A0G(r1, 69D.A0e);
                        20X r15 = 1Rt.A02;
                        1Rt r16 = 20Y.A02(r7, r15);
                        ArrayList arrayListA0z2 = 001.A0z();
                        Fv7.A1N(r60, 2H1.A0F(Fv6.A0J(r15, fA03), AbstractC1603L6w.A0W(r1, 69D.A1E)), arrayListA0z2, new Him(jA0G, arrayListA02, 0));
                        objG0H = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    } else {
                        20X r17 = 1Rt.A02;
                        1Rt r18 = 20Y.A02(r7, r17);
                        ArrayList arrayListA0z3 = 001.A0z();
                        1Rt r211 = 2H1.A0F(Fv6.A0J(r17, fA03), AbstractC1603L6w.A0W(r1, 69D.A1E));
                        8ej r26 = AbstractC1603L6w.A0Q(r1, r60);
                        long jA08 = ANS.A07();
                        04s r19 = r0.A03.A01;
                        XTE xte2 = r19.A06;
                        boolean z5 = r19.A0O;
                        boolean z6 = r19.A0g;
                        Integer num2 = 0Rv.A00;
                        8ek r20 = Fv3.A0b(r0);
                        8ek.A05(r20, arrayListA02, C6610NOh.A03(arrayListA02, 116), NPN.A00);
                        arrayListA0z3.add(new 8er((6C6) null, r26, (5yA) null, (9S6) null, (2Cj) null, r211, (2rI) null, (5pK) null, 9Pv.A06(r0, xte2, AbstractC1601L6u.A03(r0, 1, jA08), z5, z6), r20.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                        objG0H = new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                } else {
                    objG0H = null;
                }
            } catch (Throwable th) {
                r60.A07();
                throw th;
            }
        } else {
            objG0H = ntl.G0H("FDSSubNavigationBar", L89.A00(r60, r13, this, 14));
        }
        return (1Jx) objG0H;
    }
}
