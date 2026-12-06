package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3215LpT extends 1NX {
    public int A00 = 0;

    public C3215LpT() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r29) {
        2JS r10 = Fv3.A0r(r29, 0);
        20X r2 = 1Rt.A02;
        1Rt r5 = 2H1.A0m(r2, Fv5.A0m(), Fv5.A0u());
        ArrayList arrayListA0z = 001.A0z();
        1Rt r17 = 2H1.A0M(r2, Fv5.A0l());
        ArrayList arrayListA0z2 = 001.A0z();
        int i = this.A00;
        Integer num = 0Rv.A01;
        long jA0B = 2J6.A0B();
        arrayListA0z2.add(new C3432Lsy(null, null, 1S9.A06(jA0B), 1S9.A06(jA0B), null, null, null, num, i));
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA0z.add(new C3432Lsy(null, Fv5.A0s(), Fv6.A0u(180), 1S9.A06(2J6.A0F()), null, null, null, 0Rv.A00, i));
        return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
