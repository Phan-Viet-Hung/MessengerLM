package X;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MmO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5319MmO {
    public static final StaticLayout A00(65P r5, CharSequence charSequence, float f, float f2, int i) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setTextSize(Fv4.A02(r5, f));
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(i - (Fv4.A02(r5, 24.0f * f2) * 2), 1)).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
        csz.A0a(staticLayoutBuild);
        return staticLayoutBuild;
    }

    public static final 1Rt A01(Rr9 rr9, Function0 function0, Function1 function1, boolean z) {
        if (!z) {
            return 20Y.A0B(1Rt.A02);
        }
        if (rr9 == null) {
            return 20Y.A0T(1Rt.A02, function1);
        }
        1xf r2 = new 1xf();
        return 20Y.A0T(20Y.A0W(1Rt.A02, L89.A00(function0, rr9, r2, 42)), L89.A00(function0, function1, r2, 43));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:55:0x0248  */
    public static final 2IP A02(65P r42, MigColorScheme migColorScheme, Integer num, int i) throws 0S4 {
        Integer num2;
        20X r2;
        2IP r15;
        1Rq r3;
        int iMax;
        String strA0j;
        boolean zA1Q = 18m.A1Q(r42, migColorScheme);
        GradientDrawable gradientDrawableA08 = Fv6.A08(GradientDrawable.Orientation.BL_TR, MaterialYouTheme.parseColor("#3B66ED"), MaterialYouTheme.parseColor("#9C52EB"));
        gradientDrawableA08.setShape(0);
        gradientDrawableA08.setCornerRadius(40.0f);
        String strA0I = 2ZT.A0I(r42, i);
        if (num != null) {
            int iIntValue = num.intValue();
            TextPaint textPaint = new TextPaint(zA1Q ? 1 : 0);
            textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, zA1Q ? 1 : 0));
            textPaint.setTextSize(r42.Fzs(2J6.A0b(AbstractC1600L6t.A04(20V.A07))));
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(strA0I, 0, strA0I.length(), textPaint, Math.max(Math.min(iIntValue - (r42.Fzs(2J6.A0J()) * 2), (int) (8.0f * textPaint.getTextSize())), zA1Q ? 1 : 0)).build();
            csz.A0a(staticLayoutBuild);
            int iFzs = r42.Fzs(2J6.A0D()) + staticLayoutBuild.getHeight();
            if (!A06(staticLayoutBuild) || iFzs > iIntValue - r42.Fzs(2J6.A0G())) {
                num2 = 0Rv.A01;
            } else {
                num2 = 0Rv.A00;
            }
        } else {
            num2 = 0Rv.A00;
        }
        if (num2 != 0Rv.A01) {
            r2 = 1Rt.A02;
            r15 = A03(r2, migColorScheme, 2J6.A0G());
            r3 = new 2QO(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0U(r2, Fv5.A0o()), (2Qs) null, 2QN.A04, 2QF.A0I, (5Dq) null, 20V.A07, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, 8, zA1Q, false, zA1Q, false, false, false, false);
        } else {
            if (num == null) {
                throw 001.A0P();
            }
            int iIntValue2 = num.intValue();
            float f = 32.0f;
            do {
                float f2 = f / 32.0f;
                StaticLayout staticLayoutA00 = A00(r42, strA0I, 12.0f, f2, iIntValue2);
                if (staticLayoutA00.getHeight() <= iIntValue2 - Fv4.A02(r42, f2 * 64.0f) && A06(staticLayoutA00)) {
                    break;
                }
                f -= 1.0f;
            } while (f > 12.0f);
            float f3 = f / 32.0f;
            long jA03 = Fv3.A03(32.0f * f3);
            r2 = 1Rt.A02;
            r15 = A03(Fv4.A0S(r2, jA03), migColorScheme, Fv3.A03(16.0f * f3));
            int iA02 = iIntValue2 - Fv4.A02(r42, 64.0f * f3);
            float f4 = 18l.A09(Fv3.A05(r42)).fontScale;
            YA5 ya5 = new YA5();
            float fA04 = AbstractC1600L6t.A04(20V.A07) * f4;
            while (true) {
                ya5.element = fA04;
                StaticLayout staticLayoutA01 = A00(r42, strA0I, fA04, f3, iIntValue2);
                if (staticLayoutA01.getHeight() <= iA02 && A06(staticLayoutA01)) {
                    strA0j = strA0I;
                    iMax = Integer.MAX_VALUE;
                    break;
                }
                float f5 = ya5.element;
                if (f5 <= 12.0f) {
                    int i2 = staticLayoutA01.getPaint().getFontMetricsInt().bottom;
                    int i3 = 0;
                    1L5 r4 = 1Zw.A0H(0, staticLayoutA01.getLineCount());
                    if (!(r4 instanceof Collection) || !18k.A1X(r4)) {
                        Iterator it = r4.iterator();
                        while (it.hasNext()) {
                            if (staticLayoutA01.getLineBaseline(18k.A06(it)) + i2 <= iA02 && (i3 = i3 + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                    }
                    iMax = Math.max(zA1Q ? 1 : 0, i3);
                    BreakIterator lineInstance = BreakIterator.getLineInstance();
                    lineInstance.setText(strA0I.toString());
                    int length = strA0I.length();
                    while (true) {
                        length = lineInstance.preceding(length);
                        if (length <= 0) {
                            strA0j = strA0I;
                            break;
                        }
                        strA0j = 001.A0j("…", 18m.A0m(QJX.A0Z(strA0I.subSequence(0, length))));
                        csz.A0q(strA0j, 0);
                        StaticLayout staticLayoutA02 = A00(r42, strA0j, ya5.element, f3, iIntValue2);
                        if (staticLayoutA02.getLineCount() <= iMax && A06(staticLayoutA02)) {
                            break;
                        }
                    }
                } else {
                    fA04 = Math.max(f5 - 1.0f, 12.0f);
                }
            }
            r3 = 8hY.A03((Typeface) null, TextUtils.TruncateAt.END, r42, 2Jv.A07(2H1.A0U(r2, Fv7.A0w(24.0f * f3)), strA0I), 2Qs.A02, (1S9) null, strA0j, -1, zA1Q ? 1 : 0, iMax, -1066016, Fv3.A03(ya5.element));
        }
        2JS r5 = 2JS.A04;
        2JR r6 = 2JR.A03;
        1Rt r1 = 20Y.A02(gradientDrawableA08, Fv7.A0W(r2));
        ArrayList arrayListA0w = 18l.A0w(r15);
        arrayListA0w.add(r3);
        return Fv5.A0c(r1, r5, r6, arrayListA0w);
    }

    public static final 2IP A03(1Rt r9, MigColorScheme migColorScheme, long j) {
        1Rt r3 = 2H1.A0L(1Rt.A02, 1S9.A06(j));
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(Fv5.A0g(1i4.A5i, 1zw.A07, r9, 2HT.A04, migColorScheme));
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A04(65P r29, 1Rt r30, hVi hvi, MigColorScheme migColorScheme, boolean z) {
        2JV r9;
        csz.A0o(migColorScheme);
        2JS r15 = 2JS.A04;
        2JR r28 = 2JR.A03;
        1Rt r22 = 2H1.A0k(r30, Fv5.A0l(), 1S9.A06(((long) (hvi.A02 - (z ? r29.Fzs(2J6.A07()) : 0))) | 9221401712017801216L));
        ArrayList arrayListA0z = 001.A0z();
        1i4 r8 = 1i4.A5i;
        2HT r6 = 2HT.A0J;
        1zw r1 = 1zw.A07;
        20X r3 = 1Rt.A02;
        arrayListA0z.add(Fv5.A0g(r8, r1, 2QL.A0Q(r3, (1S9) null, (Float) null, ANR.A0i(), (Float) null), r6, migColorScheme));
        1Rt r0 = Fv6.A0V(r3, ((long) hvi.A00) | 9221401712017801216L);
        Float fA0d = 7Bs.A0d();
        1Rt r7 = 2QL.A0Q(r0, (1S9) null, (Float) null, fA0d, (Float) null);
        MEG meg = hvi.A0i;
        if (z) {
            1Rt r10 = Fv6.A0M(2H1.A0C(r7, 2ZT.A06(r29)), ((long) (r29.Fzs(2ZT.A0C(r29, 2132410416)) + r29.Fzs(2J6.A07()))) | 9221401712017801216L);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(AbstractC4477MRc.A00(r29, 2QL.A0Q(r3, (1S9) null, (Float) null, fA0d, (Float) null), meg, 2ZT.A0I(r29, 2132035990), 2ZT.A0I(r29, 2132035989)));
            r9 = new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } else {
            r9 = AbstractC4477MRc.A00(r29, r7, meg, 2ZT.A0I(r29, 2132035990), 2ZT.A0I(r29, 2132035989));
        }
        arrayListA0z.add(r9);
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r28, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A05(65P r41, 1Rt r42, MigColorScheme migColorScheme, long j) {
        csz.A0o(migColorScheme);
        2JS r39 = 2JS.A04;
        2JR r40 = 2JR.A03;
        1Rt r34 = 2H1.A0S(r42, 1S9.A06(j));
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(Fv5.A0g(1i4.A5i, 1zw.A07, (1Rt) null, 2HT.A0J, migColorScheme));
        String strA0I = 2ZT.A0I(r41, 2132035990);
        20V r14 = 20V.A03;
        2QF r12 = 2QF.A0B;
        20X r1 = 1Rt.A02;
        1Rt r9 = 2H1.A0I(r1, Fv5.A0t());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r7 = 1VA.A03;
        2QN r11 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r7, (5nA) null, r9, (2Qs) null, r11, r12, (5Dq) null, r14, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        String strA0I2 = 2ZT.A0I(r41, 2132035989);
        arrayListA0z.add(new 2QO(alignment, truncateAt, r7, (5nA) null, Fv6.A0V(r1, 2J6.A07()), (2Qs) null, r11, r12, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final boolean A06(StaticLayout staticLayout) {
        BreakIterator lineInstance = BreakIterator.getLineInstance();
        lineInstance.setText(staticLayout.getText().toString());
        1L5 r1 = 1Zw.A0H(0, staticLayout.getLineCount() - 1);
        if (!(r1 instanceof Collection) || !18k.A1X(r1)) {
            Iterator it = r1.iterator();
            while (it.hasNext()) {
                if (!lineInstance.isBoundary(staticLayout.getLineEnd(18k.A06(it)))) {
                    return false;
                }
            }
        }
        return true;
    }
}
