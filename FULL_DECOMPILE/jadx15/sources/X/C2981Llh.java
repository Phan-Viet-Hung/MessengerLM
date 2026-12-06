package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2981Llh extends 1NX {
    public 1Rt A00;
    public MEI A01;
    public CharSequence A02;
    public CharSequence A03;
    public Function0 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r33) throws 0Up {
        int i;
        int i2;
        int i3;
        Context context = Fv3.A0N(r33).A0B;
        float fA00 = 18m.A00(context);
        MEI mei = this.A01;
        float f = mei.cornerRadiusDp * fA00;
        csz.A0n(context);
        boolean zA00 = 1bu.A00();
        int iOrdinal = mei.colorScheme.ordinal();
        try {
            if (iOrdinal == 0) {
                if (zA00) {
                    i = -1;
                    i2 = -16777216;
                    i3 = mei.ctaColorOnLight;
                }
                r33.A09(1755068397, 0);
                GradientDrawable gradientDrawableA09 = Fv6.A09(r33, new C6513NKn(f, i, 13), new Object[]{Integer.valueOf(i), Float.valueOf(f)});
                2JS r26 = 2JS.A04;
                1Rt r10 = AbstractC1601L6u.A0T(this.A00, mei.minHeightDp);
                long jA04 = Fv3.A04(mei.innerPaddingVerticalDp);
                1Rt r21 = 20Y.A0T(20Y.A0K(20Y.A02(gradientDrawableA09, 2H1.A0w(r10, 1S9.A06(Fv3.A04(mei.innerPaddingStartDp)), 1S9.A06(jA04), 1S9.A06(Fv3.A04(mei.innerPaddingEndDp)), 1S9.A06(jA04))), Fv3.A03(mei.elevationDp)), C6607NOe.A02(49));
                ArrayList arrayListA0z = 001.A0z();
                CharSequence charSequence = this.A03;
                long jA0b = 2J6.A0b(mei.textSizeSp);
                20X r0 = 1Rt.A02;
                Float fA0d = 7Bs.A0d();
                arrayListA0z.add(8hY.A0P(r33, 2QL.A0Q(r0, (1S9) null, fA0d, fA0d, (Float) null), charSequence, i2, 3, -1048608, jA0b));
                1Rt r11 = C6609NOg.A00(2QL.A0Q(2H1.A0I(r0, Fv5.A0l()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), this, 17);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(8hY.A0e(r33, this.A02, i3, 2J6.A0b(mei.textSizeSp)));
                arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            GradientDrawable gradientDrawableA010 = Fv6.A09(r33, new C6513NKn(f, i, 13), new Object[]{Integer.valueOf(i), Float.valueOf(f)});
            2JS r27 = 2JS.A04;
            1Rt r12 = AbstractC1601L6u.A0T(this.A00, mei.minHeightDp);
            long jA05 = Fv3.A04(mei.innerPaddingVerticalDp);
            1Rt r22 = 20Y.A0T(20Y.A0K(20Y.A02(gradientDrawableA010, 2H1.A0w(r12, 1S9.A06(Fv3.A04(mei.innerPaddingStartDp)), 1S9.A06(jA05), 1S9.A06(Fv3.A04(mei.innerPaddingEndDp)), 1S9.A06(jA05))), Fv3.A03(mei.elevationDp)), C6607NOe.A02(49));
            ArrayList arrayListA0z3 = 001.A0z();
            CharSequence charSequence2 = this.A03;
            long jA0b2 = 2J6.A0b(mei.textSizeSp);
            20X r1 = 1Rt.A02;
            Float fA0d2 = 7Bs.A0d();
            arrayListA0z3.add(8hY.A0P(r33, 2QL.A0Q(r1, (1S9) null, fA0d2, fA0d2, (Float) null), charSequence2, i2, 3, -1048608, jA0b2));
            1Rt r13 = C6609NOg.A00(2QL.A0Q(2H1.A0I(r1, Fv5.A0l()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), this, 17);
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(8hY.A0e(r33, this.A02, i3, 2J6.A0b(mei.textSizeSp)));
            arrayListA0z3.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
        i = mei.surfaceColorOnDark;
        i2 = -1;
        i3 = mei.ctaColorOnDark;
        r33.A09(1755068397, 0);
    }
}
