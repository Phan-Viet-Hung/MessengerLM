package X;

import android.text.Layout;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lup, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3546Lup extends 1NX {
    public C2444LcB A00;
    public MigColorScheme A01;
    public Locale A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    private final 2JV A03(Integer num, String str, String str2, NumberFormat numberFormat, boolean z) {
        String str3;
        String str4 = str2;
        2JS r62 = 2JS.A04;
        20X r2 = 1Rt.A02;
        1Rt r57 = 2H1.A0N(Fv5.A0U(r2, 19), 1S9.A06(z ? 2J6.A09() : ANS.A07()));
        ArrayList arrayListA0z = 001.A0z();
        String str5 = "";
        if (str2 == null) {
            str4 = "";
        }
        20V r14 = 20V.A0C;
        2QF r12 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A01;
        1Rt r9 = 2H1.A0E(r2, 2J6.A0J());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r7 = 1VA.A03;
        2QN r11 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r7, (5nA) null, r9, (2Qs) null, r11, r12, (5Dq) null, r14, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        if (num != null && (str3 = numberFormat.format(num)) != null) {
            str5 = str3;
        }
        20V r37 = 20V.A0A;
        2QF r35 = 2QF.A0D;
        2Qs r33 = 2Qs.A02;
        1Rt r4 = 2H1.A0E(r2, 2J6.A0G());
        long jA09 = 2J6.A09();
        arrayListA0z.add(new 2QO(alignment, truncateAt, r7, (5nA) null, Fv6.A0V(r4, jA09), r33, r11, r35, (5Dq) null, r37, migColorScheme, (4Yd) null, (4Yc) null, str5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        arrayListA0z.add(new 2QO(alignment, truncateAt, r7, (5nA) null, Fv6.A0V(2QL.A0Q(r2, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null), jA09), 2Qs.A04, r11, r12, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r57, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r62, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2JV A04(Integer num, NumberFormat numberFormat, boolean z, boolean z2) {
        String str;
        20V r11;
        2QF r9;
        2JS r36 = 2JS.A04;
        2JR r37 = 2JR.A03;
        1Rt r31 = 2H1.A0N(Fv5.A0U(1Rt.A02, 19), Fv7.A0x(z2 ? 8 : 0));
        ArrayList arrayListA0z = 001.A0z();
        if (num == null || (str = numberFormat.format(num)) == null) {
            str = "";
        }
        if (z) {
            r11 = 20V.A03;
            r9 = 2QF.A0B;
        } else {
            r11 = 20V.A02;
            r9 = 2QF.A0D;
        }
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, r9, (5Dq) null, r11, this.A01, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r92) {
        int i;
        Object[] objArr;
        2QO r0;
        Integer num;
        Integer num2;
        csz.A0q(r92, 0);
        C2444LcB c2444LcB = this.A00;
        boolean z = true;
        boolean zA1W = 001.A1W(c2444LcB.A01, U9P.A03);
        boolean zIs24HourFormat = DateFormat.is24HourFormat(r92.A0D.A0B);
        r92.A09(1891802405, 0);
        try {
            Locale locale = this.A02;
            NumberFormat numberFormat = (NumberFormat) C1617L7k.A01(r92, this, new Object[]{locale}, 103);
            r92.A07();
            r92.A09(1891802406, 0);
            02y r6 = (02y) 2Gp.A00(r92, C6565NMn.A00(this, 18, zIs24HourFormat), new Object[]{Long.valueOf(c2444LcB.A00), locale, Boolean.valueOf(zIs24HourFormat)});
            r92.A07();
            if (c2444LcB.A0O.isEmpty() && c2444LcB.A0N.isEmpty()) {
                z = false;
            }
            String strA0I = 2ZT.A0I(r92, 2132040537);
            String strA0y = (!z || (num = c2444LcB.A05) == null || (num2 = c2444LcB.A03) == null) ? strA0I : Fv5.A0y(r92, numberFormat.format(num), numberFormat.format(num2), 2132040538);
            Uvi uviA04 = Uvi.A04(locale);
            if (zA1W) {
                i = 2132040535;
                objArr = new Object[]{uviA04.A05(c2444LcB.A0K), uviA04.A05(c2444LcB.A0C), uviA04.A05(strA0y)};
            } else {
                i = 2132040536;
                objArr = new Object[]{uviA04.A05(c2444LcB.A0K), uviA04.A05(c2444LcB.A0C), uviA04.A05((String) r6.first), uviA04.A05((String) r6.second)};
            }
            String strA0K = 2ZT.A0K(r92, objArr, i);
            int iFZ9 = this.A01.FZ9(1gz.A0G);
            1Rt r11 = AbstractC4482MRh.A00(r92, this.A03);
            boolean z2 = this.A06;
            String strA0I2 = null;
            Function0 function0 = z2 ? this.A04 : null;
            if (this.A05 && c2444LcB.A0P) {
                strA0I2 = 2ZT.A0I(r92, zA1W ? 2132040517 : 2132040523);
            }
            20X r8 = 1Rt.A02;
            1Rt r1 = 2Jv.A08(2Jv.A07(2H1.A0U(Fv5.A0U(2QL.A01(r8), 67), Fv6.A0u(30)), strA0K), strA0I2);
            boolean z3 = this.A07;
            1Rt r2 = 2Jv.A02(20Y.A0g(r1, z3 && z2));
            if (function0 != null) {
                r2 = Fv3.A0U(r2);
            }
            if (z3 && z2) {
                r2 = L8W.A00(20Y.A0G(r2, iFZ9), function0, 101);
            } else if (function0 != null) {
                r2 = L8W.A00(r2, function0, 102);
            }
            1Rt r80 = r2.A00(r11);
            2JS r74 = 2JS.A04;
            2JR r86 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            csz.A0p(numberFormat);
            2JR r60 = 2JR.A03;
            1Rt r55 = 2Jv.A01(2QL.A0Q(r8, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null));
            ArrayList arrayListA0z2 = 001.A0z();
            C2444LcB c2444LcB2 = this.A00;
            arrayListA0z2.add(A03(c2444LcB2.A06, c2444LcB2.A0K, c2444LcB2.A0H, numberFormat, false));
            arrayListA0z2.add(A03(c2444LcB2.A04, c2444LcB2.A0C, c2444LcB2.A09, numberFormat, true));
            arrayListA0z.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r60, (5tT) null, (String) null, arrayListA0z2, false));
            Object obj = r6.second;
            csz.A0a(obj);
            String str = (String) obj;
            1Rt r69 = 2Jv.A01(r8);
            ArrayList arrayListA0z3 = 001.A0z();
            if (this.A05 && this.A00.A0P) {
                arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0M(r8, Fv5.A0t()), (2Qs) null, 2QN.A04, 2QF.A09, (5Dq) null, 20V.A0A, this.A01, (4Yd) null, (4Yc) null, 2ZT.A0I(r92, zA1W ? 2132040517 : 2132040523), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            if (!zA1W) {
                r0 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A03, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A02, this.A01, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
            } else if (z) {
                C2444LcB c2444LcB3 = this.A00;
                List list = c2444LcB3.A0O;
                int size = list.size();
                List list2 = c2444LcB3.A0N;
                int iMax = Math.max(size, list2.size());
                int iA01 = 18n.A01(c2444LcB3.A05) + 4HW.A04(c2444LcB3.A03, 0);
                ArrayList arrayListA0z4 = 001.A0z();
                int i2 = 0;
                while (i2 < iMax) {
                    Integer num3 = (Integer) QJb.A13(list, i2);
                    Integer num4 = (Integer) QJb.A13(list2, i2);
                    1Rt r56 = Fv6.A0V(2H1.A0E(r8, 2J6.A0E()), i2 > 0 ? 2J6.A0J() : ANS.A07());
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(A04(num3, numberFormat, AbstractC4483MRi.A00(num3, num4, i2, iA01), false));
                    arrayListA0z5.add(A04(num4, numberFormat, AbstractC4483MRi.A00(num4, num3, i2, iA01), true));
                    arrayListA0z4.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, r74, r60, (5tT) null, (String) null, arrayListA0z5, false));
                    i2++;
                }
                r0 = new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r74, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            } else {
                r0 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A03, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A03, this.A01, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
            }
            arrayListA0z3.add(r0);
            arrayListA0z.add(new 2JV(r69, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r74, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2JV(r80, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r74, r86, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r92.A07();
            throw th;
        }
    }
}
