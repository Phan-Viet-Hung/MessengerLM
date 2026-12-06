package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lx6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3686Lx6 extends 579 {
    public long A00;
    public 1Rt A01;
    public MB5 A02;
    public MC8 A03;
    public boolean A04;
    public boolean A05;

    public C3686Lx6() {
        MC8 mc8 = MC8.NONE;
        MB5 mb5 = MB5.GRADIENT;
        this.A03 = mc8;
        this.A02 = mb5;
        this.A00 = 300L;
        this.A04 = true;
        this.A05 = false;
        this.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 2L5 A08(2Ks r9) {
        csz.A0n(r9);
        long jA0d = 2J6.A0d(150);
        long jA0d2 = 2J6.A0d(166);
        1Ra r2 = new 1Ra();
        r2.A00 = 0.9f;
        r2.A02 = jA0d;
        r2.A01 = jA0d2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1RG r1 = AbstractC1602L6v.A0o(r9, AbstractC1602L6v.A0p(C5895MxI.A00, null, true), C6612NOj.A03(this, 168));
        20X r0 = this.A01;
        if (r0 == null) {
            r0 = 1Rt.A02;
        }
        return AbstractC1600L6t.A0Q(2Jv.A03(r0), r2, r1);
    }
}
