package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lj8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2822Lj8 extends 1NX {
    public C4815Mc7 A00;
    public Function0 A01;
    public boolean A02;

    public 1Jx render(2Gk r64) {
        csz.A0q(r64, 0);
        Integer num = 0Rv.A01;
        Y8J y8j = new Y8J(num, num, 0Rv.A0C);
        20X r15 = 1Rt.A02;
        long jA0G = 2J6.A0G();
        1Rt r51 = 2H1.A0m(r15, 1S9.A06(jA0G), Fv8.A0o());
        2JS r45 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        AbstractC1601L6u.A1R(Fv7.A0V(r15), this.A00.A01, AbstractC5346Mmq.A0N(r64, MGY.A2b, null), arrayListA0z);
        1Rt r16 = 2QL.A0Q(r15, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        long jA09 = 2J6.A09();
        1Rt r53 = 2H1.A0y(r16, (1S9) null, (1S9) null, 1S9.A06(jA09), 1S9.A06(jA0G), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null);
        ArrayList arrayListA0z2 = 001.A0z();
        ArrayList arrayListA0z3 = 001.A0z();
        C4815Mc7 c4815Mc7 = this.A00;
        String str = c4815Mc7.A04;
        MGV mgv = MGV.A0l;
        MGY mgy = MGY.A2d;
        1QN r17 = 1QN.A07;
        1RT r18 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, r15, r17, null, r18, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (c4815Mc7.A05) {
            MGV mgv2 = MGV.A0A;
            MGY mgy2 = MGY.A0S;
            1Rt r9 = 2H1.A0m(Fv6.A0V(r15, jA09), Fv5.A0r(), Fv6.A0u(1));
            GradientDrawable gradientDrawableA08 = Fv4.A08(0);
            AbstractC5346Mmq.A0O(gradientDrawableA08, r64, MGY.A0U);
            Fv4.A0w(gradientDrawableA08, r64, 2J6.A0O());
            arrayListA0z3.add(new C3489Ltt(null, null, 20Y.A02(gradientDrawableA08, r9), r17, null, r18, mgy2, mgv2, gqK, "INTERNAL", null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        arrayListA0z2.add(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        String str2 = c4815Mc7.A03;
        arrayListA0z2.add(new C3489Ltt(null, null, r15, r17, null, r18, MGY.A2E, MGV.A05, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (this.A02 && AbstractC5346Mmq.A0P(r64, MGU.A17)) {
            AbstractC1601L6u.A1R(AbstractC1602L6v.A0b(r15), 7HS.A0t, AbstractC5346Mmq.A0N(r64, MGY.A2p, null), arrayListA0z);
        }
        return AbstractC1600L6t.A0c(new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r15, y8j, C6609NOg.A01(this, 7), null);
    }
}
