package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC3495Ltz extends 1NX {
    public final String name;

    public AbstractC3495Ltz(String str) {
        csz.A0n(str);
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    public 1Jx render(2Gk r6) {
        Object objG0H;
        csz.A0n(r6);
        1PS r0 = r6.A0D;
        MM5 mm5 = new MM5();
        mm5.A01 = r0;
        mm5.A02 = 0Uz.A01(C6557NMf.A02(mm5, 85));
        1kA r3 = 1kA.A00();
        mm5.A00 = r3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NTL ntl = r3.A00;
        if (ntl.E2A()) {
            1Jx r4 = render(r6, mm5);
            String str = this.name;
            csz.A0f(str);
            if (r4 == null || !1K3.A00) {
                objG0H = r4;
            } else {
                C2664Lga c2664Lga = new C2664Lga();
                c2664Lga.A00 = r4;
                c2664Lga.A01 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                objG0H = c2664Lga;
            }
        } else {
            objG0H = ntl.G0H(this.name, L8U.A00(mm5, r6, r3, this, 1));
        }
        return (1Jx) objG0H;
    }

    public abstract 1Jx render(2Gk r1, MM5 mm5);
}
