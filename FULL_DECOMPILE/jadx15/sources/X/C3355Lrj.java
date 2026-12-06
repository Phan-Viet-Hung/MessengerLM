package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3355Lrj extends 1NX {
    public final 1Jx A00;
    public final 1Jx A01;
    public final Function0 A02;
    public final 1Rt A03;
    public final String A04;

    public C3355Lrj(1Jx r1, 1Jx r2, 1Rt r3, String str, Function0 function0) {
        this.A03 = r3;
        this.A04 = str;
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = function0;
    }

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        1Rt r12 = this.A03;
        String str = this.A04;
        2JS r36 = 2JS.A04;
        2JR r37 = 2JR.A06;
        ArrayList arrayListA0z = 001.A0z();
        1Jx r6 = this.A00;
        Float fA0i = ANR.A0i();
        if (r6 != null) {
            arrayListA0z.add(new 2JV(2H1.A0O(2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, fA0i, (Float) null), 1S9.A06(AbstractC5015MfO.A08)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r6), false));
        }
        20X r7 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        MGV mgv = MGV.A0T;
        MGY mgy = MGY.A2d;
        arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv, new C4035M9g(2J6.A0a(), 2J6.A0O()), str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        1Rt r16 = 2QL.A0Q(r7, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), fA0i, (Float) null);
        2JR r22 = 2JR.A05;
        ArrayList arrayListA0z3 = 001.A0z();
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z3.add(r0);
        }
        arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r22, (5tT) null, (String) null, arrayListA0z3, false));
        2JV r5 = new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
        Y8J y8jA0m = AbstractC1601L6u.A0m();
        C6612NOj c6612NOjA03 = C6612NOj.A03(this, 162);
        Function0 function0 = this.A02;
        1Rt r1 = 2Jv.A07(r7, str);
        if (function0 != null) {
            r1 = Fv3.A0U(r1);
        }
        return AbstractC1600L6t.A0c(r5, r1, y8jA0m, c6612NOjA03, null);
    }
}
