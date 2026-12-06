package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lk7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2883Lk7 extends 1NX {
    public int A00;
    public Function0 A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx render(2Gk r89) {
        csz.A0q(r89, 0);
        7HS r5 = 7HS.A1Y;
        r89.A09(945593673, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r89, new Fvv(r5, r89, 137), new Object[]{r5});
            r89.A09(945593674, 0);
            long jA07 = AbstractC1604L6x.A07(r89, new Fvk(138), new Object[0]);
            r89.A09(945593675, 0);
            String strA15 = AbstractC1602L6v.A15(r89, C6570NMs.A00(r89, this, 63), new Object[]{Integer.valueOf(this.A00)});
            20X r6 = 1Rt.A02;
            long jA09 = 2J6.A09();
            1S9 r11 = 1S9.A06(jA09);
            long jA0E = 2J6.A0E();
            1Rt r78 = 2H1.A0U(2H1.A0a(r6, r11, 1S9.A06(jA0E)), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            1Rt r66 = 2QR.A04(20Y.A0K(Fv6.A0h(Fv7.A0R(AbstractC1602L6v.A0w(r89, jA07), 2H1.A02(Fv6.A0W(AbstractC5346Mmq.A0H(r89, r6, MGY.A0N, null), jA0E))), Fv7.A0w(AbstractC5346Mmq.A02(r89, MGW.A0u)), 1S9.A06(jA09), jA0E), 2J6.A0d(4)), new Fvp(this, 105));
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            1S9 r56 = 1S9.A06(jA0E);
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r68 = 2QL.A0Q(r6, (1S9) null, AbstractC1604L6x.A0a(new C3678Lwy(drawableA00, ImageView.ScaleType.FIT_CENTER, null), arrayListA0z4), (Float) null, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            String strA0I = 2ZT.A0I(r89, 2132029438);
            MGV mgv = MGV.A0d;
            MGY mgy = MGY.A2d;
            1QN r20 = 1QN.A07;
            1RT r22 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z5.add(new C3489Ltt(null, null, null, r20, null, r22, mgy, mgv, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z5.add(new C3489Ltt(null, null, null, r20, null, r22, MGY.A2p, MGV.A0A, gqK, 2ZT.A0J(r89, strA15, 2132029437), null, null, null, null, null, 2, 0, 0, false, false, false, false));
            arrayListA0z4.add(new 2IP(r68, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z3.add(new 2JV(r6, r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            String strA0I2 = this.A03 ? 2ZT.A0I(r89, 2132029436) : 2ZT.A0I(r89, 2132029435);
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            arrayListA0z3.add(new C3485Ltp(AbstractC5321MmQ.A00(jA0E), null, null, null, null, null, null, null, strA0I2, num, num2, num2, 4, 4, FwJ.A00(this, 27), true, false));
            arrayListA0z2.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r66, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r89.A07();
            throw th;
        }
    }
}
