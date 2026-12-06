package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lg7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2636Lg7 extends 1NX {
    public AbstractC1742LCp A00;

    public 1Jx render(2Gk r5) {
        Integer num;
        csz.A0q(r5, 0);
        r5.A09(939010925, 0);
        try {
            NRR nrr = (NRR) 4a9.A01(r5, this.A00.A08());
            r5.A07();
            if (!(nrr instanceof C6151N3z)) {
                return AbstractC1600L6t.A0P();
            }
            NRT nrt = ((C6151N3z) nrr).A00;
            if (nrt.equals(N4B.A00)) {
                num = 0Rv.A01;
            } else {
                num = nrt.equals(N4C.A00) ? 0Rv.A0C : 0Rv.A00;
            }
            C6558NMg c6558NMgA02 = C6558NMg.A02(this, 74);
            20X r0 = 1Rt.A02;
            C2804Liq c2804Liq = new C2804Liq();
            c2804Liq.A01 = num;
            c2804Liq.A02 = c6558NMgA02;
            c2804Liq.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2804Liq;
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
