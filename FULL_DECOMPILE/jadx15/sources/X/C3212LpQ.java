package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3212LpQ extends 1NX {
    public 1Rt A00 = 1Rt.A02;

    public C3212LpQ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        1Rt r3 = 2Jv.A03(AbstractC5346Mmq.A0H(r14, this.A00, MGY.A3i, null));
        2JR r8 = 2JR.A03;
        2JS r6 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3291Lqh(Fv7.A0W(1Rt.A02), C6214N6s.A00, false));
        return new 2IP(r3, (1S9) null, (1S9) null, r6, r6, r8, (5tT) null, (String) null, arrayListA0z, false);
    }
}
