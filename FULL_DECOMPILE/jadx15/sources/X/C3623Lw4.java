package X;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lw4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3623Lw4 extends 1NX {
    public static final Integer A04 = 0Rv.A09;
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public Fuk A02;
    public C5309Mm7 A03;

    public static final 2IP A03(float f, float f2) {
        1Rt r0 = 2H1.A08(1Rt.A02, f);
        long jA0W = 2J6.A0W();
        1Rt r6 = 2H1.A0N(2H1.A09(r0, jA0W), Fv7.A0w(f2));
        ArrayList arrayListA0z = 001.A0z();
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = 4.0f;
            i++;
        } while (i < 8);
        RectF rectF = C3522LuR.A06;
        AbstractC1601L6u.A1T(null, 1S9.A06(jA0W), Float.valueOf(100.0f), arrayListA0z, fArr);
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2IP A04(int i) {
        20X r1 = 1Rt.A02;
        Float fValueOf = Float.valueOf(100.0f);
        1Rt r3 = 2H1.A08(r1, 100.0f);
        long jA0c = 2J6.A0c(120.0f);
        1Rt r9 = 20Y.A0d(Fv4.A0M(new G2i(i), 2H1.A09(r3, jA0c)), true);
        ArrayList arrayListA0z = 001.A0z();
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = i;
            i2++;
        } while (i2 < 8);
        RectF rectF = C3522LuR.A06;
        AbstractC1601L6u.A1T(null, 1S9.A06(jA0c), fValueOf, arrayListA0z, fArr);
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2IP A05(int i, long j) {
        20X r2 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        1Rt r15 = 2QL.A0Q(r2, Fv8.A0o(), fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A04(i));
        arrayListA0z.add(new 2IP(2H1.A09(r2, j), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        arrayListA0z.add(A04(i));
        return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final void A06(Context context, C3623Lw4 c3623Lw4, String str) {
        C5309Mm7 c5309Mm7 = c3623Lw4.A03;
        if (c5309Mm7 != null) {
            C5219Mjx.A00.A01(context, c3623Lw4.A00, 0Rv.A0Y, str, c5309Mm7);
        } else {
            C5219Mjx.A00(context, c3623Lw4.A00, 0Rv.A0Y, str);
        }
    }

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        r12.A09(-587884273, 0);
        try {
            C4400MOb c4400MOb = (C4400MOb) 4a9.A01(r12, this.A02);
            Context context = r12.A0D.A0B;
            1Rt r5 = C6615NOm.A00(Fv7.A0W(1Rt.A02), r12, this, 150);
            C6605NOc c6605NOc = new C6605NOc(context, this, c4400MOb, 34);
            long jA07 = ANS.A07();
            return AbstractC5327MmX.A04(r12, r5, c6605NOc, jA07, jA07);
        } finally {
            r12.A07();
        }
    }
}
