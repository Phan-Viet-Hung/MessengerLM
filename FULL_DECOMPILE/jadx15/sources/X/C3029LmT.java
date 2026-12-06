package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3029LmT extends 1NX {
    public 1Rt A00;
    public MOO A01;
    public C4813Mc5 A02;
    public fum A03;
    public boolean A04;
    public boolean A05;

    public 1Jx render(2Gk r7) {
        1Jx c2976Llc;
        if (this.A04) {
            MOO moo = this.A01;
            C4813Mc5 c4813Mc5 = this.A02;
            fum fumVar = this.A03;
            1Rt r0 = this.A00;
            18n.A1B(moo, c4813Mc5, fumVar, r0);
            c2976Llc = new C3335LrP();
            c2976Llc.A01 = moo;
            c2976Llc.A02 = c4813Mc5;
            c2976Llc.A03 = fumVar;
            c2976Llc.A00 = r0;
        } else {
            MOO moo2 = this.A01;
            C4813Mc5 c4813Mc6 = this.A02;
            boolean z = this.A05;
            fum fumVar2 = this.A03;
            1Rt r1 = this.A00;
            18m.A1B(moo2, c4813Mc6, fumVar2);
            csz.A0h(r1);
            c2976Llc = new C2976Llc();
            c2976Llc.A01 = moo2;
            c2976Llc.A02 = c4813Mc6;
            c2976Llc.A04 = z;
            c2976Llc.A03 = fumVar2;
            c2976Llc.A00 = r1;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2976Llc;
    }
}
