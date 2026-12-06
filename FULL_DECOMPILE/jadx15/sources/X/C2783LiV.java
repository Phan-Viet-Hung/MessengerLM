package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2783LiV extends 1NX {
    public 5nA A00;
    public Integer A01;
    public boolean A02;

    public 1Jx render(2Gk r12) {
        csz.A0n(r12);
        Integer num = 0Rv.A0Y;
        String strA0I = 2ZT.A0I(r12, 2132023377);
        Integer num2 = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num2);
        C5072MgU c5072MgUA00 = C5072MgU.A00(r12, 2132023376);
        boolean z = this.A02;
        if (z) {
            num2 = 0Rv.A0N;
        }
        Integer num3 = this.A01;
        MXV mxv = new MXV(2ZT.A0I(r12, num3 != null ? num3.intValue() : 2132023380), C1612L7f.A03(this, 0));
        1js r3 = 1js.A1i;
        1js r2 = z ? null : 1js.A0N;
        MEC mec = MEC.A04;
        MLK mlk = new MLK();
        mlk.A01 = r2;
        mlk.A03 = r3;
        mlk.A02 = r3;
        mlk.A00 = mec;
        mlk.A04 = 2132476159;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new LHJ(mxv, mlk, c5072MgUA00, c5078MgbA00, num, num2);
    }
}
