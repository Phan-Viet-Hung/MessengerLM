package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lw8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3626Lw8 extends 1NX {
    public final CharSequence A00;
    public final CharSequence A01;
    public final CharSequence A02;
    public final Function0 A03;
    public final 1Jx A04;
    public final 1Jx A05;
    public final 1Rt A06;
    public final InterfaceC6998NbR A07;
    public final NT2 A08;
    public final NT2 A09;
    public final String A0A;
    public final String A0B;

    public C3626Lw8(1Jx r2, 1Jx r3, 1Rt r4, InterfaceC6998NbR interfaceC6998NbR, NT2 nt2, NT2 nt3, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str, String str2, Function0 function0) {
        csz.A0q(r4, 14);
        this.A01 = charSequence;
        this.A05 = r2;
        this.A00 = charSequence2;
        this.A04 = r3;
        this.A02 = charSequence3;
        this.A07 = interfaceC6998NbR;
        this.A03 = function0;
        this.A09 = nt2;
        this.A08 = nt3;
        this.A0A = str;
        this.A0B = str2;
        this.A06 = r4;
    }

    public static final 1Rt A03(1Rt r5, C4848Mcf c4848Mcf, String str, String str2, boolean z) {
        1Rt r6 = AbstractC1601L6u.A0T(20Y.A0b(2Jv.A07(2Jv.A09(r5, str2), str), z), c4848Mcf.A05);
        long jA03 = Fv6.A03();
        return 2QL.A0Q(2H1.A0w(r6, 1S9.A06(jA03), Fv7.A0x(c4848Mcf.A07), 1S9.A06(jA03), Fv7.A0x(c4848Mcf.A02)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 2IP A04(1Jx r8, 1Jx r9, 1Jx r10, 1Rt r11, C4848Mcf c4848Mcf) throws 0Up {
        2JS r5;
        2JR r6;
        int iIntValue = c4848Mcf.A0N.intValue();
        if (iIntValue == 0) {
            r5 = 2JS.A07;
        } else if (iIntValue == 1) {
            r5 = 2JS.A04;
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            r5 = 2JS.A06;
        }
        int iIntValue2 = c4848Mcf.A0O.intValue();
        if (iIntValue2 == 0) {
            r6 = 2JR.A06;
        } else if (iIntValue2 == 1) {
            r6 = 2JR.A03;
        } else {
            if (iIntValue2 != 2) {
                throw 18k.A1A();
            }
            r6 = 2JR.A05;
        }
        1Rz r0 = AbstractC1601L6u.A0a(r8);
        r0.A00(r9);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r5, r6, (5tT) null, (String) null, Fv3.A10(r10, r0), false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 2IP A05(1Rt r9, NT2 nt2, Integer num) throws 0Up {
        2JR r6;
        if (nt2 == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            r6 = 2JR.A06;
        } else if (iIntValue == 1) {
            r6 = 2JR.A03;
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            r6 = 2JR.A05;
        }
        1Rt r1 = 2QL.A0Q(r9, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        1Jx r0 = nt2.DYd();
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r6, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final AbstractC4258MIh A06(Integer num, Integer num2) {
        return (num == null || num2 == null) ? C3893M3c.A00 : new M3b(Fv3.A04(num.intValue()), Fv3.A04(num2.intValue()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r33) throws 0Up {
        C3487Ltr c3487Ltr;
        2IP r13;
        int i;
        csz.A0q(r33, 0);
        r33.A09(648919988, 0);
        try {
            C4848Mcf c4848Mcf = (C4848Mcf) AbstractC5253Mkf.A02(r33, this.A07);
            r33.A07();
            C3487Ltr c3487Ltr2 = this.A05;
            if (c3487Ltr2 == null) {
                CharSequence charSequence = this.A01;
                if (charSequence != null) {
                    CharSequence charSequence2 = this.A00;
                    CharSequence charSequence3 = this.A02;
                    if (charSequence2 != null) {
                        i = c4848Mcf.A03;
                    } else {
                        i = charSequence3 != null ? c4848Mcf.A04 : 0;
                    }
                    long jA04 = Fv3.A04(i);
                    AbstractC4258MIh abstractC4258MIhA06 = A06(c4848Mcf.A0H, c4848Mcf.A0G);
                    InterfaceC7000NbT interfaceC7000NbT = c4848Mcf.A0A;
                    Integer num = c4848Mcf.A0I;
                    c3487Ltr2 = new C3487Ltr(null, null, null, 2H1.A0L(1Rt.A02, 1S9.A06(jA04)), 1QN.A07, null, 1RT.A03, interfaceC7000NbT, abstractC4258MIhA06, charSequence, null, null, null, num != null ? num.intValue() : 0, 0, 0, false, false);
                } else {
                    c3487Ltr2 = null;
                }
            }
            C3487Ltr c3487Ltr3 = this.A04;
            if (c3487Ltr3 == null) {
                CharSequence charSequence4 = this.A00;
                if (charSequence4 != null) {
                    long jA05 = Fv3.A04(this.A02 != null ? c4848Mcf.A01 : 0);
                    AbstractC4258MIh abstractC4258MIhA07 = A06(c4848Mcf.A0D, c4848Mcf.A0C);
                    InterfaceC7000NbT interfaceC7000NbT2 = c4848Mcf.A09;
                    Integer num2 = c4848Mcf.A0E;
                    c3487Ltr3 = new C3487Ltr(null, null, null, 2H1.A0L(1Rt.A02, 1S9.A06(jA05)), 1QN.A07, null, 1RT.A03, interfaceC7000NbT2, abstractC4258MIhA07, charSequence4, null, null, null, num2 != null ? num2.intValue() : 0, 0, 0, false, false);
                } else {
                    c3487Ltr3 = null;
                }
            }
            CharSequence charSequence5 = this.A02;
            if (charSequence5 != null) {
                AbstractC4258MIh abstractC4258MIhA08 = A06(c4848Mcf.A0K, c4848Mcf.A0J);
                InterfaceC7000NbT interfaceC7000NbT3 = c4848Mcf.A0B;
                Integer num3 = c4848Mcf.A0L;
                c3487Ltr = new C3487Ltr(null, null, null, null, 1QN.A07, null, 1RT.A03, interfaceC7000NbT3, abstractC4258MIhA08, charSequence5, null, null, null, num3 != null ? num3.intValue() : 0, 0, 0, false, false);
            } else {
                c3487Ltr = null;
            }
            NT2 nt2 = this.A09;
            Integer num4 = c4848Mcf.A0M;
            20X r5 = 1Rt.A02;
            2IP r10 = A05(2H1.A0M(r5, Fv7.A0x(c4848Mcf.A06)), nt2, num4);
            2IP r7 = A05(Fv6.A0V(r5, Double.doubleToRawLongBits(12.0d)), this.A08, c4848Mcf.A0F);
            Function0 function0 = this.A03;
            boolean zA1T = 001.A1T(function0);
            if (r10 == null && r7 == null) {
                r13 = A04(c3487Ltr2, c3487Ltr3, c3487Ltr, A03(this.A06, c4848Mcf, this.A0A, this.A0B, zA1T), c4848Mcf);
            } else {
                1Rt r14 = A03(this.A06, c4848Mcf, this.A0A, this.A0B, zA1T);
                ArrayList arrayListA0v = ANS.A0v(r10);
                Fv6.A1a(A04(c3487Ltr2, c3487Ltr3, c3487Ltr, 2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), c4848Mcf), r7, arrayListA0v);
                r13 = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
            }
            return function0 != null ? AbstractC1600L6t.A0c(r13, r5, c4848Mcf.A08, C1612L7f.A03(this, 51), null) : r13;
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
