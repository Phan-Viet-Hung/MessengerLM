package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LtG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3450LtG extends 1NX {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Function1 A09;
    public static final long A0B = AbstractC1603L6w.A07();
    public static final long A0D = Double.doubleToRawLongBits(27.26d);
    public static final long A0A = Double.doubleToRawLongBits(10.22d);
    public static final long A0C = Double.doubleToRawLongBits(6.82d);
    public static final float[] A0I = {0.0f, 0.0f, 50.0f, 50.0f, 50.0f, 50.0f, 0.0f, 0.0f};
    public static final float[] A0J = {0.0f, 0.0f, 50.0f, 50.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final float[] A0H = {0.0f, 0.0f, 0.0f, 0.0f, 50.0f, 50.0f, 0.0f, 0.0f};
    public static final float[] A0F = {50.0f, 50.0f, 0.0f, 0.0f, 0.0f, 0.0f, 50.0f, 50.0f};
    public static final float[] A0G = {50.0f, 50.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final float[] A0E = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 50.0f, 50.0f};
    public static final float[] A0L = {50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f};
    public static final float[] A0M = {50.0f, 50.0f, 50.0f, 50.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final float[] A0K = {0.0f, 0.0f, 0.0f, 0.0f, 50.0f, 50.0f, 50.0f, 50.0f};
    public static final int[] A0N = {Integer.MIN_VALUE, 1291845632, 855638016, 637534208, 520093696, 352321536, 201326592, 134217728, 67108864, 33554432, 16777216, 0};

    public 1Jx render(2Gk r87) {
        8vz r5;
        float[] fArr;
        csz.A0q(r87, 0);
        r87.A09(95051798, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r87, C1618L7l.A04(this, 94), new Object[0]);
            r87.A09(95051799, 0);
            Drawable drawableA08 = Fv6.A07(r87, C1618L7l.A04(this, 93), new Object[0]);
            float f = this.A00 * 0.2f;
            r87.A09(95051800, 0);
            1Rt r11 = (1Rt) 2Gp.A00(r87, C6570NMs.A00(r87, this, 3), new Object[0]);
            20X r2 = Fv3.A0R(r87);
            1Rt r76 = Fv5.A0P(Fv6.A0J(r2, this.A00), this.A01);
            ArrayList arrayListA0z = 001.A0z();
            Drawable drawable = this.A04;
            if (drawable != null) {
                8f4 r4 = 8f3.A04;
                r5 = new 8vz(drawable);
            } else {
                r5 = 8f3.A01(09E.A04(this.A08));
            }
            1PS r6 = r87.A0D;
            8f2 r10 = 8f0.A05(r6);
            r10.A27(r5);
            r10.A0S(this.A00);
            r10.A0f(this.A01);
            2Qr r7 = new 2Qr(2Qp.A0i);
            2Qt r8 = 2Qt.A01;
            r7.A08(r8);
            int i = this.A03;
            boolean zA0o = 002.A0o(i);
            int i2 = this.A02;
            boolean z = i == i2 + (-1);
            if (i2 == 1) {
                fArr = A0L;
            } else {
                if (!zA0o) {
                    if (z) {
                        fArr = A0I;
                    }
                    ANS.A1A(r10, r7);
                    r10.A28("ReelComponent");
                    2ZX r9 = 2ZX.A02;
                    r10.A1k(r9);
                    Fv7.A1I(r10, arrayListA0z);
                    2JR r71 = 2JR.A08;
                    1Rt r66 = 2QL.A0U(Fv5.A0T(r2, 100.0f), r9);
                    ArrayList arrayListA0z2 = 001.A0z();
                    2JS r60 = 2JS.A04;
                    long jA03 = Fv3.A03(f);
                    1Rt r55 = 20Y.A02(drawableA07, 2H1.A0T(AbstractC1601L6u.A0U(r2, jA03), 1S9.A06(A0A)));
                    ArrayList arrayListA0z3 = 001.A0z();
                    1Rt r12 = Fv5.A0W(r2, 2J6.A0c(20.448f));
                    long j = A0B;
                    1Rt r22 = Fv6.A0Q(r12, j);
                    ArrayList arrayListA0z4 = 001.A0z();
                    8f2 r13 = 8f0.A05(r6);
                    r13.A24(09E.A04(this.A06));
                    r13.A0S(20.448f);
                    r13.A0f(20.448f);
                    2Qr r14 = new 2Qr(2Qp.A0i);
                    r14.A08(r8);
                    r14.A0M = 8f6.A05;
                    ANS.A1A(r13, r14);
                    r13.A28("ReelComponent");
                    Fv7.A1I(r13, arrayListA0z4);
                    arrayListA0z3.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    1Rt r44 = Fv6.A0Q(r2, j);
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2X, MGV.A08, GqK.A00, this.A05, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    arrayListA0z3.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    arrayListA0z2.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r60, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                    2JS r26 = 2JS.A06;
                    1Rt r21 = 20Y.A02(drawableA08, AbstractC1601L6u.A0U(r2, jA03));
                    ArrayList arrayListA0z6 = 001.A0z();
                    1Rt r15 = Fv5.A0W(r2, A0D);
                    long j2 = A0C;
                    1Rt r28 = 2H1.A0Z(r15, 1S9.A06(j2), 1S9.A06(j2));
                    ArrayList arrayListA0z7 = 001.A0z();
                    AbstractC1600L6t.A1L(2ZT.A0F(r87, 2132478499), ImageView.ScaleType.CENTER_CROP, r2, arrayListA0z7);
                    arrayListA0z6.add(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                    arrayListA0z2.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    arrayListA0z.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r71, (5tT) null, (String) null, arrayListA0z2, false));
                    return AbstractC1600L6t.A0c(new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r11, AbstractC1601L6u.A0m(), C1612L7f.A03(this, 118), null);
                }
                fArr = A0F;
            }
            r7.A0M = 8f6.A02(fArr, false);
            ANS.A1A(r10, r7);
            r10.A28("ReelComponent");
            2ZX r16 = 2ZX.A02;
            r10.A1k(r16);
            Fv7.A1I(r10, arrayListA0z);
            2JR r72 = 2JR.A08;
            1Rt r67 = 2QL.A0U(Fv5.A0T(r2, 100.0f), r16);
            ArrayList arrayListA0z8 = 001.A0z();
            2JS r61 = 2JS.A04;
            long jA04 = Fv3.A03(f);
            1Rt r56 = 20Y.A02(drawableA07, 2H1.A0T(AbstractC1601L6u.A0U(r2, jA04), 1S9.A06(A0A)));
            ArrayList arrayListA0z9 = 001.A0z();
            1Rt r17 = Fv5.A0W(r2, 2J6.A0c(20.448f));
            long j3 = A0B;
            1Rt r23 = Fv6.A0Q(r17, j3);
            ArrayList arrayListA0z10 = 001.A0z();
            8f2 r18 = 8f0.A05(r6);
            r18.A24(09E.A04(this.A06));
            r18.A0S(20.448f);
            r18.A0f(20.448f);
            2Qr r19 = new 2Qr(2Qp.A0i);
            r19.A08(r8);
            r19.A0M = 8f6.A05;
            ANS.A1A(r18, r19);
            r18.A28("ReelComponent");
            Fv7.A1I(r18, arrayListA0z10);
            arrayListA0z9.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            1Rt r45 = Fv6.A0Q(r2, j3);
            ArrayList arrayListA0z11 = 001.A0z();
            arrayListA0z11.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2X, MGV.A08, GqK.A00, this.A05, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z9.add(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
            arrayListA0z8.add(new 2JV(r56, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r61, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
            2JS r27 = 2JS.A06;
            1Rt r24 = 20Y.A02(drawableA08, AbstractC1601L6u.A0U(r2, jA04));
            ArrayList arrayListA0z12 = 001.A0z();
            1Rt r110 = Fv5.A0W(r2, A0D);
            long j4 = A0C;
            1Rt r29 = 2H1.A0Z(r110, 1S9.A06(j4), 1S9.A06(j4));
            ArrayList arrayListA0z13 = 001.A0z();
            AbstractC1600L6t.A1L(2ZT.A0F(r87, 2132478499), ImageView.ScaleType.CENTER_CROP, r2, arrayListA0z13);
            arrayListA0z12.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
            arrayListA0z8.add(new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
            arrayListA0z.add(new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r72, (5tT) null, (String) null, arrayListA0z8, false));
            return AbstractC1600L6t.A0c(new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r11, AbstractC1601L6u.A0m(), C1612L7f.A03(this, 118), null);
        } catch (Throwable th) {
            r87.A07();
            throw th;
        }
    }
}
