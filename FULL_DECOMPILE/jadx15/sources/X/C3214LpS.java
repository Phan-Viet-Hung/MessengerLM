package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3214LpS extends 1NX {
    public 1Rt A00 = 1Rt.A02;

    public C3214LpS() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        float fA00 = Fv8.A00(r28);
        float f = 18.0f * fA00;
        float f2 = fA00 * 7.0f;
        2JS r15 = 2JS.A04;
        1Rt r10 = 2H1.A09(this.A00, 2J6.A0D());
        ArrayList arrayListA0z = 001.A0z();
        long jA0A = 2J6.A0A();
        1S9 r3 = 1S9.A06(jA0A);
        1S9 r2 = 1S9.A06(jA0A);
        float[] fArr = new float[8];
        int i = 0;
        int i2 = 0;
        do {
            fArr[i2] = f;
            i2++;
        } while (i2 < 8);
        AbstractC1601L6u.A1T(r3, r2, null, arrayListA0z, fArr);
        1Rt r17 = 2H1.A0I(1Rt.A02, Fv5.A0l());
        ArrayList arrayListA0z2 = 001.A0z();
        1S9 r4 = Fv6.A0u(200);
        1S9 r1 = 1S9.A06(2J6.A0F());
        float[] fArr2 = new float[8];
        do {
            fArr2[i] = f2;
            i++;
        } while (i < 8);
        AbstractC1601L6u.A1T(r4, r1, null, arrayListA0z2, fArr2);
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
