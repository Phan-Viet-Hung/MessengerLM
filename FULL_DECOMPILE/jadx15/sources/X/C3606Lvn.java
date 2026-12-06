package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3606Lvn extends 1NX {
    public static final Integer A0M = 0Rv.A0u;
    public C4713MaP A00;
    public Hq8 A01;
    public N5H A02;
    public C4812Mc4 A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public fum A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    private final C3322LrC A03(65P r17, 2Vu r18, 2Vu r19, C4843Mca c4843Mca, C4849Mcg c4849Mcg, float f) {
        float fA02;
        int iA06 = AbstractC5346Mmq.A06(r17, MGY.A0N, null);
        if (18m.A1b(this.A0A)) {
            fA02 = 104.0f;
        } else {
            fA02 = AbstractC5346Mmq.A02(r17, 18m.A1b(this.A05) ? MGW.A0M : MGW.A0Q);
        }
        float fA00 = AbstractC5346Mmq.A00(r17, MGT.A0B);
        1Rt r4 = 2H1.A0m(AbstractC1603L6w.A0H(20Y.A0G(1Rt.A02, iA06), f, fA02), Fv7.A0w(AbstractC5346Mmq.A03(r17, MGX.A0L)), Fv7.A0w(AbstractC5346Mmq.A03(r17, MGX.A0M)));
        if (18m.A1b(this.A0A) || 18m.A1b(this.A0B)) {
            r4 = 2QL.A0F(r4, Fv7.A0w(fA00), AbstractC5346Mmq.A06(r17, MGY.A1N, null), 2J6.A0d(1));
        } else if (!this.A0I) {
            r4 = 20Y.A0K(r4, 2J6.A0a());
        }
        String strA0I = c4843Mca.A0E;
        if (strA0I == null) {
            strA0I = 2ZT.A0I(r17, 2132029549);
        }
        1Rt r11 = 2Jv.A07(r4, strA0I);
        long jA03 = Fv3.A03(fA00);
        if (!c4843Mca.A0J) {
            r11 = C6605NOc.A00(Fv3.A0U(r11), c4843Mca, this, r17, 20);
        }
        return new C3322LrC(r11, null, new NMU(16, r19, r17, c4849Mcg, c4843Mca, r18, this), jA03);
    }

    public static final Integer A04(String str) {
        Integer numA1Q;
        if (str == null || str.length() != 4 || (numA1Q = Skh.A1Q(str.substring(0, 2))) == null) {
            return null;
        }
        int iIntValue = numA1Q.intValue();
        Integer numA1Q2 = Skh.A1Q(str.substring(2, 4));
        if (numA1Q2 == null) {
            return null;
        }
        int iIntValue2 = numA1Q2.intValue();
        if (iIntValue < 0 || iIntValue >= 24 || iIntValue2 < 0 || iIntValue2 >= 60) {
            return null;
        }
        return Integer.valueOf((iIntValue * 60) + iIntValue2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:105:0x0438  */
    /* JADX WARN: Code duplicated, block: B:107:0x043c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0590 A[PHI: r62
      0x0590: PHI (r62v3 boolean) = (r62v0 boolean), (r62v4 boolean) binds: [B:106:0x043a, B:104:0x0436] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x069e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x0429  */
    public 1Jx render(2Gk r98) throws 0S4 {
        boolean z;
        boolean z2;
        int iA06;
        int iA07;
        MP8 mp8;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        2IP r0;
        1Rt r1;
        csz.A0q(r98, 0);
        long jA09 = AbstractC5346Mmq.A09(r98, MGX.A0G);
        long jA010 = AbstractC5346Mmq.A09(r98, MGX.A0H);
        long jA07 = this.A0G ? ANS.A07() : jA010;
        1PS r2 = r98.A0D;
        Context context = r2.A0B;
        float f = 7Bs.A0D(context).widthPixels;
        csz.A0o(context);
        float fA02 = Fv5.A02(r98, f / 18m.A00(context)) - r98.Fzs(jA09);
        csz.A0o(context);
        long jA03 = Fv3.A03(fA02 / 18m.A00(context));
        long jA08 = AbstractC5346Mmq.A07(r98, MGT.A0D);
        boolean zA0P = AbstractC5346Mmq.A0P(r98, MGU.A0j);
        N5H n5h = this.A02;
        List listA07 = C5337Mmh.A07(C5337Mmh.A06(n5h.A03), this.A06);
        r98.A09(1285452697, 0);
        try {
            C6562NMk c6562NMkA04 = C6562NMk.A04(this, 1);
            Object[] objArr = 1OA.A00;
            2Vu r33 = Fv5.A0I(r98, c6562NMkA04, objArr);
            r98.A09(1285452698, 0);
            2Vu r82 = C6564NMm.A03(r98, objArr, 160);
            r98.A09(1285452699, 0);
            2Vu r86 = C6564NMm.A03(r98, objArr, 157);
            r98.A09(1285452700, 0);
            2Vu r87 = C6564NMm.A03(r98, objArr, 156);
            r98.A09(1285452701, 0);
            2Vu r74 = C6564NMm.A02(r98, objArr, 161);
            r98.A09(1285452702, 0);
            2Vu r75 = C6564NMm.A02(r98, objArr, 159);
            r98.A09(1285452703, 0);
            2Vu r32 = C6564NMm.A02(r98, objArr, 158);
            r98.A09(1285452704, 0);
            62i r35 = AbstractC1601L6u.A0b(r98);
            r98.A09(1285452705, 0);
            fum fumVarA12 = Fv3.A12(r98, new NPS(this, 8));
            EnumC4083MBd enumC4083MBd = n5h.A00;
            boolean zA1W = 001.A1W(enumC4083MBd, EnumC4083MBd.FAILED);
            boolean z7 = this.A0J;
            if (z7) {
                z = 4HX.A1X(r33);
            }
            boolean z8 = n5h.A04;
            if (!z8 && enumC4083MBd == EnumC4083MBd.FETCHED && !zA1W && !z) {
                z2 = listA07.isEmpty() ? false : true;
            }
            r98.A09(1285452706, 0);
            2np r9 = C6564NMm.A00(r98, 162);
            r98.A09(1194328022, 0);
            2Vw.A00(r98, new C6524NKy(24, r9, this, z2), new Object[]{null, this.A04, Boolean.valueOf(z2)});
            r98.A07();
            r98.A09(1194328023, 0);
            2Vw.A00(r98, C6562NMk.A04(r9, 0), new Object[]{Unit.INSTANCE});
            r98.A07();
            csz.A0o(context);
            float fA00 = fA02 / 18m.A00(context);
            float fA03 = AbstractC5346Mmq.A02(r98, MGW.A0T);
            if (fA03 <= 0.0f) {
                fA03 = (fA00 - 12.0f) - 41.0f;
            }
            long jA0c = 2J6.A0c(8.0f);
            double dFzs = r98.Fzs(jA0c);
            if (z8) {
                C4843Mca c4843Mca = (C4843Mca) QJb.A0y(listA07);
                if (c4843Mca == null) {
                    return AbstractC1600L6t.A0P();
                }
                1Rt r10 = 2QR.A07(Fv6.A0c(Fv3.A0T(), 1S9.A06(jA010), jA07), C6615NOm.A04(r98, this, 128), 0.0f, 0.0f);
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(A03(r98, r86, r87, c4843Mca, null, fA00));
                return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            20X r11 = 1Rt.A02;
            2JS r22 = 2JS.A04;
            1Rt r7 = 2QL.A0R(r11, r22);
            boolean z9 = this.A0H;
            1Rt r71 = AbstractC1603L6w.A0J(r11, 2J6.A0d(8)).A00(2QR.A06(2QR.A07(Fv6.A0c(2H1.A09(z9 ? 2H1.A01(Fv5.A0P(r7, fA00)) : 2H1.A02(r7), jA03), 1S9.A06(jA010), jA07), new NNW(7, r98, r9, r82, this, listA07, z2), 0.0f, 0.0f), C6612NOj.A03(r9, 131), 0.0f, 0.0f));
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r20 = 2H1.A08(r11, 100.0f).A00(z9 ? 2H1.A00(r11) : 2H1.A09(r11, jA03));
            if (z9) {
                1Rt r3 = AbstractC5346Mmq.A0H(r98, r20, MGY.A3K, null);
                AU4 au4 = AU3.A00;
                r20 = Fv6.A0U(r3, jA08);
            }
            ArrayList arrayListA0z3 = 001.A0z();
            if (zA0P) {
                if (z) {
                    int i = 0;
                    1Rt r4 = 2QL.A0C(2QL.A06(r11), Fv8.A0o());
                    Float fValueOf = Float.valueOf(100.0f);
                    1Rt r5 = 2H1.A08(r4, 100.0f);
                    boolean z10 = this.A0H;
                    1Rt r37 = r5.A00(z10 ? 2H1.A00(r11) : 2H1.A09(r11, jA03));
                    ArrayList arrayListA0z4 = 001.A0z();
                    1S9 r6 = z10 ? null : 1S9.A06(jA03);
                    float[] fArr = new float[8];
                    do {
                        fArr[i] = Fv3.A00(r98, jA08);
                        i++;
                    } while (i < 8);
                    AbstractC1601L6u.A1T(null, r6, fValueOf, arrayListA0z4, fArr);
                    arrayListA0z3.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    1Rt r8 = 2H1.A08(2QL.A0C(2QL.A06(r11), Fv8.A0o()), 100.0f);
                    if (this.A0H) {
                        r1 = 2H1.A00(r11);
                    } else {
                        r1 = 2H1.A09(r11, jA03);
                    }
                    1Rt r38 = r8.A00(r1);
                    2JR r42 = 2JR.A03;
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A02, GqK.A00, 2ZT.A0I(r98, 2132029536), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    arrayListA0z3.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r22, r42, (5tT) null, (String) null, arrayListA0z5, false));
                }
            } else if (z) {
                1Rt r12 = 2H1.A08(2QL.A0C(2QL.A06(r11), Fv8.A0o()), 100.0f);
                if (this.A0H) {
                    r1 = 2H1.A00(r11);
                } else {
                    r1 = 2H1.A09(r11, jA03);
                }
                1Rt r39 = r12.A00(r1);
                2JR r43 = 2JR.A03;
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A02, GqK.A00, 2ZT.A0I(r98, 2132029536), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z3.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r22, r43, (5tT) null, (String) null, arrayListA0z6, false));
            }
            if (!zA1W) {
                if (z7) {
                    java.util.Map map = (java.util.Map) r82.getValue();
                    boolean zA03 = AbstractC5253Mkf.A03(r98);
                    boolean zA0P2 = AbstractC5346Mmq.A0P(r98, MGU.A0I);
                    if (zA0P2) {
                        iA06 = AbstractC5346Mmq.A06(r98, MGY.A06, null);
                        int iA08 = AbstractC5346Mmq.A06(r98, MGY.A12, null);
                        iA07 = AbstractC5346Mmq.A06(r98, MGY.A15, null);
                        mp8 = new MP8();
                        mp8.A00 = iA08;
                        mp8.A01 = iA06;
                    } else {
                        iA06 = AbstractC5346Mmq.A06(r98, MGY.A3K, null);
                        iA07 = AbstractC5346Mmq.A06(r98, MGY.A2d, null);
                        mp8 = new MP8();
                        mp8.A00 = iA06;
                        mp8.A01 = iA07;
                    }
                    mp8.A02 = iA07;
                    mp8.A03 = iA06;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LinkedHashMap linkedHashMapA05 = C5337Mmh.A05(map);
                    Hq8 hq8 = this.A01;
                    int i2 = mp8.A00;
                    int i3 = mp8.A01;
                    int i4 = mp8.A02;
                    int i5 = mp8.A03;
                    Integer num = (Integer) r74.getValue();
                    Integer num2 = (Integer) r74.getValue();
                    float fA01 = Fv3.A00(r98, jA08);
                    1Rt r310 = 20Y.A0b(r11, true);
                    C4812Mc4 c4812Mc4 = this.A03;
                    if (c4812Mc4 != null) {
                        z3 = c4812Mc4.A02;
                    }
                    boolean z11 = !z3;
                    if (c4812Mc4 == null || c4812Mc4.A01 != 1) {
                        z4 = false;
                        if (c4812Mc4 == null) {
                            z5 = false;
                            z6 = false;
                        } else {
                            z5 = c4812Mc4.A03;
                            z6 = c4812Mc4.A05;
                        }
                    } else {
                        z4 = true;
                        if (this.A0E == null) {
                            z4 = false;
                            if (c4812Mc4 == null) {
                                z5 = false;
                                z6 = false;
                            } else {
                                z5 = c4812Mc4.A03;
                                z6 = c4812Mc4.A05;
                            }
                        } else {
                            z5 = c4812Mc4.A03;
                            z6 = c4812Mc4.A05;
                        }
                    }
                    arrayListA0z3.add(new C3691LxB(r310, hq8, null, Float.valueOf(fA01), num2, num, Integer.valueOf(i4), Integer.valueOf(i5), null, listA07, linkedHashMapA05, C6563NMl.A03(r33, 167), this.A08, this.A09, new C6605NOc(19, r32, this, r98), new NPB(r98, r74, r75, r35, this, listA07, dFzs, 1), i2, i3, 8388659, 8, 8, 0, zA03, z11, z4, zA0P2, z5, z6, this.A0F, this.A0L));
                    if (this.A0K && !listA07.isEmpty()) {
                        NCX ncx = new NCX(fumVarA12);
                        java.util.Map map2 = (java.util.Map) r82.getValue();
                        int i6 = 0;
                        1Rt r60 = 20Y.A0c(Fv6.A0X(Fv6.A0J(2H1.A08(2QL.A08(2QL.A06(r11), 1S9.A06(jA0c)), 100.0f), (18m.A1b(this.A0A) ? 104.0f : AbstractC5346Mmq.A02(r98, 18m.A1b(this.A05) ? MGW.A0M : MGW.A0Q)) + 8.0f), 2J6.A0O()), false);
                        2JR r65 = 2JR.A03;
                        ArrayList arrayListA0z7 = 001.A0z();
                        8ej r26 = AbstractC1603L6w.A0R(r98, 1S9.A06(jA0c), Double.doubleToRawLongBits(8.0d));
                        WFb wFb = new WFb();
                        2As r30 = 2As.A03;
                        Integer numA0v = AbstractC1600L6t.A0v();
                        C6644NPp c6644NPp = new C6644NPp(3, listA07, r98, r75, this, r74);
                        long jA011 = ANS.A07();
                        04s r13 = r2.A03.A01;
                        XTE xte = r13.A06;
                        boolean z12 = r13.A0O;
                        boolean z13 = r13.A0g;
                        Integer num3 = 0Rv.A00;
                        8ek r14 = Fv3.A0b(r2);
                        for (Object obj : listA07) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            C4843Mca c4843Mca2 = (C4843Mca) obj;
                            String str = c4843Mca2.A0B;
                            8ek.A02(A03(r14, r86, r87, c4843Mca2, str != null ? (C4849Mcg) map2.get(str) : null, fA03), r14, Integer.valueOf(i6));
                            i6 = i7;
                        }
                        arrayListA0z7.add(new 8er((6C6) null, r26, (5yA) null, (9S6) null, (2Cj) null, r11, (2rI) null, ncx, 9Pv.A04(wFb, r2, xte, r30, Integer.MAX_VALUE, AbstractC1601L6u.A03(r2, 1, jA011), z12, z13), r14.A01, r35, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, true, (Integer) null, numA0v, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, c6644NPp, (1X4) null, true, true, true, true, false));
                        arrayListA0z3.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r65, (5tT) null, (String) null, arrayListA0z7, false));
                    }
                    if (this.A07 != null && AbstractC5346Mmq.A0P(r98, MGU.A0H)) {
                        int iA09 = AbstractC5346Mmq.A06(r98, MGY.A3K, null);
                        Drawable drawableA0E = AbstractC5346Mmq.A0E(r98, 7HS.A2I, Integer.valueOf(AbstractC5346Mmq.A06(r98, MGY.A2d, null)));
                        GradientDrawable gradientDrawableA08 = Fv4.A08(1);
                        gradientDrawableA08.setColor(iA09);
                        1Rt r24 = C6615NOm.A01(Fv7.A0a(20Y.A0K(AbstractC1602L6v.A0Z(gradientDrawableA08, Fv8.A0T(2QL.A06(r11), 2J6.A0U()), 2J6.A0P()), 2J6.A0O()), 2ZT.A0I(r98, 2132029535)), r98, this, 127);
                        2JR r31 = 2JR.A03;
                        ArrayList arrayListA0z8 = 001.A0z();
                        Fv4.A0v(drawableA0E, Fv4.A0S(r11, 2J6.A0W()), arrayListA0z8);
                        r0 = new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, r31, (5tT) null, (String) null, arrayListA0z8, false);
                    }
                }
                arrayListA0z2.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            1Rt r46 = 2H1.A08(r11, 100.0f).A00(this.A0H ? 2H1.A00(r11) : 2H1.A09(r11, jA03));
            2JR r51 = 2JR.A03;
            ArrayList arrayListA0z9 = 001.A0z();
            arrayListA0z9.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A02, GqK.A00, 2ZT.A0I(r98, 2132029591), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            r0 = new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, r22, r51, (5tT) null, (String) null, arrayListA0z9, false);
            arrayListA0z3.add(r0);
            arrayListA0z2.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r98.A07();
            throw th;
        }
    }
}
