package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3419Lsl extends 1NX {
    public static final 2Qp A08 = Fv3.A0J(new 2Qr(2Qp.A0i), 8f6.A05);
    public C2489Lcx A00;
    public MigColorScheme A01;
    public Function1 A02;
    public fum A03;
    public fum A04;
    public fum A05;
    public fum A06;
    public boolean A07;

    public 1Jx render(2Gk r145) {
        int i;
        int i2;
        Long lValueOf;
        String strA0L;
        8f0 r1;
        C2489Lcx c2489Lcx;
        MigColorScheme migColorScheme;
        Uri uriA07;
        AccessibilityManager accessibilityManager;
        csz.A0q(r145, 0);
        C2489Lcx c2489Lcx2 = this.A00;
        boolean z = c2489Lcx2.A0E;
        float f = z ? 0.5f : 1.0f;
        r145.A09(159313726, 0);
        try {
            2Vu r6 = Fv5.A0H(r145, C1617L7k.A04(this, 5));
            r145.A09(159313727, 0);
            2Vw.A00(r145, new Fy1(r6, this, 95), new Object[]{Boolean.valueOf(this.A07)});
            boolean zA1W = Fv8.A1W(r145, r6);
            1Rt r7 = 1Rt.A02;
            if (zA1W) {
                r7 = 20Y.A0G(r7, this.A01.CzP());
            }
            1Rt r2 = (this.A04 == null || z || c2489Lcx2.A0D) ? r7 : 20Y.A0V(r7, L8W.A03(this, 31));
            r145.A09(159313728, 0);
            1Rt r8 = (this.A02 == null || z || c2489Lcx2.A0D || ((accessibilityManager = (AccessibilityManager) r145.A0D.A0B.getSystemService(AccessibilityManager.class)) != null && accessibilityManager.isTouchExplorationEnabled())) ? r7 : C6616NOn.A00(r7, L75.A00(r145, 72), this, 90);
            long jA0G = 2J6.A0G();
            1S9 r9 = 1S9.A06(jA0G);
            long jA09 = 2J6.A09();
            1Rt r134 = AbstractC1601L6u.A0V(20Y.A0C(2H1.A0m(r7, r9, 1S9.A06(jA09)), f), r7, r2).A00(r8);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r85 = Fv6.A0V(r7, 2J6.A0B());
            2JS r90 = 2JS.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            C2489Lcx c2489Lcx3 = this.A00;
            String str = c2489Lcx3.A05;
            20V r38 = 20V.A04;
            2QF r36 = 2QF.A0B;
            MigColorScheme migColorScheme2 = this.A01;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r31 = 1VA.A03;
            2QN r35 = 2QN.A04;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, r38, migColorScheme2, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            if (c2489Lcx3.A0C) {
                Fv7.A18(2ZT.A0F(r145, 4HX.A0I().A04(1i4.A0x)), Fv6.A0V(Fv4.A0S(r7, jA0G), 2J6.A07()), arrayListA0z2, true);
            }
            long jA08 = (4HX.A08() - c2489Lcx3.A02) / 60000;
            long j = jA08 / 60;
            long j2 = j / 24;
            if (jA08 < 1) {
                strA0L = 2ZT.A0I(r145, 2132020511);
            } else {
                if (jA08 < 60) {
                    i = 2131886133;
                    i2 = (int) jA08;
                    lValueOf = Long.valueOf(jA08);
                } else if (j < 24) {
                    i = 2131886132;
                    i2 = (int) j;
                    lValueOf = Long.valueOf(j);
                } else {
                    if (j2 < 7) {
                        i = 2131886131;
                    } else {
                        j2 /= 7;
                        i = 2131886134;
                    }
                    i2 = (int) j2;
                    lValueOf = Long.valueOf(j2);
                }
                strA0L = 2ZT.A0L(r145, new Object[]{lValueOf}, i, i2);
            }
            2QF r59 = 2QF.A0D;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r31, (5nA) null, Fv6.A0V(r7, jA09), (2Qs) null, r35, r59, (5Dq) null, r38, migColorScheme2, (4Yd) null, (4Yc) null, strA0L, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2JV(r85, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r90, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2JS r23 = 2JS.A07;
            long jA06 = 2J6.A06();
            1Rt r58 = ANS.A0P(r7, jA06);
            ArrayList arrayListA0z3 = 001.A0z();
            String str2 = this.A00.A03;
            if (str2 == null || (uriA07 = 09E.A07(str2)) == null) {
                r1 = new 2IP(20Y.A0G(Fv4.A0S(r7, 2J6.A0K()), this.A01.BEe()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            } else {
                8f2 r0 = Fv4.A0D(uriA07, r145.A0D);
                r0.A26(A08);
                r0.A28("ReplyCellComponent");
                r0.A0f(32.0f);
                r0.A0S(32.0f);
                r1 = Fv5.A0C(r0);
            }
            arrayListA0z3.add(r1);
            1Rt r124 = Fv6.A0V(2QL.A0Q(r7, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), jA09);
            ArrayList arrayListA0z4 = 001.A0z();
            fum fumVar = this.A05;
            if (fumVar != null) {
                1Rt r114 = ANS.A0P(2QL.A0R(r7, r23), jA06);
                ArrayList arrayListA0z5 = 001.A0z();
                1Rt r3 = 2QL.A0R(20Y.A0R(r7, "reply_cell_bubble"), r23);
                AU4 au4 = AU3.A00;
                1Rt r4 = Fv6.A0U(r3, jA0G);
                migColorScheme = this.A01;
                1Rt r92 = Fv8.A0W(20Y.A0G(r4, migColorScheme.CD8()), 2J6.A0E(), jA09);
                ArrayList arrayListA0z6 = 001.A0z();
                c2489Lcx = this.A00;
                arrayListA0z6.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, c2489Lcx.A07, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z5.add(new 2IP(r92, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                if (!c2489Lcx.A0E && !c2489Lcx.A0D) {
                    long jA07 = 2J6.A07();
                    1Rt r103 = 2QL.A0R(Fv6.A0R(r7, jA07), r23);
                    ArrayList arrayListA0z7 = 001.A0z();
                    C2489Lcx c2489Lcx4 = this.A00;
                    for (Object obj : c2489Lcx4.A09) {
                        String strA0h = 001.A0h(obj, XDj.A01);
                        if (strA0h != null) {
                            int iA01 = 18n.A01(18k.A0m(obj, c2489Lcx4.A0A));
                            boolean zAreEqual = csz.areEqual(this.A00.A08, obj);
                            MigColorScheme migColorScheme3 = this.A01;
                            int iA06 = zAreEqual ? 1xk.A06(migColorScheme3.BUy(), 77) : migColorScheme3.CD8();
                            GradientDrawable gradientDrawableA09 = Fv3.A09();
                            gradientDrawableA09.setCornerRadius(12.0f * Fv5.A0A(r145.A0D).density);
                            gradientDrawableA09.setColor(iA06);
                            1Rt r93 = L8W.A00(Fv8.A0W(20Y.A02(gradientDrawableA09, Fv6.A0Q(r7, 2J6.A08())), jA09, jA07), this, 30);
                            ArrayList arrayListA0z8 = 001.A0z();
                            if ("SUPPORT".equals(obj)) {
                                Fv7.A18(2ZT.A0F(r145, 2132476199), Fv4.A0S(r7, jA0G), arrayListA0z8, true);
                            } else {
                                arrayListA0z8.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, r38, migColorScheme3, (4Yd) null, (4Yc) null, strA0h, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                            }
                            if (iA01 > 0) {
                                arrayListA0z8.add(new 2QO(alignment, truncateAt, r31, (5nA) null, Fv6.A0V(r7, jA07), (2Qs) null, r35, r59, (5Dq) null, r38, migColorScheme3, (4Yd) null, (4Yc) null, String.valueOf(iA01), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                            }
                            arrayListA0z7.add(new 2JV(r93, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r90, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                        }
                    }
                    GradientDrawable gradientDrawableA010 = Fv3.A09();
                    gradientDrawableA010.setCornerRadius(12.0f * Fv5.A0A(r145.A0D).density);
                    MigColorScheme migColorScheme4 = this.A01;
                    gradientDrawableA010.setColor(migColorScheme4.CD8());
                    1Rt r86 = L8W.A00(Fv8.A0W(20Y.A02(gradientDrawableA010, r7), jA09, jA07), this, 27);
                    ArrayList arrayListA0z9 = 001.A0z();
                    arrayListA0z9.add(Fv6.A0k(1i4.A06, 1zw.A07, AbstractC1602L6v.A0b(r7), 2HT.A0K, migColorScheme4));
                    arrayListA0z7.add(new 2JV(r86, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r90, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                    arrayListA0z5.add(new 2JV(r103, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r90, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                }
                arrayListA0z4.add(new 2IP(r114, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            } else {
                c2489Lcx = this.A00;
                String str3 = c2489Lcx.A07;
                20V r70 = 20V.A02;
                migColorScheme = this.A01;
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, r70, migColorScheme, (4Yd) null, (4Yc) null, str3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            if (c2489Lcx.A0D) {
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r31, (5nA) null, L8W.A00(r7, this, 29), (2Qs) null, r35, 2QF.A08, (5Dq) null, r38, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r145, 2132020510), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            } else if (!c2489Lcx.A0E && this.A03 != null && fumVar == null) {
                1zx r10 = 4HX.A0I();
                C2489Lcx c2489Lcx5 = this.A00;
                boolean z2 = c2489Lcx5.A0B;
                MigColorScheme migColorScheme5 = this.A01;
                int iChD = z2 ? migColorScheme5.ChD() : migColorScheme5.CyV();
                long jA010 = 2J6.A07();
                1Rt r87 = L8W.A00(Fv6.A0R(r7, jA010), this, 28);
                ArrayList arrayListA0z10 = 001.A0z();
                Fv7.A18(r10.A0B(1i4.A4J, iChD), AbstractC1602L6v.A0b(r7), arrayListA0z10, true);
                int i3 = c2489Lcx5.A00;
                if (i3 > 0) {
                    arrayListA0z10.add(new 2QO(alignment, truncateAt, r31, (5nA) null, Fv6.A0V(r7, jA010), (2Qs) null, r35, r59, (5Dq) null, r38, migColorScheme5, (4Yd) null, (4Yc) null, String.valueOf(i3), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                arrayListA0z4.add(new 2JV(r87, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r90, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            }
            arrayListA0z3.add(new 2IP(r124, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2JV(r58, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r134, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r145.A07();
            throw th;
        }
    }
}
