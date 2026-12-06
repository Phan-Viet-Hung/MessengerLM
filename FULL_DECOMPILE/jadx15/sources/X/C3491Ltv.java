package X;

import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ltv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3491Ltv extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public 5Hh A0E;
    public ComposerEvent A0F;
    public ImmutableList A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public static final fu1 A0N = AbstractC1602L6v.A0f(1MO.A00(200));
    public static final 1Rt A0M = 3cq.A00(1Rt.A02, L82.A01(58));

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:65:0x029f  */
    public 1Jx render(2Gk r69) throws 0S4 {
        1Rt r34;
        5tT r33;
        1Rt r32;
        int iA00;
        1Rt r23;
        1Rt r22;
        float f;
        Drawable drawable;
        1Rt r35;
        csz.A0q(r69, 0);
        boolean z = this.A0L;
        1Rt r8 = 1Rt.A02;
        if (z) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(8.0d);
            ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
            csz.A0b(viewOutlineProvider);
            4OB r2 = 4OB.A09;
            r34 = 20Y.A07(viewOutlineProvider, r8, r2.C3v(), r2.C3v(), jDoubleToRawLongBits);
        } else {
            r34 = r8;
            r8 = 2QL.A0Q(r8, (1S9) null, (Float) null, (Float) null, Float.valueOf(this.A00));
        }
        if (z) {
            r33 = null;
            r32 = 2H1.A0V(Fv4.A0Q(r8, 52), 4HX.A0R(2.0d));
            iA00 = 4;
        } else {
            r33 = null;
            r32 = 2QL.A0Q(r8, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            iA00 = 2QH.A07.A00();
        }
        long jA04 = Fv3.A04(iA00);
        long jDoubleToRawLongBits2 = (z && this.A0I) ? Double.doubleToRawLongBits(2.0d) : jA04;
        boolean z2 = this.A0H;
        r69.A09(920543794, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r69, C1664L9f.A03(r69, this, 87), new Object[]{Integer.valueOf(this.A03), 1S9.A06(this.A09)});
            r69.A09(920543795, 0);
            Drawable drawableA06 = Fv6.A06(r69, C1664L9f.A03(r69, this, 88), new Object[]{Integer.valueOf(this.A06), 1S9.A06(this.A0C)});
            long jA0Q = 2J6.A0Q();
            int iFzs = r69.Fzs(jA0Q);
            long j = this.A0D;
            int iA01 = 20T.A01(AbstractC1600L6t.A01(iFzs - r69.Fzs(j)));
            if (iA01 < 0) {
                iA01 = 0;
            }
            long jA06 = Fv5.A06(iA01);
            boolean z3 = this.A0I;
            1Rt r24 = (z3 && z) ? 2H1.A09(r8, jA0Q) : r8;
            if (z3) {
                5tT r36 = r33;
                5tT r39 = r33;
                5tT r40 = r33;
                5tT r41 = r33;
                5tT r42 = r33;
                r23 = 20Y.A0Q(r8, r36, r33, 1S9.A06(jA06), r39, r40, r41, r42);
                r22 = 20Y.A0Q(r8, r36, Fv6.A0t(), 1S9.A06(jA06), r39, r40, r41, r42);
            } else {
                r23 = r8;
                r22 = r8;
            }
            ImmutableList immutableList = this.A0G;
            int size = immutableList.size();
            float f2 = size > 0 ? 100.0f / size : 100.0f;
            int i = this.A02;
            float f3 = i;
            float f4 = f3 * f2;
            1PS r11 = r69.A0D;
            float f5 = 18l.A09(r11.A0B).getLayoutDirection() == 1 ? -1.0f : 1.0f;
            long jA0d = 2J6.A0d(52);
            float fA00 = f3 * Fv3.A00(r69, jA0d) * f5;
            r69.A09(920543796, 0);
            4tk r20 = ei0.A02(r69, A0N, "float", fA00);
            r69.A07();
            1Rt r57 = z ? 20Y.A0c(2H1.A08(r8, 100.0f), false) : 20Y.A0G(r8, this.A04);
            2JS r51 = 2JS.A04;
            2JR r63 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (this.A0J) {
                2KG r6 = 2KB.A04(r11);
                f = 0.0f;
                5tT r37 = r33;
                5tT r38 = r33;
                5tT r43 = r33;
                5tT r44 = r33;
                5tT r45 = r33;
                2Ii.A00(r6, C1612L7f.A00(2H1.A0y(2QL.A0W(2QL.A06(20Y.A0g(2H1.A09(2Jv.A09(r8, "android.widget.Button"), j), false)), r37, Float.valueOf(0.0f), r38, r33, r43, r44, r45), r37, r33, r38, 1S9.A06(this.A0A), r43, r44, r45, r33, r33).A00(r22), this, 11));
                r6.A23(this.A05);
                r6.A25(this.A07);
                r6.A1q("expressions_tray_search_button");
                Fv7.A1H(r6, arrayListA0z);
            } else {
                f = 0.0f;
            }
            5tT r310 = r33;
            5tT r311 = r33;
            5tT r46 = r33;
            5tT r47 = r33;
            5tT r48 = r33;
            1Rt r26 = AbstractC1601L6u.A0V(2H1.A0z(20Y.A02(drawableA06, r8), r310, 1S9.A06(jA04), 1S9.A06(jDoubleToRawLongBits2), r311, r33, r46, r47, r48, r33), r8, r34);
            ArrayList arrayListA0z2 = 001.A0z();
            5tT r9 = r33;
            1Rt r49 = 2QL.A0Q(r8, r9, Float.valueOf(1.0f), r9, r9).A00(r24);
            ArrayList arrayListA0z3 = 001.A0z();
            if (z2) {
                1Rt r312 = 2QL.A06(r8);
                if (z) {
                    long jA07 = ANS.A07();
                    r35 = Fv8.A0X(20Y.A02(drawableA07, 2H1.A0E(2QL.A0P(r312, r9, r310, 1S9.A06(jA07), 1S9.A06(jA07), r311, 1S9.A06(jA07), r46, r47), jA0d)), 8fz.A04, new C5917Mxe(r20), new Object[]{r20, Float.valueOf(fA00)}, L7B.A06(158));
                } else {
                    long jA08 = ANS.A07();
                    r35 = 20Y.A02(drawableA07, 2H1.A08(2QL.A0W(2QL.A0P(r312, r9, r310, r9, 1S9.A06(jA08), r311, 1S9.A06(jA08), r46, r47), r9, Float.valueOf(f4), r9, r9, r311, r9, r46), f2)).A00(A0M);
                }
                2JV r3 = new 2JV(r35, r9, r9, r9, r311, r9, r46, r47, r48, 001.A0z(), false);
                AjZ.A00(r3, "sliding_indicator");
                arrayListA0z3.add(r3);
            }
            int i2 = 0;
            for (Object obj : immutableList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                61L r10 = (61L) obj;
                int i4 = r10.A00;
                if (i4 == 0) {
                    throw 001.A0N();
                }
                boolean zA0q = 002.A0q(i2, i);
                if (z2) {
                    drawable = null;
                } else {
                    drawable = drawableA07;
                    if (!zA0q) {
                        drawable = null;
                    }
                }
                2KG r7 = 2KB.A04(r11);
                2Ii.A00(r7, 20Y.A0g(C6615NOm.A01(AbstractC1601L6u.A0V(2H1.A09(Fv4.A0V(20Y.A02(drawable, 2Jv.A09(r8, "android.widget.Button")), r69, r10.A01), j), r32, r23), r10, this, 14), zA0q));
                r7.A23(zA0q ? this.A01 : this.A05);
                r7.A25(i4);
                Fv7.A1H(r7, arrayListA0z3);
                i2 = i3;
            }
            arrayListA0z2.add(new 2JV(r49, r33, r33, r33, r33, r51, r33, r33, r33, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r26, r33, r33, r33, r33, r33, r33, r33, r33, arrayListA0z2, false));
            if (this.A0K) {
                2KG r4 = 2KB.A04(r11);
                5tT r12 = r33;
                2Ii.A00(r4, C1612L7f.A00(2H1.A0y(2QL.A0W(2QL.A06(20Y.A0g(2H1.A09(2Jv.A09(r8, "android.widget.Button"), j), false)), r12, r12, r12, Float.valueOf(f), r12, r12, r12), r12, r12, r12, r12, r12, 1S9.A06(this.A0B), r12, r12, r12).A00(r22), this, 12));
                r4.A23(this.A05);
                r4.A25(this.A08);
                Fv7.A1H(r4, arrayListA0z);
            }
            return new 2JV(r57, r33, r33, r33, r33, r51, r63, r33, r33, arrayListA0z, false);
        } catch (Throwable th) {
            r69.A07();
            throw th;
        }
    }
}
