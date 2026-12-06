package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lg5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2634Lg5 extends 1NX {
    public Function0 A00;

    public 1Jx render(2Gk r33) {
        20X r8 = Fv3.A0S(r33, 0);
        1Rt r20 = 2H1.A02(20Y.A0c(r8, true));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r9 = 2H1.A02(r8);
        long jA0E = 2J6.A0E();
        1Rt r5 = ANS.A0P(2H1.A0k(r9, Fv5.A0m(), 1S9.A06(jA0E)), jA0E);
        9BM r4 = 1Oi.A01(r33.A0D);
        2J8 r1 = 2J8.A09;
        r4.A06(r1, 1.0f);
        1Rt r22 = Fv7.A0S(r4, r5, r1, AbstractC5346Mmq.A06(r33, MGY.A2i, null));
        ArrayList arrayListA0z2 = 001.A0z();
        2JR r15 = 2JR.A03;
        2JS r13 = 2JS.A04;
        1Rt r0 = 2H1.A02(r8);
        Float fA0i = ANR.A0i();
        1Rt r10 = 2QL.A0Q(r0, (1S9) null, (Float) null, fA0i, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        Function0 function0 = this.A00;
        1Rt r2 = 2QL.A0Q(2H1.A0W(r8, Fv5.A0t()), (1S9) null, (Float) null, fA0i, (Float) null);
        csz.A0q(function0, 1);
        C2731Lhf c2731Lhf = new C2731Lhf();
        c2731Lhf.A01 = function0;
        c2731Lhf.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z3.add(c2731Lhf);
        arrayListA0z2.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, r13, (2JS) null, r15, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
