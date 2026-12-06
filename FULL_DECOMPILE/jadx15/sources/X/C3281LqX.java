package X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3281LqX extends 1NX {
    public final float A00;
    public final ML8 A01;
    public final Function0 A02;

    public C3281LqX(ML8 ml8, Function0 function0, float f) {
        csz.A0o(ml8);
        this.A00 = f;
        this.A01 = ml8;
        this.A02 = function0;
    }

    public 1Jx render(2Gk r64) {
        csz.A0q(r64, 0);
        r64.A09(1699746574, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r64, MCS.TEXT_ON_MEDIA);
            r64.A09(1699746575, 0);
            int iA01 = AbstractC5293Mln.A00(r64, MCS.TEXT_PRIMARY);
            float f = this.A00;
            int iA03 = 1xk.A03(f, iA00, iA01);
            r64.A09(1699746576, 0);
            int iA06 = 1xk.A06(AbstractC5293Mln.A00(r64, MCS.SURFACE_PAGE), (int) (255.0f * f));
            r64.A09(1699746577, 0);
            Integer numValueOf = Integer.valueOf(iA03);
            Drawable drawableA06 = Fv6.A06(r64, new HiZ(r64, iA03, 28), new Object[]{numValueOf});
            csz.A0p(drawableA06);
            r64.A09(1699746578, 0);
            Drawable drawableA07 = Fv6.A07(r64, new HiZ(r64, iA03, 29), new Object[]{numValueOf});
            csz.A0p(drawableA07);
            20X r4 = 1Rt.A02;
            1Rt r53 = 20Y.A0G(r4, iA06);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r43 = 2QL.A0Q(r4, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r25 = 2JS.A04;
            1Rt r2 = Fv5.A0V(r4, 64);
            long jA0G = 2J6.A0G();
            1Rt r31 = Fv6.A0O(r2, jA0G);
            ArrayList arrayListA0z3 = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            long jA07 = ANS.A07();
            arrayListA0z3.add(new 2IP(Fv6.A0i(r4, fValueOf, jA07), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            1S9 r21 = Fv5.A0q();
            ArrayList arrayListA0z4 = 001.A0z();
            Fv4.A0v(drawableA06, Fv4.A0S(r4, jA0G), arrayListA0z4);
            Fv4.A0v(drawableA07, 2H1.A09(2H1.A0E(r4, 2J6.A0D()), jA0G), arrayListA0z4);
            arrayListA0z3.add(new 2JV(r4, r21, (1S9) null, (1S9) null, (2JS) null, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            2JS r37 = 2JS.A06;
            1Rt r33 = Fv6.A0i(r4, fValueOf, jA07);
            ArrayList arrayListA0z5 = 001.A0z();
            ML8 ml8 = this.A01;
            boolean z = f < 1.0f;
            Function0 function0 = this.A02;
            MigColorScheme migColorScheme = ml8.A03;
            csz.A0q(migColorScheme, 0);
            C2761Li9 c2761Li9 = new C2761Li9();
            c2761Li9.A00 = migColorScheme;
            c2761Li9.A02 = z;
            c2761Li9.A01 = function0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z5.add(c2761Li9);
            arrayListA0z3.add(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r37, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z2.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r64.A07();
            throw th;
        }
    }
}
