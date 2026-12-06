package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LkW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2908LkW extends 1NX {
    public C4821McD A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;

    public 1Jx render(2Gk r64) {
        csz.A0q(r64, 0);
        C4821McD c4821McD = this.A00;
        String str = c4821McD.A01;
        if (str == null) {
            str = "📰";
        }
        20X r2 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        2JS r44 = 2JS.A04;
        1Rt r39 = C6609NOg.A00(2H1.A0m(r2, Fv5.A0m(), Fv5.A0u()), this, 45);
        ArrayList arrayListA0z2 = 001.A0z();
        2JR r51 = 2JR.A03;
        1Rt r7 = Fv7.A0U(r2);
        Float fA0i = ANR.A0i();
        1Rt r9 = 2QL.A0Q(r7, (1S9) null, (Float) null, fA0i, (Float) null);
        long jA0E = 2J6.A0E();
        1Rt r12 = Fv6.A0Q(r9, jA0E);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setShape(1);
        AbstractC5346Mmq.A0O(gradientDrawableA09, r64, MGY.A07);
        1Rt r46 = 20Y.A02(gradientDrawableA09, r12);
        ArrayList arrayListA0z3 = 001.A0z();
        MGV mgv = MGV.A02;
        MGY mgy = MGY.A2d;
        1QN r20 = 1QN.A01;
        1RT r22 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r20, null, r22, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        1Rt r53 = 2QL.A0Q(r2, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, r44, r51, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2), (Float) null, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        String str2 = c4821McD.A05;
        MGV mgv2 = MGV.A03;
        1QN r21 = 1QN.A07;
        arrayListA0z4.add(new C3489Ltt(null, null, null, r21, null, r22, mgy, mgv2, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        String str3 = c4821McD.A03;
        if (str3 != null) {
            arrayListA0z4.add(new C3489Ltt(null, null, null, r21, null, r22, MGY.A2p, MGV.A05, gqK, str3, null, null, null, null, null, 2, 0, 0, false, false, false, false));
        }
        arrayListA0z2.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        1Rt r10 = Fv6.A0V(2QL.A0Q(Fv8.A0S(r2, 28), (1S9) null, (Float) null, fA0i, (Float) null), jA0E);
        boolean z = this.A02;
        float f = Fv5.A0A(r64.A0D).density;
        GradientDrawable gradientDrawableA08 = Fv4.A08(1);
        if (z) {
            AbstractC5346Mmq.A0O(gradientDrawableA08, r64, MGY.A2U);
        } else {
            gradientDrawableA08.setColor(0);
            gradientDrawableA08.setStroke((int) (f * 2.0f), AbstractC5346Mmq.A06(r64, MGY.A1N, null));
        }
        1Rt r17 = 20Y.A02(gradientDrawableA08, r10);
        ArrayList arrayListA0z5 = 001.A0z();
        if (z) {
            AbstractC1601L6u.A1R(Fv4.A0V(Fv7.A0V(r2), r64, 2132039798), 7HS.A0t, AbstractC5346Mmq.A0N(r64, MGY.A2X, null), arrayListA0z5);
        }
        arrayListA0z2.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r44, r51, (5tT) null, (String) null, arrayListA0z5, false));
        arrayListA0z.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (this.A03) {
            1Rt r5 = 2H1.A0I(Fv5.A0U(r2, 1), Fv6.A0u(68));
            GradientDrawable gradientDrawableA010 = Fv3.A09();
            AbstractC5346Mmq.A0O(gradientDrawableA010, r64, MGY.A1N);
            arrayListA0z.add(new 2IP(20Y.A02(gradientDrawableA010, r5), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
