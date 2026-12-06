package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Luv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3552Luv extends 1NX {
    public static final CallerContext A08 = CallerContext.A0A("WatchPartySoccerMatchRowComponent");
    public static final 2Qp A09 = Fv3.A0I(AbstractC1602L6v.A0T());
    public C2444LcB A00;
    public MigColorScheme A01;
    public Locale A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    private final 2IP A03(65P r44, String str, String str2, String str3) {
        8f0 r3;
        2JS r37 = 2JS.A04;
        1Rt r33 = 2H1.A08(1Rt.A02, 20.0f);
        ArrayList arrayListA0z = 001.A0z();
        if (str != null) {
            8f2 r4 = AbstractC1601L6u.A0J(r44);
            Fv4.A1B(r4, str, (java.util.Map) null);
            r4.A26(A09);
            r4.A28(A08);
            r4.A0f(36.0f);
            r4.A0S(36.0f);
            r4.A0B();
            r3 = r4.A00;
            if (r3 != null) {
                arrayListA0z.add(r3);
            }
        } else if (str2 != null) {
            20V r13 = 20V.A06;
            2QF r11 = 2QF.A0B;
            MigColorScheme migColorScheme = this.A01;
            r3 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false);
            arrayListA0z.add(r3);
        }
        20V r12 = 20V.A0A;
        2QF r10 = 2QF.A0D;
        MigColorScheme migColorScheme2 = this.A01;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, r10, (5Dq) null, r12, migColorScheme2, (4Yd) null, (4Yc) null, str3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r37, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x0129  */
    /* JADX WARN: Code duplicated, block: B:26:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x014b  */
    public 1Jx render(2Gk r88) {
        1Rt r69;
        int i;
        2JS r63;
        String str;
        ArrayList arrayListA0z;
        2JV r4;
        String str2;
        csz.A0q(r88, 0);
        C2444LcB c2444LcB = this.A00;
        boolean zA1W = 001.A1W(c2444LcB.A01, U9P.A03);
        r88.A09(838485171, 0);
        try {
            02y r6 = (02y) C1617L7k.A01(r88, this, new Object[]{Long.valueOf(c2444LcB.A00), this.A02}, 100);
            r88.A07();
            if (zA1W) {
                r6 = null;
            }
            20X r2 = 1Rt.A02;
            1Rt r10 = 2H1.A0m(2QL.A01(r2), Fv6.A0u(30), 1S9.A06(Fv6.A05(2QH.A04)));
            int iFZ9 = this.A01.FZ9(1gz.A0G);
            1Rt r7 = AbstractC4482MRh.A00(r88, this.A03);
            boolean z = this.A06;
            Function0 function0 = z ? this.A04 : null;
            if (!this.A07 || !z) {
                if (function0 != null) {
                    i = 99;
                } else {
                    r69 = r10.A00(r7);
                }
                r63 = 2JS.A04;
                2JR r75 = 2JR.A08;
                1Rz r8 = Fv3.A0a();
                String str3 = c2444LcB.A0I;
                String str4 = c2444LcB.A0H;
                str = c2444LcB.A0G;
                if (str == null) {
                    str = c2444LcB.A0K;
                }
                r8.A00(A03(r88, str3, str4, str));
                if (zA1W) {
                    2JR r64 = 2JR.A03;
                    1Rt r58 = 2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                    ArrayList arrayListA0z2 = 001.A0z();
                    C2444LcB c2444LcB2 = this.A00;
                    String strValueOf = String.valueOf(18n.A01(c2444LcB2.A05));
                    20V r19 = 20V.A07;
                    2QF r17 = 2QF.A0B;
                    MigColorScheme migColorScheme = this.A01;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    5dD r12 = 1VA.A03;
                    2QN r16 = 2QN.A04;
                    arrayListA0z2.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r17, (5Dq) null, r19, migColorScheme, (4Yd) null, (4Yc) null, strValueOf, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    arrayListA0z2.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r17, (5Dq) null, r19, migColorScheme, (4Yd) null, (4Yc) null, "  -  ", (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    arrayListA0z2.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r17, (5Dq) null, r19, migColorScheme, (4Yd) null, (4Yc) null, String.valueOf(4HW.A04(c2444LcB2.A03, 0)), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    r4 = new 2JV(r58, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, r64, (5tT) null, (String) null, arrayListA0z2, false);
                } else {
                    if (r6 == null) {
                        r6 = new 02y("", "");
                    }
                    String str5 = (String) r6.first;
                    String str6 = (String) r6.second;
                    1Rt r77 = 2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                    arrayListA0z = 001.A0z();
                    if (this.A05 && this.A00.A0P) {
                        String strA0I = 2ZT.A0I(r88, 2132040523);
                        20V r110 = 20V.A05;
                        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A09, (5Dq) null, r110, this.A01, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    }
                    20V r43 = 20V.A04;
                    2QF r41 = 2QF.A0D;
                    MigColorScheme migColorScheme2 = this.A01;
                    2Qs r39 = 2Qs.A02;
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    5dD r36 = 1VA.A03;
                    2QN r40 = 2QN.A04;
                    arrayListA0z.add(new 2QO(alignment2, truncateAt2, r36, (5nA) null, (1Rt) null, r39, r40, r41, (5Dq) null, r43, migColorScheme2, (4Yd) null, (4Yc) null, str5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    arrayListA0z.add(new 2QO(alignment2, truncateAt2, r36, (5nA) null, (1Rt) null, r39, r40, r41, (5Dq) null, 20V.A0A, migColorScheme2, (4Yd) null, (4Yc) null, str6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    r4 = new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, r63, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                r8.A00(r4);
                String str7 = c2444LcB.A0A;
                String str8 = c2444LcB.A09;
                str2 = c2444LcB.A08;
                if (str2 == null) {
                    str2 = c2444LcB.A0C;
                }
                return new 2JV(r69, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, r75, (5tT) null, (String) null, Fv3.A10(A03(r88, str7, str8, str2), r8), false);
            }
            r10 = 20Y.A0G(r10, iFZ9);
            i = 98;
            r69 = L8W.A00(r10, function0, i).A00(r7);
            r63 = 2JS.A04;
            2JR r76 = 2JR.A08;
            1Rz r9 = Fv3.A0a();
            String str9 = c2444LcB.A0I;
            String str10 = c2444LcB.A0H;
            str = c2444LcB.A0G;
            if (str == null) {
                str = c2444LcB.A0K;
            }
            r9.A00(A03(r88, str9, str10, str));
            if (zA1W) {
                2JR r65 = 2JR.A03;
                1Rt r59 = 2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                C2444LcB c2444LcB3 = this.A00;
                String strValueOf2 = String.valueOf(18n.A01(c2444LcB3.A05));
                20V r111 = 20V.A07;
                2QF r18 = 2QF.A0B;
                MigColorScheme migColorScheme3 = this.A01;
                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                5dD r13 = 1VA.A03;
                2QN r112 = 2QN.A04;
                arrayListA0z3.add(new 2QO(alignment3, truncateAt3, r13, (5nA) null, (1Rt) null, (2Qs) null, r112, r18, (5Dq) null, r111, migColorScheme3, (4Yd) null, (4Yc) null, strValueOf2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z3.add(new 2QO(alignment3, truncateAt3, r13, (5nA) null, (1Rt) null, (2Qs) null, r112, r18, (5Dq) null, r111, migColorScheme3, (4Yd) null, (4Yc) null, "  -  ", (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z3.add(new 2QO(alignment3, truncateAt3, r13, (5nA) null, (1Rt) null, (2Qs) null, r112, r18, (5Dq) null, r111, migColorScheme3, (4Yd) null, (4Yc) null, String.valueOf(4HW.A04(c2444LcB3.A03, 0)), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                r4 = new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, r65, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                if (r6 == null) {
                    r6 = new 02y("", "");
                }
                String str11 = (String) r6.first;
                String str12 = (String) r6.second;
                1Rt r78 = 2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                arrayListA0z = 001.A0z();
                if (this.A05) {
                    String strA0I2 = 2ZT.A0I(r88, 2132040523);
                    20V r113 = 20V.A05;
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A09, (5Dq) null, r113, this.A01, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                20V r44 = 20V.A04;
                2QF r42 = 2QF.A0D;
                MigColorScheme migColorScheme4 = this.A01;
                2Qs r310 = 2Qs.A02;
                TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                5dD r37 = 1VA.A03;
                2QN r45 = 2QN.A04;
                arrayListA0z.add(new 2QO(alignment4, truncateAt4, r37, (5nA) null, (1Rt) null, r310, r45, r42, (5Dq) null, r44, migColorScheme4, (4Yd) null, (4Yc) null, str11, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z.add(new 2QO(alignment4, truncateAt4, r37, (5nA) null, (1Rt) null, r310, r45, r42, (5Dq) null, 20V.A0A, migColorScheme4, (4Yd) null, (4Yc) null, str12, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                r4 = new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, r63, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            r9.A00(r4);
            String str13 = c2444LcB.A0A;
            String str14 = c2444LcB.A09;
            str2 = c2444LcB.A08;
            if (str2 == null) {
                str2 = c2444LcB.A0C;
            }
            return new 2JV(r69, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, r76, (5tT) null, (String) null, Fv3.A10(A03(r88, str13, str14, str2), r9), false);
        } catch (Throwable th) {
            r88.A07();
            throw th;
        }
    }
}
