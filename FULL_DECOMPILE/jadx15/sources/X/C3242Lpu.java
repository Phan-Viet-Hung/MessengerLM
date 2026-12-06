package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3242Lpu extends 1NX {
    public long A00;
    public 1Rt A01;

    public C3242Lpu() {
        long jA0B = 2J6.A0B();
        20X r0 = 1Rt.A02;
        this.A00 = jA0B;
        this.A01 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        1Rt r3 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        7HS r2 = 7HS.A0h;
        20X r1 = 1Rt.A02;
        AbstractC1601L6u.A1R(Fv7.A0W(r1), r2, null, arrayListA0z);
        1Rt r0 = AbstractC1603L6w.A0F(Fv6.A0X(2QL.A05(r1), this.A00));
        C2643LgF c2643LgF = new C2643LgF();
        c2643LgF.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2643LgF);
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
