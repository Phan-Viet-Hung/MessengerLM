package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LrU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3340LrU extends 1NX {
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A09;
    public C2482Lcq A00;
    public MigColorScheme A01;
    public Function1 A02;
    public Function1 A03;
    public static final long A0B = 2J6.A0O();
    public static final long A0A = 2J6.A0c(13.0f);
    public static final long A07 = 2J6.A0G();
    public static final long A0C = 2J6.A0F();
    public static final long A08 = 2J6.A0d(-5);

    static {
        long jA0E = 2J6.A0E();
        A04 = jA0E;
        A06 = jA0E;
        A05 = 2J6.A0B();
        A09 = 2J6.A0c(68.0f);
    }

    public 1Jx render(2Gk r82) {
        long j;
        CharSequence charSequence;
        csz.A0q(r82, 0);
        float fA00 = Fv8.A00(r82);
        MigColorScheme migColorScheme = this.A01;
        csz.A0q(migColorScheme, 0);
        1cf r1 = new 1cf();
        r1.A01 = false;
        r1.A00 = true;
        Object objFZH = migColorScheme.FZH(r1.A00());
        csz.A0a(objFZH);
        Boolean bool = (Boolean) objFZH;
        boolean zBooleanValue = bool.booleanValue();
        int iFZ9 = migColorScheme.FZ9(1gz.A04);
        r82.A09(-719123428, 0);
        try {
            Integer numValueOf = Integer.valueOf(iFZ9);
            Float fValueOf = Float.valueOf(fA00);
            Drawable drawableA07 = Fv6.A07(r82, new YSt(fA00, iFZ9, 0, zBooleanValue), new Object[]{bool, numValueOf, fValueOf});
            int iFZ10 = migColorScheme.FZ9(2QX.A08);
            r82.A09(-719123427, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r82, new HiP(fA00, iFZ10, 7), new Object[]{Integer.valueOf(iFZ10), fValueOf});
            20X r4 = 1Rt.A02;
            1Rt r2 = 20Y.A02(drawableA07, r4);
            if (zBooleanValue) {
                j = A04;
            } else {
                1Rt r9 = 20Y.A0I(r2, 1);
                long j2 = A0B;
                r2 = Fv6.A0h(r9, 1S9.A06(j2), 1S9.A06(j2), A0A);
                j = A08;
            }
            1Rt r71 = 2H1.A0L(r2, 1S9.A06(j));
            ArrayList arrayListA0z = 001.A0z();
            2JS r54 = 2JS.A04;
            1Rt r60 = 20Y.A0T(Fv6.A0e(2H1.A09(r4, A09), 1S9.A06(A07), A0C), new FzT(this, 30));
            ArrayList arrayListA0z2 = 001.A0z();
            C2482Lcq c2482Lcq = this.A00;
            String str = c2482Lcq.A00;
            if (str != null) {
                2JR r55 = 2JR.A03;
                1Rt r49 = 20Y.A02(gradientDrawableA09, Fv6.A0Q(Fv4.A0S(r4, A05), A06));
                ArrayList arrayListA0z3 = 001.A0z();
                20V r24 = 20V.A0E;
                2QF r22 = 2QF.A0B;
                arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r22, (5Dq) null, r24, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z2.add(new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z3, false));
            }
            String str2 = c2482Lcq.A02;
            if (str2 != null) {
                String str3 = c2482Lcq.A04;
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(AbstractC1600L6t.A11(str3, str2));
                StyleSpan styleSpanA0J = AbstractC1600L6t.A0J(1);
                int length = str3.length();
                spannableStringA0I.setSpan(styleSpanA0J, 0, length, 33);
                spannableStringA0I.setSpan(new ForegroundColorSpan(migColorScheme.FZ9(2QF.A0D)), length + 1, spannableStringA0I.length(), 33);
                charSequence = spannableStringA0I;
            } else {
                charSequence = c2482Lcq.A04;
            }
            20V r34 = 20V.A02;
            2QF r32 = 2QF.A0B;
            1Rt r29 = 2QR.A07(2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), new FzT(this, 31), 0.0f, 0.0f);
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r29, (2Qs) null, 2QN.A04, r32, (5Dq) null, r34, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2JV(r60, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r82.A07();
            throw th;
        }
    }
}
