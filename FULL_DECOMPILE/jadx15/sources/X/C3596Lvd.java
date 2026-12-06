package X;

import android.text.Layout;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3596Lvd extends 1NX {
    public C2444LcB A00;
    public MigColorScheme A01;
    public Locale A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    private final 2IP A03(String str, String str2, String str3, String str4, String str5) {
        2JS r41 = 2JS.A04;
        20X r9 = 1Rt.A02;
        1Rt r37 = 20Y.A0S(r9, str5);
        ArrayList arrayListA0z = 001.A0z();
        20V r8 = 20V.A08;
        MigColorScheme migColorScheme = this.A01;
        long jA0d = 2J6.A0d(56);
        long jA09 = 2J6.A09();
        csz.A0g(migColorScheme);
        C3103Lnf c3103Lnf = new C3103Lnf();
        c3103Lnf.A06 = str;
        c3103Lnf.A07 = str2;
        c3103Lnf.A04 = r8;
        c3103Lnf.A05 = migColorScheme;
        c3103Lnf.A01 = jA0d;
        c3103Lnf.A08 = str4;
        c3103Lnf.A00 = 32.0f;
        c3103Lnf.A02 = jA09;
        c3103Lnf.A03 = r9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3103Lnf);
        20V r17 = 20V.A0A;
        2QF r15 = 2QF.A0B;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, r15, (5Dq) null, r17, migColorScheme, (4Yd) null, (4Yc) null, str3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2JV A04(String str, String str2, String str3, String str4, String str5, boolean z) {
        2JS r42 = 2JS.A04;
        20X r6 = 1Rt.A02;
        1Rt r37 = 20Y.A0S(2H1.A0N(r6, Fv7.A0x(z ? 8 : 0)), str5);
        ArrayList arrayListA0z = 001.A0z();
        20V r9 = 20V.A0C;
        MigColorScheme migColorScheme = this.A01;
        long jA0d = 2J6.A0d(56);
        long jA09 = 2J6.A09();
        csz.A0g(migColorScheme);
        C3103Lnf c3103Lnf = new C3103Lnf();
        c3103Lnf.A06 = str;
        c3103Lnf.A07 = str2;
        c3103Lnf.A04 = r9;
        c3103Lnf.A05 = migColorScheme;
        c3103Lnf.A01 = jA0d;
        c3103Lnf.A08 = str4;
        c3103Lnf.A00 = 24.0f;
        c3103Lnf.A02 = jA09;
        c3103Lnf.A03 = r6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3103Lnf);
        20V r17 = 20V.A02;
        2QF r15 = 2QF.A0B;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0I(2QL.A0Q(r6, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null), Fv5.A0l()), 2Qs.A04, 2QN.A04, r15, (5Dq) null, r17, migColorScheme, (4Yd) null, (4Yc) null, str3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2QO A05(1Rt r31, String str) {
        20V r10 = 20V.A07;
        2QF r8 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A01;
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r31, (2Qs) null, 2QN.A04, r8, (5Dq) null, r10, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0126  */
    public 1Jx render(2Gk r85) {
        boolean z;
        int i;
        String str;
        String str2;
        Object[] objArr;
        boolean z2;
        1Rt r1;
        1Rt r4;
        boolean z3;
        String strA02;
        String str3 = null;
        String str4 = null;
        csz.A0q(r85, 0);
        C2444LcB c2444LcB = this.A00;
        boolean zA1W = 001.A1W(c2444LcB.A01, U9P.A03);
        if (this.A08) {
            MigColorScheme migColorScheme = this.A01;
            CallerContext callerContext = AbstractC5298Mls.A00;
            csz.A0q(migColorScheme, 1);
            String str5 = c2444LcB.A0I;
            String str6 = c2444LcB.A0J;
            String str7 = c2444LcB.A0A;
            String str8 = c2444LcB.A0B;
            String strA03 = AbstractC5298Mls.A02(migColorScheme, str5, str6);
            z = false;
            if (strA03 != null && (strA02 = AbstractC5298Mls.A02(migColorScheme, str7, str8)) != null) {
                z = true;
                str4 = strA03;
                str3 = strA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        } else {
            z = false;
        }
        boolean zIs24HourFormat = DateFormat.is24HourFormat(r85.A0D.A0B);
        r85.A09(1378675343, 0);
        try {
            Locale locale = this.A02;
            NumberFormat numberFormat = (NumberFormat) C1617L7k.A01(r85, this, new Object[]{locale}, 95);
            r85.A07();
            r85.A09(1378675344, 0);
            02y r0 = (02y) 2Gp.A00(r85, C6565NMn.A00(this, 16, zIs24HourFormat), new Object[]{Long.valueOf(c2444LcB.A00), locale, Boolean.valueOf(zIs24HourFormat)});
            r85.A07();
            String strA0z = Fv5.A0z(numberFormat, 18n.A01(c2444LcB.A05));
            String strA0z2 = Fv5.A0z(numberFormat, 18n.A01(c2444LcB.A03));
            Uvi uviA04 = Uvi.A04(locale);
            if (zA1W) {
                i = 2132040514;
                str = c2444LcB.A0C;
                String strA05 = uviA04.A05(str);
                String str9 = c2444LcB.A0K;
                str2 = str9;
                objArr = new Object[]{strA05, uviA04.A05(str9), strA0z2, strA0z};
            } else {
                i = 2132040515;
                str = c2444LcB.A0C;
                String strA06 = uviA04.A05(str);
                String str10 = c2444LcB.A0K;
                str2 = str10;
                objArr = new Object[]{strA06, uviA04.A05(str10), uviA04.A05((String) r0.first), uviA04.A05((String) r0.second)};
            }
            String strA0K = 2ZT.A0K(r85, objArr, i);
            MigColorScheme migColorScheme2 = this.A01;
            int iFZ9 = migColorScheme2.FZ9(1gz.A0G);
            1Rt r12 = AbstractC4482MRh.A00(r85, this.A03);
            boolean z4 = this.A06;
            Function0 function0 = z4 ? this.A04 : null;
            if (this.A05) {
                z2 = c2444LcB.A0P;
            }
            String strA0I = 2ZT.A0I(r85, zA1W ? 2132040517 : 2132040523);
            if (zA1W) {
                r4 = 1Rt.A02;
                r1 = Fv5.A0V(r4, 75);
            } else {
                r1 = 1Rt.A02;
                r4 = r1;
            }
            1Rt r9 = 2QL.A01(r1);
            1S9 r8 = Fv6.A0u(30);
            long jA09 = 2J6.A09();
            1Rt r10 = 2Jv.A08(2Jv.A07(2H1.A0m(r9, r8, 1S9.A06(jA09)), strA0K), z2 ? strA0I : null);
            boolean z5 = this.A07;
            if (z5) {
                z3 = z4;
            }
            1Rt r2 = 2Jv.A02(20Y.A0g(r10, z3));
            if (function0 != null) {
                r2 = Fv3.A0U(r2);
            }
            if (z5 && z4) {
                r2 = L8W.A00(20Y.A0G(r2, iFZ9), function0, 89);
            } else if (function0 != null) {
                r2 = L8W.A00(r2, function0, 90);
            }
            1Rt r73 = r2.A00(r12);
            if (!zA1W) {
                2JS r78 = 2JS.A04;
                2JR r79 = 2JR.A08;
                ArrayList arrayListA0z = 001.A0z();
                2JR r30 = 2JR.A03;
                1Rt r25 = 2Jv.A01(2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null));
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(A04(c2444LcB.A08, c2444LcB.A0D, str, z ? str3 : null, "watch_party_basketball_row_away_team", false));
                arrayListA0z2.add(A04(c2444LcB.A0G, c2444LcB.A0L, str2, z ? str4 : null, "watch_party_basketball_row_home_team", true));
                arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r30, (5tT) null, (String) null, arrayListA0z2, false));
                2JS r29 = 2JS.A06;
                1Rt r26 = 2Jv.A01(2H1.A0I(2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 1S9.A07(2QH.A04)));
                ArrayList arrayListA0z3 = 001.A0z();
                CharSequence charSequence = (CharSequence) r0.second;
                20V r53 = 20V.A02;
                2QF r51 = 2QF.A0B;
                2Qs r49 = 2Qs.A03;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                5dD r46 = 1VA.A03;
                2QN r50 = 2QN.A04;
                arrayListA0z3.add(new 2QO(alignment, truncateAt, r46, (5nA) null, (1Rt) null, r49, r50, r51, (5Dq) null, r53, migColorScheme2, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                if (z2) {
                    arrayListA0z3.add(new 2QO(alignment, truncateAt, r46, (5nA) null, ANS.A0P(r4, jA09), r49, r50, 2QF.A09, (5Dq) null, 20V.A03, migColorScheme2, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                }
                arrayListA0z.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, r29, r30, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2JV(r73, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r78, r79, (5tT) null, (String) null, arrayListA0z, false);
            }
            String str11 = c2444LcB.A0M;
            2JV r3 = (str11 == null || QJX.A19(str11)) ? null : Unv.A00(Fv6.A0L(r4, jA09), migColorScheme2, str11, false);
            2JS r54 = 2JS.A04;
            ArrayList arrayListA0z4 = 001.A0z();
            2JS r210 = 2JS.A07;
            Float fValueOf = Float.valueOf(1.0f);
            long jA07 = ANS.A07();
            1Rt r27 = 2Jv.A01(Fv6.A0i(r4, fValueOf, jA07));
            ArrayList arrayListA0z5 = 001.A0z();
            String str12 = c2444LcB.A08;
            String str13 = c2444LcB.A0D;
            String str14 = c2444LcB.A07;
            if (str14 == null || QJX.A19(str14)) {
                str14 = str;
            }
            arrayListA0z5.add(A03(str12, str13, str14, z ? str3 : null, "watch_party_basketball_row_away_team"));
            arrayListA0z4.add(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r210, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            1Rt r60 = 2Jv.A01(2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null));
            ArrayList arrayListA0z6 = 001.A0z();
            ArrayList arrayListA0z7 = 001.A0z();
            csz.A0p(strA0z2);
            Fv6.A1a(A05(r4, strA0z2), r3, arrayListA0z7);
            csz.A0p(strA0z);
            arrayListA0z7.add(A05(r3 == null ? Fv6.A0V(r4, jA09) : r4, strA0z));
            arrayListA0z6.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
            if (z2) {
                arrayListA0z6.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A09, (5Dq) null, 20V.A05, migColorScheme2, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            arrayListA0z4.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            2JS r15 = 2JS.A06;
            1Rt r11 = 2Jv.A01(Fv6.A0i(r4, fValueOf, jA07));
            ArrayList arrayListA0z8 = 001.A0z();
            String str15 = c2444LcB.A0G;
            String str16 = c2444LcB.A0L;
            String str17 = c2444LcB.A0F;
            if (str17 == null || QJX.A19(str17)) {
                str17 = str2;
            }
            arrayListA0z8.add(A03(str15, str16, str17, z ? str4 : null, "watch_party_basketball_row_home_team"));
            arrayListA0z4.add(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
            return new 2JV(r73, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
        } catch (Throwable th) {
            r85.A07();
            throw th;
        }
    }
}
