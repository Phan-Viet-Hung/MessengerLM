package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lry, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3370Lry extends 1NX {
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public static final long A0F;
    public static final long A0G;
    public static final Typeface A0H;
    public static final Typeface A0I;
    public int A00;
    public emx A01;
    public String A02;
    public Function0 A03;
    public boolean A04;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        csz.A0a(typefaceCreate);
        A0I = typefaceCreate;
        Typeface typefaceCreate2 = Typeface.create("sans-serif", 0);
        csz.A0a(typefaceCreate2);
        A0H = typefaceCreate2;
        A0F = 2J6.A0d(34);
        long jA0E = 2J6.A0E();
        A0D = jA0E;
        long jA09 = 2J6.A09();
        A0E = jA09;
        A0G = jA0E;
        A0C = 2J6.A07();
        A0B = jA09;
        A06 = 2J6.A0d(29);
        A05 = 2J6.A0d(19);
        A09 = 2J6.A0H();
        A08 = jA0E;
        A0A = 2J6.A0b(13.0f);
        A07 = 2J6.A02();
    }

    public 1Jx render(2Gk r72) {
        csz.A0q(r72, 0);
        long j = A0F;
        1PS r14 = r72.A0D;
        float fA01 = AbstractC1600L6t.A01(AbstractC1600L6t.A08(r14.A0E, 1, j));
        emx emxVar = this.A01;
        C4850Mch c4850Mch = emxVar.A0O;
        1js r4 = 1js.A0K;
        Context context = c4850Mch.A00;
        1k9 r2 = 1k7.A02;
        int iA04 = r2.A04(context, r4);
        int iA05 = r2.A04(c4850Mch.A00, 1js.A0M);
        r72.A09(-1573514527, 0);
        try {
            ColorDrawable colorDrawable = (ColorDrawable) NMB.A00(r72, new Object[]{Integer.valueOf(iA04)}, iA04, 0);
            r72.A07();
            r72.A09(-1573514526, 0);
            Drawable drawableA07 = Fv6.A07(r72, new C6513NKn(fA01, iA05, 0), new Object[]{Float.valueOf(fA01), Integer.valueOf(iA05)});
            20X r7 = 1Rt.A02;
            1Rt r61 = 2H1.A0R(r7, ANT.A0U(this.A00));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r51 = Fv6.A0e(20Y.A02(colorDrawable, r7), 1S9.A06(A0D), A0E);
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r33 = 2JS.A04;
            1Rt r28 = C6610NOh.A00(Fv6.A0O(Fv5.A0L(drawableA07, 2QL.A03(r7), j), A0G), this, 62);
            ArrayList arrayListA0z3 = 001.A0z();
            if (this.A04) {
                1Rt r17 = Fv6.A0Q(r7, A0C);
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(C5329MmZ.A05(emxVar, r14, null, 2132479116, A06, A05));
                arrayListA0z3.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            arrayListA0z3.add(C5329MmZ.A05(emxVar, r14, AbstractC1604L6x.A0b(c4850Mch.A00, 1js.A1e, r2), 2132541963, A09, A08));
            String strA0I = 2ZT.A0I(r72, 2132017652);
            long j2 = A0A;
            int iA06 = r2.A04(c4850Mch.A00, 1js.A0E);
            Typeface typeface = A0I;
            1Rt r36 = Fv6.A0V(r7, A0B);
            long jA07 = ANS.A07();
            arrayListA0z3.add(8hY.A0A(typeface, r72, r36, strA0I, iA06, j2, jA07, jA07, jA07, jA07, jA07));
            String strA0b = 0SF.A0b(" ", this.A02);
            long j3 = A07;
            arrayListA0z3.add(8hY.A0D(A0H, r72, strA0b, C4850Mch.A00(c4850Mch, 1js.A2C), j3));
            arrayListA0z2.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r72.A07();
            throw th;
        }
    }
}
