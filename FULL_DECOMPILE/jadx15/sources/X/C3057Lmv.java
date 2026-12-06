package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lmv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3057Lmv extends 1NX {
    public int A00;
    public 1Rt A01;
    public 7HS A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    public 1Jx render(2Gk r70) {
        csz.A0q(r70, 0);
        1Rt r59 = Fv7.A0b(2Jv.A09(20Y.A0T(this.A01, C6613NOk.A04(this, 138)), "android.widget.RadioButton"), C6613NOk.A04(this, 139));
        ArrayList arrayListA0z = 001.A0z();
        2JS r43 = 2JS.A04;
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        Drawable drawableA0D = AbstractC5346Mmq.A0D(r70, this.A02, MGY.A2b);
        long jA0J = 2J6.A0J();
        1Rt r1 = 2QL.A07(2H1.A0E(r5, jA0J), 1.0f);
        Float fA0i = ANR.A0i();
        Fv4.A0v(drawableA0D, 2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null), arrayListA0z2);
        1Rt r8 = 2QL.A0Q(r5, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
        long jA0G = 2J6.A0G();
        1Rt r49 = 2H1.A0Y(r8, 1S9.A06(jA0G), Fv5.A0l());
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0I = 2ZT.A0I(r70, this.A00);
        MGY mgy = MGY.A2d;
        MGV mgv = MGV.A03;
        1QN r24 = 1QN.A07;
        1RT r26 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r24, null, r26, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        Integer num = this.A03;
        if (num != null) {
            ArrayList arrayListA0z4 = 001.A0z();
            String strA0I2 = 2ZT.A0I(r70, num.intValue());
            MGY mgy2 = MGY.A2p;
            MGV mgv2 = MGV.A0A;
            long jA06 = 2J6.A06();
            arrayListA0z4.add(new C3489Ltt(null, null, ANS.A0P(r5, jA06), r24, null, r26, mgy2, mgv2, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            if (this.A06) {
                Fv4.A0v(AbstractC5346Mmq.A0D(r70, 7HS.A0y, mgy2), Fv6.A0f(2QL.A07(2H1.A0E(r5, jA0G), 1.0f), Fv5.A0r(), jA06), arrayListA0z4);
            }
            arrayListA0z3.add(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        arrayListA0z2.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        r70.A08(924634304);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r70, C6558NMg.A02(r70, 82), new Object[0]);
            r70.A08(924634305);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r70, C6558NMg.A02(r70, 83), new Object[0]);
            if (!this.A05) {
                drawableA00 = drawableA01;
            }
            AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_CROP, 2QL.A0Q(2QL.A07(2H1.A0E(r5, jA0J), 1.0f), (1S9) null, (Float) null, fA0i, (Float) null), arrayListA0z2);
            arrayListA0z.add(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
