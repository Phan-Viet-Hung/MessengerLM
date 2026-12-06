package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3205LpJ extends 1NX {
    public boolean A00 = false;

    public C3205LpJ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r28) {
        20X r4 = Fv3.A0S(r28, 0);
        1Rt r16 = Fv6.A0J(r4, this.A00 ? 56.0f : 1.0f);
        2JS r21 = 2JS.A04;
        2JR r22 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        1PS r3 = r28.A0D;
        arrayListA0z.add(new 2JV(AbstractC5343Mmn.A0F(1js.A0l, r3, 2H1.A0H(2H1.A02(Fv6.A0J(r4, 1.0f / r3.A04().getDisplayMetrics().density)), Fv6.A0p())), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z, false);
    }
}
