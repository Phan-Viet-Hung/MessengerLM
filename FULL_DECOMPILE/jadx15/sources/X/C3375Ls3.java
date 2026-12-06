package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ls3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3375Ls3 extends 1NX {
    public final adx A00;
    public final adx A01;
    public final EnumC4247MHw A02;
    public final EnumC4249MHy A03;
    public final 3IL A04;
    public final 1Rt A05;

    public C3375Ls3(adx adxVar, adx adxVar2, EnumC4247MHw enumC4247MHw, EnumC4249MHy enumC4249MHy, 3IL r5, 1Rt r6) {
        18m.A1A(adxVar, enumC4249MHy, enumC4247MHw);
        this.A00 = adxVar;
        this.A03 = enumC4249MHy;
        this.A02 = enumC4247MHw;
        this.A04 = r5;
        this.A01 = adxVar2;
        this.A05 = r6;
    }

    public 1Jx render(2Gk r7) {
        adx adxVar = this.A00;
        EnumC4249MHy enumC4249MHy = this.A03;
        EnumC4247MHw enumC4247MHw = this.A02;
        3IL r1 = this.A04;
        adx adxVar2 = this.A01;
        18n.A1B(adxVar, enumC4249MHy, enumC4247MHw, r1);
        C6041Mzp c6041Mzp = new C6041Mzp();
        c6041Mzp.A00 = adxVar;
        c6041Mzp.A03 = enumC4249MHy;
        c6041Mzp.A02 = enumC4247MHw;
        c6041Mzp.A04 = r1;
        c6041Mzp.A01 = adxVar2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        20X r0 = this.A05;
        if (r0 == null) {
            r0 = 1Rt.A02;
        }
        C2697Lh7 c2697Lh7 = new C2697Lh7();
        c2697Lh7.A01 = c6041Mzp;
        c2697Lh7.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2697Lh7;
    }
}
