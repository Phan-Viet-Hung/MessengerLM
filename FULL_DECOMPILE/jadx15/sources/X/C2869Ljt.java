package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ljt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2869Ljt extends 1NX {
    public MCH A00;
    public Boolean A01;
    public String A02;
    public String A03;

    /* JADX WARN: Code duplicated, block: B:14:0x00c8  */
    public 1Jx render(2Gk r42) {
        int i;
        String strA0J;
        20X r2;
        long jA0G;
        ArrayList arrayListA0z;
        long jA09;
        String str;
        csz.A0q(r42, 0);
        r42.A09(612134566, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r42, MCS.ICON_SECONDARY);
            MCH mch = this.A00;
            if (mch == MCH.CANCELLED) {
                i = 2132019101;
            } else {
                if (!18n.A1U(this.A01)) {
                    String str2 = this.A03;
                    if (str2 != null) {
                        strA0J = 2ZT.A0J(r42, str2, 2132019103);
                    } else if (mch == MCH.OPEN || mch == MCH.TRADING || mch == MCH.CLOSED) {
                        i = 2132019102;
                    } else {
                        strA0J = null;
                    }
                    2JS r18 = 2JS.A04;
                    r2 = 1Rt.A02;
                    jA0G = 2J6.A0G();
                    1Rt r24 = 2H1.A0m(r2, 1S9.A06(jA0G), Fv5.A0o());
                    arrayListA0z = 001.A0z();
                    2JR r19 = 2JR.A03;
                    1Rt r14 = Fv6.A0M(Fv5.A0W(r2, 2J6.A0d(56)), 2J6.A07());
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(C5136Mhb.A00(MWB.A07, 0Rv.A00, iA00, 2J6.A0K()));
                    arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z2, false));
                    String strA0I = 2ZT.A0I(r42, 2132019100);
                    Integer num = 0Rv.A0N;
                    jA09 = 2J6.A09();
                    arrayListA0z.add(AbstractC5293Mln.A04(2H1.A0a(r2, 1S9.A06(jA09), Fv5.A0l()), strA0I, num));
                    str = this.A02;
                    if (str != null && !QJX.A19(str)) {
                        String strA0J2 = 2ZT.A0J(r42, HqB.A0i(str), 2132019105);
                        Integer num2 = 0Rv.A0Y;
                        arrayListA0z.add(AbstractC5293Mln.A02(null, ANS.A0P(Fv6.A0O(r2, jA0G), jA09), 2Qs.A02, MCS.TEXT_SECONDARY, strA0J2, num2, Integer.MAX_VALUE, true));
                    }
                    if (strA0J != null) {
                        Integer num3 = 0Rv.A0Y;
                        arrayListA0z.add(AbstractC5293Mln.A02(null, Fv6.A0O(r2, jA0G), 2Qs.A02, MCS.TEXT_SECONDARY, strA0J, num3, Integer.MAX_VALUE, true));
                    }
                    return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                i = 2132019104;
            }
            strA0J = 2ZT.A0I(r42, i);
            2JS r110 = 2JS.A04;
            r2 = 1Rt.A02;
            jA0G = 2J6.A0G();
            1Rt r25 = 2H1.A0m(r2, 1S9.A06(jA0G), Fv5.A0o());
            arrayListA0z = 001.A0z();
            2JR r111 = 2JR.A03;
            1Rt r15 = Fv6.A0M(Fv5.A0W(r2, 2J6.A0d(56)), 2J6.A07());
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(C5136Mhb.A00(MWB.A07, 0Rv.A00, iA00, 2J6.A0K()));
            arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r110, r111, (5tT) null, (String) null, arrayListA0z3, false));
            String strA0I2 = 2ZT.A0I(r42, 2132019100);
            Integer num4 = 0Rv.A0N;
            jA09 = 2J6.A09();
            arrayListA0z.add(AbstractC5293Mln.A04(2H1.A0a(r2, 1S9.A06(jA09), Fv5.A0l()), strA0I2, num4));
            str = this.A02;
            if (str != null) {
                String strA0J3 = 2ZT.A0J(r42, HqB.A0i(str), 2132019105);
                Integer num5 = 0Rv.A0Y;
                arrayListA0z.add(AbstractC5293Mln.A02(null, ANS.A0P(Fv6.A0O(r2, jA0G), jA09), 2Qs.A02, MCS.TEXT_SECONDARY, strA0J3, num5, Integer.MAX_VALUE, true));
            }
            if (strA0J != null) {
                Integer num6 = 0Rv.A0Y;
                arrayListA0z.add(AbstractC5293Mln.A02(null, Fv6.A0O(r2, jA0G), 2Qs.A02, MCS.TEXT_SECONDARY, strA0J, num6, Integer.MAX_VALUE, true));
            }
            return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r110, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
