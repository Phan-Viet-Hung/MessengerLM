package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3682Lx2 extends 579 {
    public 1Rt A00;
    public AbstractC4520MSx A01;
    public Fuk A02;
    public boolean A03;

    public C3682Lx2(AbstractC4520MSx abstractC4520MSx) {
        csz.A0q(abstractC4520MSx, 0);
        this.A01 = abstractC4520MSx;
        this.A02 = null;
        this.A03 = false;
        this.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 2L5 A08(2Ks r5) {
        NRA nra;
        csz.A0n(r5);
        Fuk fuk = this.A02;
        if (fuk != null) {
            r5.A08(1291820429);
            try {
                nra = (NRA) 4a9.A01(r5, fuk);
            } finally {
                r5.A07();
            }
        } else {
            nra = null;
        }
        return AbstractC1600L6t.A0Q(20Y.A0R(2QL.A05(2QL.A04(1Rt.A02)), 18j.A00(1451)).A00(this.A00), C5957MyI.A00, AbstractC1602L6v.A0o(r5, AbstractC1603L6w.A0Z(new C5851Mwa(r5)), C6615NOm.A04(nra, this, 111)));
    }
}
