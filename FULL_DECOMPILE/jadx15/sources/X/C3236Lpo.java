package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3236Lpo extends 1NX {
    public final ecT A00;
    public final 1Jx A01;

    public C3236Lpo(1Jx r1, ecT ect) {
        csz.A0n(ect);
        csz.A0o(r1);
        this.A00 = ect;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r8) {
        20X r5 = Fv3.A0S(r8, 0);
        L75 l75A04 = L75.A04(136);
        Object[] objArr = {this.A00};
        f2O f2o = new f2O(this);
        8fz r2 = 8fz.A02;
        C4310MKh c4310MKh = new C4310MKh();
        c4310MKh.A01 = l75A04;
        c4310MKh.A02 = objArr;
        c4310MKh.A00 = f2o;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1Rt r3 = r5.A01(new 38p(r2, c4310MKh));
        ArrayList arrayListA0z = 001.A0z();
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
