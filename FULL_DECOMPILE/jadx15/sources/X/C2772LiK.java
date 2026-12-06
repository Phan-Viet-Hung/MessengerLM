package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2772LiK extends 1NX {
    public 1Jx A00;
    public 1Rt A01;
    public 3DI A02;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        1Rt r3 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        2oG r1 = 2o6.A04(r6.A0D);
        r1.A2E(true);
        r1.A2C(new 2o8().A00());
        r1.A2A(this.A02);
        r1.A0H();
        arrayListA0z.add(r1.A23());
        1Jx r0 = this.A00;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
