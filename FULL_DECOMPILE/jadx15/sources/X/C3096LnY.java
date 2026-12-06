package X;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3096LnY extends 1NX {
    public 1Jx A00;
    public LDC A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Code duplicated, block: B:27:0x0236  */
    /* JADX WARN: Code duplicated, block: B:38:0x0302  */
    /* JADX WARN: Code duplicated, block: B:45:0x0323  */
    public 1Jx render(2Gk r97) {
        String strA0o;
        boolean z;
        boolean z2;
        csz.A0q(r97, 0);
        r97.A09(2137468600, 0);
        try {
            LDC ldc = this.A01;
            C5290Mle c5290Mle = (C5290Mle) 4a9.A01(r97, ldc.A08);
            r97.A07();
            int iA06 = AbstractC5346Mmq.A06(r97, MGY.A3K, null);
            r97.A09(2137468601, 0);
            Function1 function1A0r = Fv4.A0r(r97, C6609NOg.A01(this, 42));
            r97.A09(2137468602, 0);
            Function0 function0A11 = Fv3.A11(r97, C6562NMk.A04(this, 150));
            r97.A09(2137468603, 0);
            Function0 function0A12 = Fv3.A11(r97, C6562NMk.A04(this, 151));
            MDR mdr = c5290Mle.A01;
            MDR mdr2 = MDR.MONTHLY;
            String strA0I = mdr == mdr2 ? 2ZT.A0I(r97, 2132039756) : 2ZT.A0I(r97, mdr.displayNameRes);
            String str = c5290Mle.A05;
            String strA0y = Fv5.A0y(r97, AbstractC1601L6u.A0x(str), 200, 2132039770);
            20X r5 = 1Rt.A02;
            1Rt r86 = 20Y.A0G(2H1.A00(r5), iA06);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r2 = this.A00;
            if (r2 != null) {
                arrayListA0z.add(r2);
            }
            1Rt r27 = 2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            long jA07 = ANS.A07();
            6C6 r22 = 8et.A0U;
            1PS r1 = r97.A0D;
            04s r3 = r1.A03.A01;
            XTE xte = r3.A06;
            boolean z3 = r3.A0O;
            boolean z4 = r3.A0g;
            Integer num = 0Rv.A00;
            8ek r4 = Fv3.A0b(r1);
            String str2 = c5290Mle.A04;
            Function0 function0 = this.A02;
            csz.A0q(str2, 0);
            csz.A0q(function0, 1);
            C2729Lhd c2729Lhd = new C2729Lhd();
            c2729Lhd.A00 = str2;
            c2729Lhd.A01 = function0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2729Lhd, r4, "avatar");
            String strA0I2 = 2ZT.A0I(r4, 2132039772);
            MGV mgv = MGV.A05;
            MGY mgy = MGY.A2p;
            long jA0G = 2J6.A0G();
            1Rt r50 = Fv6.A0M(Fv6.A0O(r5, jA0G), jA0G);
            1QN r51 = 1QN.A07;
            1RT r53 = 1RT.A03;
            GqK gqK = GqK.A00;
            8ek.A02(new C3489Ltt(null, null, r50, r51, null, r53, mgy, mgv, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false), r4, "description");
            csz.A0q(function1A0r, 1);
            C2730Lhe c2730Lhe = new C2730Lhe();
            c2730Lhe.A00 = str;
            c2730Lhe.A01 = function1A0r;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2730Lhe, r4, "topic_input");
            1QN r64 = 1QN.A05;
            long jA0K = 2J6.A0K();
            8ek.A02(new C3489Ltt(null, null, Fv6.A0M(Fv6.A0O(r5, jA0K), 2J6.A07()), r64, null, r53, mgy, mgv, gqK, strA0y, null, null, null, null, null, 0, 0, 0, false, false, false, false), r4, "char_count");
            8ek.A02(new C3489Ltt(null, null, 2H1.A0a(Fv6.A0h(r5, 1S9.A06(jA0G), 1S9.A06(jA0K), jA0G), 1S9.A06(jA0G), Fv5.A0u()), r51, null, r53, mgy, MGV.A03, gqK, 2ZT.A0I(r4, 2132039776), null, null, null, null, null, 0, 0, 0, false, false, false, false), r4, "send_updates_header");
            String strA0I3 = 2ZT.A0I(r4, 2132039773);
            Function0 function1 = this.A04;
            csz.A0o(strA0I);
            csz.A0f(function1);
            C2827LjD c2827LjD = new C2827LjD();
            c2827LjD.A00 = strA0I3;
            c2827LjD.A01 = strA0I;
            c2827LjD.A02 = function1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2827LjD, r4, "frequency_row");
            8ek.A02(new 2JV(AbstractC5346Mmq.A0H(r4, Fv6.A0L(Fv5.A0U(r5, 1), jA0G), MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r4, "frequency_time_divider");
            String strA0I4 = mdr == MDR.DAILY ? 2ZT.A0I(r4, 2132039775) : 2ZT.A0I(r4, 2132039777);
            MDR mdr3 = ((C5290Mle) ldc.A06.getValue()).A01;
            if (mdr3 == MDR.WEEKLY || mdr3 == mdr2) {
                Long l = c5290Mle.A03;
                if (l == null) {
                    strA0o = "Today, 9:00 AM";
                } else {
                    Calendar calendar = Calendar.getInstance();
                    long jLongValue = l.longValue();
                    calendar.setTimeInMillis(jLongValue);
                    Calendar calendar2 = Calendar.getInstance();
                    strA0o = 0SF.A0o((calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? "Today" : AbstractC1604L6x.A0k("MMM d", Locale.US, jLongValue), ", ", AbstractC1604L6x.A0k("h:mm a", Locale.US, jLongValue));
                }
            } else {
                Long l2 = c5290Mle.A02;
                if (l2 != null) {
                    strA0o = AbstractC1604L6x.A0k("h:mm a", Locale.US, l2.longValue());
                    if (strA0o == null) {
                        strA0o = "9:00 AM";
                    }
                } else {
                    strA0o = "9:00 AM";
                }
            }
            Function0 function2 = this.A05;
            csz.A0o(strA0o);
            csz.A0f(function2);
            C2827LjD c2827LjD2 = new C2827LjD();
            c2827LjD2.A00 = strA0I4;
            c2827LjD2.A01 = strA0o;
            c2827LjD2.A02 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2827LjD2, r4, "time_row");
            if (this.A06) {
                csz.A0q(function0A12, 0);
                C2651LgN c2651LgN = new C2651LgN();
                c2651LgN.A00 = function0A12;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A02(c2651LgN, r4, "delete_row");
            }
            8ek.A02(new 2IP(Fv5.A0U(r5, 80), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r4, "spacer");
            1Rt r9 = 2H1.A0s(r5, AbstractC1601L6u.A0i(new 8er(r22, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r27, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z3, z4), r4.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false), arrayListA0z, jA0G), Fv5.A0t(), Fv5.A0o());
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I5 = this.A07 ? 2ZT.A0I(r97, 2132039793) : 2ZT.A0I(r97, 2132039771);
            Integer num2 = 0Rv.A01;
            Integer num3 = ldc.A02;
            if (num3 != num2) {
                z = num3 == 0Rv.A0C;
            }
            Yoq yoq = ldc.A06;
            if (z || !QJX.A19(((C5290Mle) yoq.getValue()).A05)) {
                z2 = ((C5290Mle) yoq.getValue()).A06 ? false : true;
            }
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I5, num2, num, num2, numA0w, numA0w, function0A11, z2, false));
            arrayListA0z.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r86, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r97.A07();
            throw th;
        }
    }
}
