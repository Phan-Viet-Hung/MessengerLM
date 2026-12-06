package X;

import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Llp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2989Llp extends 1NX {
    public WW2 A00;
    public MigColorScheme A01;
    public String A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.CharSequence] */
    public 1Jx render(2Gk r74) {
        1PW r5;
        int i;
        Object[] objArr;
        String strA0C;
        int iA0V;
        csz.A0q(r74, 0);
        r74.A09(996038844, 0);
        try {
            MigColorScheme migColorScheme = this.A01;
            RippleDrawable rippleDrawable = (RippleDrawable) 2Gp.A00(r74, C6557NMf.A02(this, 121), new Object[]{Integer.valueOf(migColorScheme.Cfx())});
            r74.A07();
            XeQ xeQ = XeQ.A00;
            WW2 ww2 = this.A00;
            ?? A03 = xeQ.A03(r74, ww2, this.A02);
            if (A03 == 0) {
                WW2 ww3 = this.A00;
                A03 = "";
                String str = null;
                if (ww3.A02 == WpK.A02) {
                    String str2 = ww3.A06;
                    if (str2 == null || QJX.A19(str2)) {
                        str2 = null;
                    }
                    String str3 = ww3.A08;
                    if (str3 != null && !QJX.A19(str3)) {
                        str = str3;
                    }
                    if (str2 != null) {
                        if (str != null) {
                            r5 = r74.A0D.A0E;
                            i = 2132025224;
                            objArr = new Object[]{str2, str};
                            strA0C = r5.A0C(i, objArr);
                            A03 = strA0C;
                            if (strA0C == null) {
                                A03 = str;
                            }
                            iA0V = QJX.A0V((CharSequence) A03, str, 0, false);
                            if (iA0V >= 0) {
                                A03 = Fv3.A0A((CharSequence) A03);
                                A03.setSpan(AbstractC1600L6t.A0J(1), iA0V, str.length() + iA0V, 33);
                            }
                        } else {
                            A03 = str2;
                        }
                    } else if (str != null) {
                        A03 = str;
                    }
                } else {
                    str = ww3.A09;
                    if (str != null && !QJX.A19(str)) {
                        r5 = r74.A0D.A0E;
                        i = 2132025225;
                        objArr = new Object[]{str};
                        strA0C = r5.A0C(i, objArr);
                        A03 = strA0C;
                        if (strA0C == null) {
                            A03 = str;
                        }
                        iA0V = QJX.A0V((CharSequence) A03, str, 0, false);
                        if (iA0V >= 0) {
                            A03 = Fv3.A0A((CharSequence) A03);
                            A03.setSpan(AbstractC1600L6t.A0J(1), iA0V, str.length() + iA0V, 33);
                        }
                    }
                }
            }
            String str4 = ww2.A0H;
            if (str4 == null || QJX.A19(str4)) {
                str4 = null;
            }
            ViewOutlineProvider viewOutlineProvider = C3418Lsk.A08;
            String str5 = this.A00.A0A;
            1i4 r13 = 1i4.A49;
            MigColorScheme migColorScheme2 = this.A01;
            int iBZv = migColorScheme2.BZv();
            20X r9 = 1Rt.A02;
            1Rt r6 = 2QL.A0Q(r9, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            C3418Lsk c3418Lsk = new C3418Lsk();
            c3418Lsk.A07 = str5;
            c3418Lsk.A03 = r13;
            c3418Lsk.A06 = null;
            c3418Lsk.A05 = migColorScheme2;
            c3418Lsk.A02 = 32;
            c3418Lsk.A00 = iBZv;
            c3418Lsk.A01 = 1;
            c3418Lsk.A04 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            1Rt r63 = 2H1.A02(r9);
            ArrayList arrayListA0z = 001.A0z();
            2JS r51 = 2JS.A04;
            1Rt r7 = 2Jv.A07(Fv3.A0U(2H1.A0t(Fv5.A0V(2H1.A02(r9), 52), Fv5.A0u(), 1S9.A06(2J6.A0G()), 1S9.A06(2J6.A09()))), str4 != null ? 18n.A0W(", ", str4, 18m.A0m((Object) A03)) : A03.toString());
            1Rt r46 = this.A04 ? 20Y.A0C(r7, 0.5f) : C6610NOh.A00(20Y.A02(rippleDrawable, r7), this, 128);
            ArrayList arrayListA0w = 18l.A0w(c3418Lsk);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r8 = 2QL.A0Q(r9, (1S9) null, fValueOf, fValueOf, (Float) null);
            long jA0E = 2J6.A0E();
            1Rt r53 = Fv6.A0V(r8, jA0E);
            ArrayList arrayListA0z2 = 001.A0z();
            20V r26 = 20V.A02;
            2QF r24 = 2QF.A0B;
            1Rt r21 = 2H1.A02(r9);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r19 = 1VA.A03;
            2QN r23 = 2QN.A04;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r19, (5nA) null, r21, (2Qs) null, r23, r24, (5Dq) null, r26, migColorScheme, (4Yd) null, (4Yc) null, (CharSequence) A03, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            if (str4 != null) {
                arrayListA0z2.add(new 2QO(alignment, truncateAt, r19, (5nA) null, ANS.A0P(2H1.A02(r9), 2J6.A06()), (2Qs) null, r23, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            arrayListA0w.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            arrayListA0w.add(Fv6.A0k(1i4.A1u, 1zw.A05, Fv6.A0V(Fv7.A0V(r9), jA0E), 2HT.A0N, migColorScheme));
            arrayListA0z.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
            if (this.A05) {
                1Rt r15 = Fv6.A0T(2H1.A02(r9), 2J6.A0L());
                ArrayList arrayListA0z3 = 001.A0z();
                Fv4.A1J((1Rt) null, migColorScheme, arrayListA0z3, 0);
                arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
