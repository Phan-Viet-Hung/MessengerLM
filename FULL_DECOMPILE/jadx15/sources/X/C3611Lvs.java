package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3611Lvs extends 1NX {
    public int A00;
    public E7v A01;
    public Dwh A02;
    public Ead A03;
    public 1Rt A04;
    public Function1 A05;
    public boolean A06;

    public static final Drawable A03(65P r1, int i, int i2) {
        Drawable drawableMutate;
        Drawable drawableA0G = 2ZT.A0G(r1, Integer.valueOf(i));
        if (drawableA0G == null || (drawableMutate = drawableA0G.mutate()) == null) {
            return null;
        }
        AbstractC1602L6v.A1A(drawableMutate, i2);
        return drawableMutate;
    }

    private final 2JV A04(1Rt r22) {
        Float fValueOf;
        E7v e7v = this.A01;
        csz.A0q(e7v, 0);
        if (!e7v.A0E || e7v.A0F) {
            fValueOf = null;
            if (!this.A02.A0I) {
                return null;
            }
        } else {
            int iMax = Math.max(e7v.A00, 5);
            if (iMax > 100) {
                iMax = 100;
            }
            fValueOf = Float.valueOf(iMax / 100.0f);
        }
        Dwh dwh = this.A02;
        long jA04 = Fv3.A04(dwh.A08);
        1Rt r2 = 20Y.A0S(2H1.A09(r22, jA04), "iab_header_progress_track");
        if (fValueOf != null) {
            r2 = 20Y.A0G(r2, dwh.A0F.A09);
        }
        ArrayList arrayListA0z = 001.A0z();
        if (fValueOf != null) {
            20X r7 = 1Rt.A02;
            arrayListA0z.add(new 2JV(20Y.A0S(20Y.A0G(2H1.A09(2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null), jA04), dwh.A0F.A08), "iab_header_progress"), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            float fFloatValue = fValueOf.floatValue();
            if (fFloatValue < 1.0f) {
                arrayListA0z.add(new 2JV(2QL.A0Q(r7, (1S9) null, Float.valueOf(1.0f - fFloatValue), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
        }
        return 7Bs.A0L(r2, arrayListA0z, false);
    }

    private final 2Km A05(Drawable drawable, 65P r8, 1Rt r9, Integer num, Function0 function0, int i, boolean z) {
        boolean z2;
        float fA01;
        if (!z || drawable == null) {
            return null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            z2 = this.A02.A0I;
            fA01 = AbstractC1600L6t.A01((z2 ? 36 : 48) - iIntValue);
        } else {
            z2 = this.A02.A0I;
            fA01 = z2 ? 8 : 12;
        }
        20X r3 = 1Rt.A02;
        int i2 = z2 ? 36 : 48;
        1Rt r0 = r9.A00(C6610NOh.A00(20Y.A0O(2H1.A0W(Fv7.A0X(r3, i2), Fv7.A0w(fA01)), Fv7.A0x((48 - i2) / 2)), function0, 1));
        if (this.A02.A0I) {
            float fA00 = 12.0f * 18m.A00(Fv3.A05(r8));
            LA2 la2 = new LA2();
            la2.A01 = 788529151;
            la2.A02 = -16777216;
            la2.A00 = fA00;
            la2.A03 = AbstractC1600L6t.A0F(1);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r0 = 20Y.A02(la2, r0);
        }
        Ead ead = this.A03;
        if (ead != null) {
            r0 = Fv4.A0N(ead.A05, 5H5.A00(ead.A07, r0));
        }
        if (i != 0) {
            r0 = Fv4.A0V(r0, r8, i);
        }
        return 2ZU.A01(drawable, r0);
    }

    public static final void A06(EJH ejh, C3611Lvs c3611Lvs) {
        Function1 function1 = c3611Lvs.A05;
        Ead ead = c3611Lvs.A03;
        if (ead != null) {
            float fA03 = 1.0f - (1Zw.A03(ead.A00, 0.0f, 1.0f) / 0.6f);
            if (fA03 < 0.0f || fA03 <= 0.0f) {
                ejh = C1799LFr.A00;
            }
        }
        function1.invoke(ejh);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:104:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:114:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:117:0x0414  */
    /* JADX WARN: Code duplicated, block: B:119:0x0419  */
    /* JADX WARN: Code duplicated, block: B:125:0x043a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0455  */
    /* JADX WARN: Code duplicated, block: B:131:0x0474  */
    /* JADX WARN: Code duplicated, block: B:133:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:139:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:142:0x04db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x020e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0215  */
    /* JADX WARN: Code duplicated, block: B:73:0x0263 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0265  */
    /* JADX WARN: Code duplicated, block: B:77:0x0272  */
    /* JADX WARN: Code duplicated, block: B:86:0x032c  */
    /* JADX WARN: Code duplicated, block: B:89:0x035c  */
    /* JADX WARN: Code duplicated, block: B:98:0x039a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r87v0, types: [X.Lvs, java.lang.Object] */
    public 1Jx render(2Gk r88) {
        int i;
        int iA00;
        Integer numValueOf;
        Drawable drawableA07;
        boolean z;
        DvW dvW;
        Object objA06;
        1Rt r4;
        int iIntValue;
        1Rt r22;
        Ead ead;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        1Rt r19;
        Dwh dwh;
        EO8 eo8;
        ArrayList arrayListA0z3;
        E7v e7v;
        Integer num;
        ArrayList arrayListA0z4;
        int i2;
        int i3;
        int i4;
        1Rt r32;
        String str;
        2Km r5;
        2Km r6;
        boolean z2;
        2Km r7;
        1Rt r8;
        boolean z3;
        2Km r3;
        2JV r1;
        E7v e7v2;
        boolean z4;
        2Km r2;
        E7v e7v3;
        2JV r9;
        int i5;
        int i6;
        int iA06;
        Ead ead2;
        1Rt r10;
        int i7;
        csz.A0q(r88, 0);
        E7v e7v4 = this.A01;
        Integer num2 = e7v4.A06;
        Dwh dwh2 = this.A02;
        EO8 eo9 = dwh2.A0F;
        csz.A0o(eo9);
        int i8 = eo9.A02;
        int i9 = eo9.A04;
        int i10 = eo9.A03;
        if (num2 != null) {
            i8 = i10;
            if (MQX.A00(num2)) {
                i8 = i9;
            }
        }
        int iA07 = 7Br.A07(e7v4.A01, 0);
        try {
            if (iA07 == 1) {
                i = dwh2.A0D.A02;
            } else {
                if (iA07 != 3) {
                    if (iA07 != 5) {
                        iA00 = 0;
                    } else {
                        i = dwh2.A0D.A08;
                    }
                    r88.A09(-125149680, 0);
                    C2514LdP c2514LdP = dwh2.A0D;
                    Integer numValueOf2 = Integer.valueOf(c2514LdP.A00);
                    numValueOf = Integer.valueOf(i8);
                    Drawable drawableA08 = Fv6.A07(r88, new NMI(i8, 0, r88, (Object) this), new Object[]{numValueOf2, numValueOf});
                    r88.A09(-125149679, 0);
                    Drawable drawableA06 = Fv6.A06(r88, new NMI(i8, 3, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP.A07), numValueOf});
                    r88.A09(-125149678, 0);
                    drawableA07 = Fv6.A07(r88, new NMM(this, iA00, r88, i8, 0), new Object[]{Integer.valueOf(iA00), numValueOf});
                    z = dwh2.A0I;
                    int i11 = z ? 16 : 0;
                    int i12 = (this.A02.A0I ? 36 : 48) + i11 + (z ? 8 : 0);
                    dvW = e7v4.A03;
                    r88.A09(-125149677, 0);
                    Drawable drawableA09 = Fv6.A06(r88, new NMI(i8, 1, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP.A05), numValueOf});
                    r88.A09(-125149676, 0);
                    Drawable drawableA010 = Fv6.A06(r88, new NMI(i8, 2, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP.A06), numValueOf});
                    objA06 = null;
                    if (dvW != null) {
                        boolean zA1T = 001.A1T(num2);
                        if (dvW.A04 || (zA1T && dvW.A05)) {
                            objA06 = numValueOf;
                        }
                        r88.A08(-125149675);
                        Object obj = objA06;
                        objA06 = Fv6.A06(r88, L7M.A00(dvW, this, obj, r88, 0), new Object[]{Integer.valueOf(dvW.A01), obj});
                    }
                    float fA00 = this.A00 / Fv8.A00(r88);
                    1Rt r11 = this.A04;
                    r4 = 1Rt.A02;
                    int i13 = dwh2.A04;
                    1Rt r12 = Fv6.A0J(r4, i13 + fA00);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = eo9.A00;
                    }
                    r22 = r11.A00(2H1.A0S(20Y.A0G(r12, iIntValue), Fv7.A0w(fA00)));
                    ead = this.A03;
                    if (ead != null) {
                        r22 = C6610NOh.A00(r22, this, 2);
                    }
                    arrayListA0z = 001.A0z();
                    1Rt r55 = Fv6.A0K(r4, i13);
                    2JR r43 = 2JR.A03;
                    arrayListA0z2 = 001.A0z();
                    2JS r20 = 2JS.A04;
                    r19 = 20Y.A0S(2H1.A0U(2QL.A0R(r4, r20), Fv6.A0u(96)), "iab_header_centre");
                    if (ead != null) {
                        r19 = 5H5.A06(ead.A06, r19);
                    }
                    ArrayList arrayListA0z5 = 001.A0z();
                    dwh = this.A02;
                    eo8 = dwh.A0F;
                    1Rt r45 = 20Y.A0S(20Y.A0T(r4, new FfY((Object) this, 26)), "iab_header_centre_content");
                    arrayListA0z3 = 001.A0z();
                    e7v = this.A01;
                    num = e7v.A05;
                    if (num != null) {
                        num.intValue();
                    }
                    arrayListA0z4 = 001.A0z();
                    if (drawableA07 != null) {
                        r10 = 20Y.A0T(2QL.A0Q(2H1.A0M(Fv4.A0S(r4, 2J6.A0E()), Fv5.A0r()), (1S9) null, (Float) null, ANR.A0i(), (Float) null), new FfY((Object) this, 27));
                        if (7Br.A07(e7v.A01, 0) == 1) {
                            i7 = dwh.A0A;
                        } else {
                            i7 = dwh.A09;
                        }
                        if (i7 != 0) {
                            r10 = Fv4.A0V(r10, r88, i7);
                        }
                        Fv4.A0v(drawableA07, r10, arrayListA0z4);
                    }
                    String str2 = e7v.A07;
                    csz.A0q(eo8, 1);
                    i2 = eo8.A05;
                    i3 = eo8.A07;
                    i4 = eo8.A06;
                    if (num2 != null) {
                        i2 = i4;
                        if (MQX.A00(num2)) {
                            i2 = i3;
                        }
                    }
                    arrayListA0z4.add(8hY.A0G(TextUtils.TruncateAt.END, r88, (1Rt) null, str2, i2, ANS.A1R(dwh.A03, 600) ? 1 : 0, -1064990, 2J6.A0b(dwh.A02)));
                    r32 = r4;
                    arrayListA0z3.add(new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    str = e7v.A08;
                    if (str.length() > 0) {
                        if (num2 == null) {
                            iA06 = eo8.A0A;
                        } else {
                            i5 = eo8.A07;
                            i6 = eo8.A06;
                            if (MQX.A00(num2)) {
                                i6 = i5;
                            }
                            iA06 = 1xk.A06(i6, 20T.A01(127.5f));
                        }
                        long jA0b = 2J6.A0b(dwh.A0B);
                        ead2 = this.A03;
                        if (ead2 != null) {
                            r32 = 3FT.A01(5H5.A00(ead2.A07, r4), new C5898MxL(ead2), 001.A1Z(this.A01.A08, this.A02.A0B));
                        }
                        arrayListA0z3.add(8hY.A0Q(r88, r32, str, iA06, -1064992, jA0b));
                    }
                    if (dwh.A0I && (r9 = A04(2QL.A01(r4))) != null) {
                        arrayListA0z3.add(r9);
                    }
                    arrayListA0z5.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, r20, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                    arrayListA0z2.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, r43, (5tT) null, (String) null, arrayListA0z5, false));
                    int i14 = dwh2.A00;
                    1Rt r13 = 2QL.A06(2QL.A0R(r4, r20));
                    long jA04 = Fv3.A04(i11);
                    1Rt r60 = 20Y.A0S(2QL.A0D(r13, 1S9.A06(jA04)), "iab_header_close");
                    E7v e7v5 = this.A01;
                    Set set = E7v.A0G;
                    r5 = A05(drawableA08, r88, r60, null, new Fe3((Object) this, 87), i14, !(!set.contains(e7v5.A04)));
                    if (r5 != null) {
                        arrayListA0z2.add(r5);
                    }
                    r6 = A05(drawableA06, r88, 2QL.A0B(2QL.A06(2QL.A0R(r4, r20)), 1S9.A06(jA04)), null, new Fe3((Object) this, 88), dwh2.A07, true);
                    if (r6 != null) {
                        arrayListA0z2.add(r6);
                    }
                    int i15 = dwh2.A05;
                    1Rt r14 = 2QL.A06(2QL.A0R(r4, r20));
                    long jA05 = Fv3.A04(i12);
                    1Rt r74 = 20Y.A0S(2QL.A0D(r14, 1S9.A06(jA05)), "iab_header_nav_back");
                    if (!this.A02.A0I && this.A06) {
                        E7v e7v6 = this.A01;
                        if (e7v6.A09) {
                            z2 = set.contains(e7v6.A04) ^ true ? false : true;
                        }
                    }
                    r7 = A05(drawableA09, r88, r74, null, new Fe3((Object) this, 89), i15, z2);
                    if (r7 != null) {
                        arrayListA0z2.add(r7);
                    }
                    r8 = 2QL.A0B(2QL.A06(2QL.A0R(r4, r20)), 1S9.A06(jA05));
                    int i16 = dwh2.A06;
                    1Rt r81 = 20Y.A0S(r8, "iab_header_nav_forward");
                    if (this.A02.A0I) {
                        e7v3 = this.A01;
                        if (e7v3.A0A || (!set.contains(e7v3.A04))) {
                            z3 = false;
                        } else {
                            E7v e7v7 = this.A01;
                            if (e7v7.A03 == null || !e7v7.A0C || (!set.contains(e7v7.A04))) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    r3 = A05(drawableA010, r88, r81, null, new Fe3((Object) this, 90), i16, z3);
                    if (r3 != null) {
                        arrayListA0z2.add(r3);
                    }
                    if (dvW != null) {
                        int i17 = dvW.A00;
                        1Rt r31 = 20Y.A0S(r8, "iab_header_feature");
                        Integer num3 = dvW.A03;
                        e7v2 = this.A01;
                        if (e7v2.A03 == null && e7v2.A0C) {
                            z4 = set.contains(e7v2.A04) ^ true ? false : true;
                        }
                        r2 = A05(objA06, r88, r31, num3, new Di3(dvW, (Object) this, 3), i17, z4);
                        if (r2 != null) {
                            arrayListA0z2.add(r2);
                        }
                    }
                    arrayListA0z.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r43, (5tT) null, (String) null, arrayListA0z2, false));
                    if (!z) {
                        int i18 = eo9.A01;
                        1Rt r15 = 2QL.A06(r4);
                        long jA07 = ANS.A07();
                        r1 = A04(AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r4, new Ga0(20Y.A0S(AbstractC1603L6w.A0I(r15, jA07), "iab_header_divider"), i18, 9221401712017801217L), arrayListA0z), jA07));
                        if (r1 != null) {
                            arrayListA0z.add(r1);
                        }
                    }
                    return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                i = dwh2.A0D.A01;
            }
            C2514LdP c2514LdP2 = dwh2.A0D;
            Integer numValueOf3 = Integer.valueOf(c2514LdP2.A00);
            numValueOf = Integer.valueOf(i8);
            Drawable drawableA011 = Fv6.A07(r88, new NMI(i8, 0, r88, (Object) this), new Object[]{numValueOf3, numValueOf});
            r88.A09(-125149679, 0);
            Drawable drawableA012 = Fv6.A06(r88, new NMI(i8, 3, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP2.A07), numValueOf});
            r88.A09(-125149678, 0);
            drawableA07 = Fv6.A07(r88, new NMM(this, iA00, r88, i8, 0), new Object[]{Integer.valueOf(iA00), numValueOf});
            z = dwh2.A0I;
            if (z) {
            }
            int i19 = (this.A02.A0I ? 36 : 48) + i11 + (z ? 8 : 0);
            dvW = e7v4.A03;
            r88.A09(-125149677, 0);
            Drawable drawableA013 = Fv6.A06(r88, new NMI(i8, 1, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP2.A05), numValueOf});
            r88.A09(-125149676, 0);
            Drawable drawableA014 = Fv6.A06(r88, new NMI(i8, 2, r88, (Object) this), new Object[]{Integer.valueOf(c2514LdP2.A06), numValueOf});
            objA06 = null;
            if (dvW != null) {
                boolean zA1T2 = 001.A1T(num2);
                if (dvW.A04) {
                    objA06 = numValueOf;
                } else {
                    objA06 = numValueOf;
                }
                r88.A08(-125149675);
                Object obj2 = objA06;
                objA06 = Fv6.A06(r88, L7M.A00(dvW, this, obj2, r88, 0), new Object[]{Integer.valueOf(dvW.A01), obj2});
            }
            float fA01 = this.A00 / Fv8.A00(r88);
            1Rt r16 = this.A04;
            r4 = 1Rt.A02;
            int i110 = dwh2.A04;
            1Rt r17 = Fv6.A0J(r4, i110 + fA01);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = eo9.A00;
            }
            r22 = r16.A00(2H1.A0S(20Y.A0G(r17, iIntValue), Fv7.A0w(fA01)));
            ead = this.A03;
            if (ead != null) {
                r22 = C6610NOh.A00(r22, this, 2);
            }
            arrayListA0z = 001.A0z();
            1Rt r56 = Fv6.A0K(r4, i110);
            2JR r44 = 2JR.A03;
            arrayListA0z2 = 001.A0z();
            2JS r21 = 2JS.A04;
            r19 = 20Y.A0S(2H1.A0U(2QL.A0R(r4, r21), Fv6.A0u(96)), "iab_header_centre");
            if (ead != null) {
                r19 = 5H5.A06(ead.A06, r19);
            }
            ArrayList arrayListA0z6 = 001.A0z();
            dwh = this.A02;
            eo8 = dwh.A0F;
            1Rt r46 = 20Y.A0S(20Y.A0T(r4, new FfY((Object) this, 26)), "iab_header_centre_content");
            arrayListA0z3 = 001.A0z();
            e7v = this.A01;
            num = e7v.A05;
            if (num != null) {
                num.intValue();
            }
            arrayListA0z4 = 001.A0z();
            if (drawableA07 != null) {
                r10 = 20Y.A0T(2QL.A0Q(2H1.A0M(Fv4.A0S(r4, 2J6.A0E()), Fv5.A0r()), (1S9) null, (Float) null, ANR.A0i(), (Float) null), new FfY((Object) this, 27));
                if (7Br.A07(e7v.A01, 0) == 1) {
                    i7 = dwh.A0A;
                } else {
                    i7 = dwh.A09;
                }
                if (i7 != 0) {
                    r10 = Fv4.A0V(r10, r88, i7);
                }
                Fv4.A0v(drawableA07, r10, arrayListA0z4);
            }
            String str3 = e7v.A07;
            csz.A0q(eo8, 1);
            i2 = eo8.A05;
            i3 = eo8.A07;
            i4 = eo8.A06;
            if (num2 != null) {
                i2 = i4;
                if (MQX.A00(num2)) {
                    i2 = i3;
                }
            }
            arrayListA0z4.add(8hY.A0G(TextUtils.TruncateAt.END, r88, (1Rt) null, str3, i2, ANS.A1R(dwh.A03, 600) ? 1 : 0, -1064990, 2J6.A0b(dwh.A02)));
            r32 = r4;
            arrayListA0z3.add(new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            str = e7v.A08;
            if (str.length() > 0) {
                if (num2 == null) {
                    iA06 = eo8.A0A;
                } else {
                    i5 = eo8.A07;
                    i6 = eo8.A06;
                    if (MQX.A00(num2)) {
                        i6 = i5;
                    }
                    iA06 = 1xk.A06(i6, 20T.A01(127.5f));
                }
                long jA0b2 = 2J6.A0b(dwh.A0B);
                ead2 = this.A03;
                if (ead2 != null) {
                    r32 = 3FT.A01(5H5.A00(ead2.A07, r4), new C5898MxL(ead2), 001.A1Z(this.A01.A08, this.A02.A0B));
                }
                arrayListA0z3.add(8hY.A0Q(r88, r32, str, iA06, -1064992, jA0b2));
            }
            if (dwh.A0I) {
                arrayListA0z3.add(r9);
            }
            arrayListA0z6.add(new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r44, (5tT) null, (String) null, arrayListA0z6, false));
            int i111 = dwh2.A00;
            1Rt r18 = 2QL.A06(2QL.A0R(r4, r21));
            long jA06 = Fv3.A04(i11);
            1Rt r61 = 20Y.A0S(2QL.A0D(r18, 1S9.A06(jA06)), "iab_header_close");
            E7v e7v8 = this.A01;
            Set set2 = E7v.A0G;
            r5 = A05(drawableA011, r88, r61, null, new Fe3((Object) this, 87), i111, !(!set2.contains(e7v8.A04)));
            if (r5 != null) {
                arrayListA0z2.add(r5);
            }
            r6 = A05(drawableA012, r88, 2QL.A0B(2QL.A06(2QL.A0R(r4, r21)), 1S9.A06(jA06)), null, new Fe3((Object) this, 88), dwh2.A07, true);
            if (r6 != null) {
                arrayListA0z2.add(r6);
            }
            int i112 = dwh2.A05;
            1Rt r110 = 2QL.A06(2QL.A0R(r4, r21));
            long jA08 = Fv3.A04(i19);
            1Rt r75 = 20Y.A0S(2QL.A0D(r110, 1S9.A06(jA08)), "iab_header_nav_back");
            if (!this.A02.A0I) {
            }
            r7 = A05(drawableA013, r88, r75, null, new Fe3((Object) this, 89), i112, z2);
            if (r7 != null) {
                arrayListA0z2.add(r7);
            }
            r8 = 2QL.A0B(2QL.A06(2QL.A0R(r4, r21)), 1S9.A06(jA08));
            int i113 = dwh2.A06;
            1Rt r82 = 20Y.A0S(r8, "iab_header_nav_forward");
            if (this.A02.A0I) {
                e7v3 = this.A01;
                if (e7v3.A0A) {
                    z3 = false;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            r3 = A05(drawableA014, r88, r82, null, new Fe3((Object) this, 90), i113, z3);
            if (r3 != null) {
                arrayListA0z2.add(r3);
            }
            if (dvW != null) {
                int i114 = dvW.A00;
                1Rt r33 = 20Y.A0S(r8, "iab_header_feature");
                Integer num4 = dvW.A03;
                e7v2 = this.A01;
                if (e7v2.A03 == null) {
                }
                r2 = A05(objA06, r88, r33, num4, new Di3(dvW, (Object) this, 3), i114, z4);
                if (r2 != null) {
                    arrayListA0z2.add(r2);
                }
            }
            arrayListA0z.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z2, false));
            if (!z) {
                int i115 = eo9.A01;
                1Rt r111 = 2QL.A06(r4);
                long jA09 = ANS.A07();
                r1 = A04(AbstractC1603L6w.A0I(AbstractC1601L6u.A0X(r4, new Ga0(20Y.A0S(AbstractC1603L6w.A0I(r111, jA09), "iab_header_divider"), i115, 9221401712017801217L), arrayListA0z), jA09));
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
            }
            return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r88.A07();
            throw th;
        }
        iA00 = 4HW.A00(i);
        r88.A09(-125149680, 0);
    }
}
