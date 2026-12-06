package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3444LtA extends 1NX {
    public final 7HS A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final int A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public C3444LtA(7HS r1, String str, String str2, String str3, String str4, Function0 function0, Function0 function1, Function0 function2, int i, boolean z) {
        4HX.A1O(function0, function1, function2);
        this.A02 = function0;
        this.A09 = z;
        this.A01 = function1;
        this.A03 = function2;
        this.A07 = str;
        this.A08 = str2;
        this.A06 = str3;
        this.A05 = str4;
        this.A00 = r1;
        this.A04 = i;
    }

    public 1Jx render(2Gk r85) {
        csz.A0q(r85, 0);
        r85.A09(1695364437, 0);
        try {
            long jA07 = AbstractC1604L6x.A07(r85, new Fvk(135), new Object[0]);
            r85.A09(1695364438, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r85, new Fvv(r85, this, 134), new Object[]{this.A00});
            20X r5 = 1Rt.A02;
            long jA09 = 2J6.A09();
            1S9 r9 = 1S9.A06(jA09);
            long jA0E = 2J6.A0E();
            1Rt r74 = 2H1.A0U(2H1.A0a(r5, r9, 1S9.A06(jA0E)), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            1Rt r52 = 2QR.A04(20Y.A0K(Fv6.A0h(Fv7.A0R(AbstractC1602L6v.A0w(r85, jA07), 2H1.A02(Fv6.A0W(AbstractC5346Mmq.A0H(r85, r5, MGY.A0N, null), jA0E))), Fv7.A0w(AbstractC5346Mmq.A02(r85, MGW.A0u)), 1S9.A06(jA09), jA0E), 2J6.A07()), new Fvp(this, 102));
            ArrayList arrayListA0z2 = 001.A0z();
            Float fA0d = 7Bs.A0d();
            1Rt r64 = 2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            1S9 r42 = 1S9.A06(jA0E);
            ArrayList arrayListA0z4 = 001.A0z();
            AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.FIT_CENTER, null, arrayListA0z4);
            1Rt r54 = 2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            String str = this.A07;
            MGV mgv = MGV.A0d;
            MGY mgy = MGY.A2d;
            int i = this.A04;
            1QN r20 = 1QN.A07;
            1RT r22 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z5.add(new C3489Ltt(null, null, null, r20, null, r22, mgy, mgv, gqK, str, null, null, null, null, null, i, 0, 0, false, false, false, false));
            arrayListA0z5.add(new C3489Ltt(null, null, null, r20, null, r22, MGY.A2p, MGV.A0A, gqK, this.A08, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            arrayListA0z4.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            AbstractC1601L6u.A1R(Fv7.A0a(Fvp.A01(Fv5.A0W(Fv6.A0O(r5, 2J6.A0M()), 2J6.A0I()), this, 103), 2ZT.A0I(r85, 2132029188)), 7HS.A14, AbstractC5346Mmq.A0N(r85, mgy, null), arrayListA0z4);
            arrayListA0z3.add(new 2JV(r5, r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            String str2 = this.A09 ? this.A05 : this.A06;
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            1Rt r24 = AbstractC5321MmQ.A00(jA0E);
            FwJ fwJA00 = FwJ.A00(this, 20);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z3.add(new C3485Ltp(r24, null, null, null, null, null, null, null, str2, num, num2, num2, numA0w, numA0w, fwJA00, true, false));
            arrayListA0z2.add(new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r74, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r85.A07();
            throw th;
        }
    }
}
