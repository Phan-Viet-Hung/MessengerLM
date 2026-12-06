package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lh6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2696Lh6 extends 1NX {
    public 1Jx A00;
    public 1Jx A01;

    public 1Jx render(2Gk r26) {
        20X r15 = Fv3.A0S(r26, 0);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r4 = 20Y.A0C(r15, 0.0f);
        ArrayList arrayListA0z2 = 001.A0z();
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z2.add(r0);
        }
        arrayListA0z.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Jx r1 = this.A00;
        if (r1 != null) {
            arrayListA0z.add(r1);
        }
        return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
