package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LpL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3207LpL extends 1NX {
    public final int A00;

    public C3207LpL(int i) {
        this.A00 = i;
    }

    public 1Jx render(2Gk r6) {
        20X r4 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        int i = this.A00;
        int iA05 = 0;
        while (iA05 < i) {
            C3218LpW c3218LpW = new C3218LpW();
            c3218LpW.A00 = iA05;
            iA05 = 7Bs.A05(c3218LpW, arrayListA0z, iA05);
        }
        return Fv7.A0d(r4, arrayListA0z);
    }
}
